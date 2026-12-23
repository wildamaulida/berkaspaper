package org.springframework.samples.petclinic.rest;

import jakarta.validation.Validator;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.rest.advice.ExceptionControllerAdvice;
import org.springframework.samples.petclinic.rest.controller.BindingErrorsResponse;
import org.springframework.samples.petclinic.rest.validation.PetAgeValidation;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class RestApiIntegrationTest {

    private static class PetAgeProbe {
        @PetAgeValidation
        private final LocalDate birthDate;

        private PetAgeProbe(LocalDate birthDate) {
            this.birthDate = birthDate;
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private Validator validator;

    @Autowired
    private ExceptionControllerAdvice exceptionControllerAdvice;

    @Test
    void shouldFindOwnerAndReturnNotFoundForUnknownOwner() throws Exception {
        mockMvc.perform(get("/api/owners/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("George"))
            .andExpect(jsonPath("$.lastName").value("Franklin"));

        mockMvc.perform(get("/api/owners/99999"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldListOwnersAndPageFilteredResults() throws Exception {
        mockMvc.perform(get("/api/owners").param("lastName", "Franklin"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].lastName").value("Franklin"));

        mockMvc.perform(get("/api/v2/owners").param("lastName", "Franklin")
                .param("page", "0").param("size", "1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content[0].lastName").value("Franklin"))
            .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    void shouldListAllOwnersAndReturnEmptySearchResults() throws Exception {
        mockMvc.perform(get("/api/owners"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray());

        mockMvc.perform(get("/api/owners").param("lastName", "NoSuchOwner"))
            .andExpect(status().isNotFound());

        mockMvc.perform(get("/api/v2/owners"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.page").value(0))
            .andExpect(jsonPath("$.size").value(20));
    }

    @Test
    void shouldReturnNotFoundWhenEntityCollectionsAreEmpty() throws Exception {
        jdbcTemplate.update("DELETE FROM visits");
        jdbcTemplate.update("DELETE FROM pets");
        jdbcTemplate.update("DELETE FROM vet_specialties");
        jdbcTemplate.update("DELETE FROM vets");
        jdbcTemplate.update("DELETE FROM owners");
        jdbcTemplate.update("DELETE FROM types");
        jdbcTemplate.update("DELETE FROM specialties");
        jdbcTemplate.update("DELETE FROM roles");
        jdbcTemplate.update("DELETE FROM users");

        mockMvc.perform(get("/api/owners")).andExpect(status().isNotFound());
        mockMvc.perform(get("/api/pets")).andExpect(status().isNotFound());
        mockMvc.perform(get("/api/pettypes")).andExpect(status().isNotFound());
        mockMvc.perform(get("/api/vets")).andExpect(status().isNotFound());
        mockMvc.perform(get("/api/specialties")).andExpect(status().isNotFound());
        mockMvc.perform(get("/api/visits")).andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateOwnerAndUpdateExistingOwner() throws Exception {
        mockMvc.perform(post("/api/owners")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"Nora","lastName":"ApiOwner","address":"1 API Street",
                     "city":"Test City","telephone":"1234567890"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", containsString("/api/owners/")))
            .andExpect(jsonPath("$.firstName").value("Nora"))
            .andExpect(jsonPath("$.lastName").value("ApiOwner"))
            .andExpect(jsonPath("$.address").value("1 API Street"))
            .andExpect(jsonPath("$.city").value("Test City"))
            .andExpect(jsonPath("$.telephone").value("1234567890"));

        mockMvc.perform(put("/api/owners/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"UpdatedOwner","lastName":"UpdatedLast",
                     "address":"Updated Street","city":"Updated City","telephone":"6085551023"}
                    """))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/owners/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("UpdatedOwner"))
            .andExpect(jsonPath("$.lastName").value("UpdatedLast"))
            .andExpect(jsonPath("$.address").value("Updated Street"))
            .andExpect(jsonPath("$.city").value("Updated City"))
            .andExpect(jsonPath("$.telephone").value("6085551023"));

        mockMvc.perform(put("/api/owners/99999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"Nora","lastName":"Missing","address":"1 API Street",
                     "city":"Test City","telephone":"1234567890"}
                    """))
            .andExpect(status().isNotFound());

        mockMvc.perform(delete("/api/owners/99999"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldDeleteOwnerCreatedThroughTheApi() throws Exception {
        MvcResult created = mockMvc.perform(post("/api/owners")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"Nora","lastName":"DeleteApi","address":"1 API Street",
                     "city":"Test City","telephone":"1234567890"}
                    """))
            .andExpect(status().isCreated())
            .andReturn();

        int ownerId = com.jayway.jsonpath.JsonPath.read(
            created.getResponse().getContentAsString(), "$.id");
        mockMvc.perform(delete("/api/owners/" + ownerId))
            .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturnValidationProblemForInvalidOwner() throws Exception {
        mockMvc.perform(post("/api/owners")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"","lastName":"","address":"","city":"","telephone":"not-a-number"}
                    """))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.detail").value("The request contains invalid or missing parameters"))
            .andExpect(jsonPath("$.title").value("MethodArgumentNotValidException"))
            .andExpect(jsonPath("$.type").value(containsString("/api/owners")))
            .andExpect(jsonPath("$.timestamp").isNotEmpty())
            .andExpect(jsonPath("$.schemaValidationErrors").isArray())
            .andExpect(jsonPath("$.schemaValidationErrors[*].field").value(hasItem("firstName")))
            .andExpect(jsonPath("$.schemaValidationErrors[*].field").value(hasItem("lastName")))
            .andExpect(jsonPath("$.schemaValidationErrors[*].field").value(hasItem("address")))
            .andExpect(jsonPath("$.schemaValidationErrors[*].field").value(hasItem("city")))
            .andExpect(jsonPath("$.schemaValidationErrors[*].field").value(hasItem("telephone")));
    }

    @Test
    void shouldReadAndAddPetForOwner() throws Exception {
        mockMvc.perform(get("/api/owners/1/pets/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Leo"));

        MvcResult createdPet = mockMvc.perform(post("/api/owners/1/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"ApiPet","birthDate":"2017-05-06","type":{"id":1,"name":"cat"}}
                    """))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", containsString("/api/pets/")))
            .andExpect(jsonPath("$.name").value("ApiPet"))
            .andExpect(jsonPath("$.ownerId").value(1))
            .andReturn();

        int createdPetId = com.jayway.jsonpath.JsonPath.read(
            createdPet.getResponse().getContentAsString(), "$.id");
        mockMvc.perform(get("/api/pets/" + createdPetId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("ApiPet"));

        mockMvc.perform(get("/api/owners/99999/pets/1"))
            .andExpect(status().isNotFound());
        mockMvc.perform(get("/api/owners/1/pets/99999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(post("/api/owners/99999/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"MissingOwnerPet","birthDate":"2017-05-06","type":{"id":1,"name":"cat"}}
                    """))
            .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/owners/1/pets/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"UpdatedOwnerPet","birthDate":"2013-01-01",
                     "type":{"id":2,"name":"dog"}}
                    """))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/owners/1/pets/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("UpdatedOwnerPet"))
            .andExpect(jsonPath("$.birthDate").value("2013-01-01"))
            .andExpect(jsonPath("$.type.name").value("dog"));

        mockMvc.perform(put("/api/owners/99999/pets/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"UpdatedOwnerPet","birthDate":"2013-01-01",
                     "type":{"id":1,"name":"cat"}}
                    """))
            .andExpect(status().isNotFound());
        mockMvc.perform(put("/api/owners/1/pets/99999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"MissingPet","birthDate":"2013-01-01",
                     "type":{"id":1,"name":"cat"}}
                    """))
            .andExpect(status().isNotFound());
    }

    @Test
    @Tag("suspected-bug")
    void shouldReadNewlyCreatedPetThroughItsOwner() throws Exception {
        MvcResult createdPet = mockMvc.perform(post("/api/owners/1/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"NestedReadPet","birthDate":"2017-05-06","type":{"id":1,"name":"cat"}}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.ownerId").value(1))
            .andReturn();

        int createdPetId = com.jayway.jsonpath.JsonPath.read(
            createdPet.getResponse().getContentAsString(), "$.id");
        mockMvc.perform(get("/api/pets/" + createdPetId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("NestedReadPet"));
        mockMvc.perform(get("/api/owners/1/pets/" + createdPetId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("NestedReadPet"));
    }

    @Test
    void shouldRejectPetWithFutureBirthDate() throws Exception {
        mockMvc.perform(post("/api/owners/1/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"FuturePet","birthDate":"2999-01-01","type":{"id":1,"name":"cat"}}
                    """))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.schemaValidationErrors").isArray());
    }

    @Test
    void shouldAcceptNullAndRecentPetDatesAndRejectDatesOlderThanFiftyYears() {
        assertThat(validator.validate(new PetAgeProbe(null))).isEmpty();
        assertThat(validator.validate(new PetAgeProbe(LocalDate.now().minusYears(49)))).isEmpty();

        var violations = validator.validate(new PetAgeProbe(LocalDate.now().minusYears(51)));
        assertThat(violations).singleElement()
            .extracting("message").isEqualTo("Birth date cannot be older than 50 years");
    }

    @Test
    void shouldListFindAndUpdatePets() throws Exception {
        mockMvc.perform(get("/api/pets"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").isNumber());

        mockMvc.perform(get("/api/pets/7"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Samantha"));

        mockMvc.perform(get("/api/pets/99999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/pets/7")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":7,"name":"UpdatedPet","birthDate":"2013-01-01",
                     "type":{"id":2,"name":"dog"},"ownerId":2}
                    """))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/pets/7"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("UpdatedPet"))
            .andExpect(jsonPath("$.birthDate").value("2013-01-01"))
            .andExpect(jsonPath("$.type.id").value(2))
            .andExpect(jsonPath("$.type.name").value("dog"));

        mockMvc.perform(put("/api/pets/99999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":99999,"name":"MissingPet","birthDate":"2013-01-01",
                     "type":{"id":1,"name":"cat"}}
                    """))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/pets/99999"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldListReadAndCreatePetTypes() throws Exception {
        mockMvc.perform(get("/api/pettypes"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[*].name").isArray());

        mockMvc.perform(get("/api/pettypes/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("cat"));

        mockMvc.perform(get("/api/pettypes/99999"))
            .andExpect(status().isNotFound());

        MvcResult createdType = mockMvc.perform(post("/api/pettypes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"api-type\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("api-type"))
            .andReturn();

        int id = com.jayway.jsonpath.JsonPath.read(createdType.getResponse().getContentAsString(), "$.id");
        mockMvc.perform(put("/api/pettypes/" + id)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":" + id + ",\"name\":\"updated-api-type\"}"))
            .andExpect(status().isNoContent());
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                .delete("/api/pettypes/" + id))
            .andExpect(status().isNoContent());
        mockMvc.perform(put("/api/pettypes/99999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":99999,\"name\":\"missing\"}"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldListFindAndCreateVeterinarians() throws Exception {
        mockMvc.perform(get("/api/vets"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").isNumber());

        mockMvc.perform(get("/api/vets/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("James"));

        mockMvc.perform(get("/api/vets/99999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(post("/api/vets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"Nora","lastName":"ApiVet",
                     "specialties":[{"name":"surgery"}]}
                    """))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", containsString("/api/vets/")))
            .andExpect(jsonPath("$.firstName").value("Nora"))
            .andExpect(jsonPath("$.lastName").value("ApiVet"))
            .andExpect(jsonPath("$.specialties[0].name").value("surgery"));

        mockMvc.perform(put("/api/vets/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":1,"firstName":"James","lastName":"Carter","specialties":[]}
                    """))
            .andExpect(status().isNoContent());
        mockMvc.perform(put("/api/vets/99999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"Missing","lastName":"Vet","specialties":[]}
                    """))
            .andExpect(status().isNotFound());
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                .delete("/api/vets/99999"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldDeleteVeterinarianCreatedThroughTheApi() throws Exception {
        MvcResult created = mockMvc.perform(post("/api/vets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"Ada","lastName":"DeleteApiVet","specialties":[]}
                    """))
            .andExpect(status().isCreated())
            .andReturn();

        int vetId = com.jayway.jsonpath.JsonPath.read(
            created.getResponse().getContentAsString(), "$.id");
        mockMvc.perform(delete("/api/vets/" + vetId))
            .andExpect(status().isNoContent());
    }

    @Test
    void shouldUpdateVeterinarianWithSpecialty() throws Exception {
        mockMvc.perform(put("/api/vets/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":1,"firstName":"InitialVet","lastName":"MutationCheck",
                     "specialties":[{"id":1,"name":"radiology"}]}
                    """))
            .andExpect(status().isNoContent());
        mockMvc.perform(put("/api/vets/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":1,"firstName":"UpdatedVet","lastName":"MutationCheck",
                     "specialties":[{"id":2,"name":"surgery"}]}
                    """))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/vets/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("UpdatedVet"))
            .andExpect(jsonPath("$.lastName").value("MutationCheck"))
            .andExpect(jsonPath("$.specialties[*].name").value(containsInAnyOrder("surgery")));

        mockMvc.perform(put("/api/vets/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":1,"firstName":"UpdatedVet","lastName":"MutationCheck","specialties":[]}
                    """))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/vets/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.specialties").isEmpty());
    }

    @Test
    void shouldListAndFindSpecialties() throws Exception {
        mockMvc.perform(get("/api/specialties"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[*].name").isArray());

        mockMvc.perform(get("/api/specialties/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("radiology"));

        mockMvc.perform(get("/api/specialties/99999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                .delete("/api/specialties/99999"))
            .andExpect(status().isNotFound());

        Specialty specialty = new Specialty();
        specialty.setName("ApiUpdateSpecialty");
        clinicService.saveSpecialty(specialty);
        mockMvc.perform(put("/api/specialties/" + specialty.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":" + specialty.getId() + ",\"name\":\"UpdatedApiSpecialty\"}"))
            .andExpect(status().isNoContent());
        mockMvc.perform(delete("/api/specialties/" + specialty.getId()))
            .andExpect(status().isNoContent());
        mockMvc.perform(put("/api/specialties/99999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":99999,\"name\":\"missing\"}"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldListAndFindVisits() throws Exception {
        mockMvc.perform(get("/api/visits"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].description").isNotEmpty());

        mockMvc.perform(get("/api/visits/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.description").value("rabies shot"));

        mockMvc.perform(get("/api/visits/99999"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldAddVisitToPet() throws Exception {
        MvcResult createdVisit = mockMvc.perform(post("/api/owners/1/pets/1/visits")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"date\":\"2020-01-02\",\"description\":\"API checkup\"}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", containsString("/api/visits/")))
            .andExpect(jsonPath("$.description").value("API checkup"))
            .andReturn();

        int createdVisitId = com.jayway.jsonpath.JsonPath.read(
            createdVisit.getResponse().getContentAsString(), "$.id");
        mockMvc.perform(get("/api/visits/" + createdVisitId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.description").value("API checkup"));

        mockMvc.perform(put("/api/visits/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"date\":\"2020-02-03\",\"description\":\"updated checkup\"}"))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/visits/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.date").value("2020-02-03"))
            .andExpect(jsonPath("$.description").value("updated checkup"));
        mockMvc.perform(put("/api/visits/99999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"date\":\"2020-02-03\",\"description\":\"missing visit\"}"))
            .andExpect(status().isNotFound());
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders
                .delete("/api/visits/99999"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateUserWithRole() throws Exception {
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"api-user","password":"test-password","enabled":true,
                     "roles":[{"name":"ROLE_OWNER"}]}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.username").value("api-user"))
            .andExpect(jsonPath("$.roles[0].name").value("ROLE_OWNER"));
    }

    @Test
    void shouldMapDuplicateUserConstraintToProblemDetail() throws Exception {
        String user = """
            {"username":"duplicate-api-user","password":"test-password","enabled":true,
             "roles":[{"name":"ROLE_OWNER"}]}
            """;
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON).content(user))
            .andExpect(status().isCreated());

        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON).content(user))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.detail").value(
                "The requested resource could not be processed due to a data constraint violation"));
    }

    @Test
    void shouldReturnUnexpectedProblemForInvalidPageIndex() throws Exception {
        mockMvc.perform(get("/api/v2/owners").param("page", "-1").param("size", "1"))
            .andExpect(status().isInternalServerError())
            .andExpect(jsonPath("$.detail").value(
                "An unexpected error occurred while processing your request"));
    }

    @Test
    void shouldSerializeBindingErrorsWithBodyIdMismatch() {
        BindingErrorsResponse errors = new BindingErrorsResponse(7, 9);

        assertThat(errors.toJSON()).contains("\"fieldName\":\"id\"")
            .contains("\"fieldValue\":\"9\"")
            .contains("does not match pathId: 7");
        assertThat(errors.toString()).contains("bindingErrors");
    }

    @Test
    void shouldHandleValidationExceptionWithoutBindingErrors() throws Exception {
        var bindingResult = new BeanPropertyBindingResult(new Object(), "probe");
        var parameter = new MethodParameter(
            PetAgeProbe.class.getDeclaredConstructor(LocalDate.class), 0);
        var exception = new MethodArgumentNotValidException(parameter, bindingResult);
        var request = new MockHttpServletRequest("POST", "/api/validation-probe");

        var response = exceptionControllerAdvice.handleMethodArgumentNotValidException(exception, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getDetail())
            .isEqualTo("The request contains invalid or missing parameters");
        assertThat(response.getBody().getProperties())
            .containsKey("timestamp")
            .containsEntry("schemaValidationErrors", java.util.List.of());
    }

    @Test
    void shouldRedirectRootToSwaggerUi() throws Exception {
        mockMvc.perform(get("/"))
            .andExpect(status().is3xxRedirection())
            .andExpect(header().string("Location", containsString("/swagger-ui/index.html")));
    }
}
