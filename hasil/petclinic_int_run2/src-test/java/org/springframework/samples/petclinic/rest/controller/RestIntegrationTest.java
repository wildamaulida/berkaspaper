package org.springframework.samples.petclinic.rest.controller;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.samples.petclinic.rest.advice.ExceptionControllerAdvice;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.LocalDate;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:petclinic-rest;DB_CLOSE_DELAY=-1")
@AutoConfigureMockMvc
@ActiveProfiles({"h2", "jdbc"})
@Transactional
class RestIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ExceptionControllerAdvice exceptionControllerAdvice;

    @Test
    void shouldSearchAndPageOwnersAndReturnNotFoundForMissingOwner() throws Exception {
        mockMvc.perform(get("/api/owners").param("lastName", "Dav"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)))
            .andExpect(jsonPath("$[0].lastName").value("Davis"));

        mockMvc.perform(get("/api/owners"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(10)));

        mockMvc.perform(get("/api/owners").param("lastName", "NoSuchOwner"))
            .andExpect(status().isNotFound());

        mockMvc.perform(get("/api/owners/999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(get("/api/v2/owners").param("page", "1").param("size", "2"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.page").value(1))
            .andExpect(jsonPath("$.size").value(2))
            .andExpect(jsonPath("$.totalElements").value(10))
            .andExpect(jsonPath("$.totalPages").value(5))
            .andExpect(jsonPath("$.content", hasSize(2)));

        mockMvc.perform(get("/api/v2/owners"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.page").value(0))
            .andExpect(jsonPath("$.size").value(20))
            .andExpect(jsonPath("$.totalElements").value(10))
            .andExpect(jsonPath("$.totalPages").value(1))
            .andExpect(jsonPath("$.content", hasSize(10)));
    }

    @Test
    void shouldCreateUpdateAndDeleteOwner() throws Exception {
        MvcResult created = mockMvc.perform(post("/api/owners")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"Test","lastName":"Owner","address":"12 Main St",
                     "city":"Springfield","telephone":"5555555555"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.firstName").value("Test"))
            .andReturn();
        int ownerId = JsonPath.read(created.getResponse().getContentAsString(), "$.id");
        assertEquals("/api/owners/" + ownerId, created.getResponse().getHeader("Location"));

        mockMvc.perform(put("/api/owners/{ownerId}", ownerId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"Updated","lastName":"Changed","address":"14 Main St",
                     "city":"Madison","telephone":"5550000000"}
                    """))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/owners/{ownerId}", ownerId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("Updated"))
            .andExpect(jsonPath("$.lastName").value("Changed"))
            .andExpect(jsonPath("$.address").value("14 Main St"))
            .andExpect(jsonPath("$.city").value("Madison"))
            .andExpect(jsonPath("$.telephone").value("5550000000"));

        mockMvc.perform(delete("/api/owners/{ownerId}", ownerId))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/owners/{ownerId}", ownerId))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldReportOwnerValidationErrorsAsProblemDetail() throws Exception {
        mockMvc.perform(post("/api/owners")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"","lastName":"Owner","address":"12 Main St",
                     "city":"Springfield","telephone":"bad"}
                    """))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.title").value("MethodArgumentNotValidException"))
            .andExpect(jsonPath("$.type").value("http://localhost/api/owners"))
            .andExpect(jsonPath("$.timestamp").exists())
            .andExpect(jsonPath("$.detail").value("The request contains invalid or missing parameters"))
            .andExpect(jsonPath("$.schemaValidationErrors", hasSize(3)))
            .andExpect(jsonPath("$.schemaValidationErrors[0].field").exists());
    }

    @Test
    void shouldCreateUpdateAndFindOwnerPetAndAddVisit() throws Exception {
        MvcResult createdPet = mockMvc.perform(post("/api/owners/1/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"Milo","birthDate":"2020-01-02","type":{"id":2,"name":"dog"}}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("Milo"))
            .andExpect(jsonPath("$.birthDate").value("2020-01-02"))
            .andExpect(jsonPath("$.ownerId").value(1))
            .andExpect(jsonPath("$.type.id").value(2))
            .andExpect(jsonPath("$.type.name").value("dog"))
            .andReturn();
        int petId = JsonPath.read(createdPet.getResponse().getContentAsString(), "$.id");
        assertEquals("/api/pets/" + petId, createdPet.getResponse().getHeader("Location"));

        mockMvc.perform(get("/api/owners/1/pets/{petId}", petId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Milo"));

        mockMvc.perform(put("/api/owners/1/pets/{petId}", petId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"Milo Updated","birthDate":"2019-03-04",
                     "type":{"id":6,"name":"hamster"}}
                    """))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/owners/1/pets/{petId}", petId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Milo Updated"))
            .andExpect(jsonPath("$.birthDate").value("2019-03-04"))
            .andExpect(jsonPath("$.type.id").value(6));

        mockMvc.perform(get("/api/owners/999/pets/{petId}", petId))
            .andExpect(status().isNotFound());

        mockMvc.perform(get("/api/owners/1/pets/999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(post("/api/owners/999/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"Milo","birthDate":"2020-01-02","type":{"id":2,"name":"dog"}}
                    """))
            .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/owners/1/pets/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"Missing Pet","birthDate":"2020-01-02",
                     "type":{"id":2,"name":"dog"}}
                    """))
            .andExpect(status().isNotFound());

        MvcResult createdOwnerVisit = mockMvc.perform(post("/api/owners/6/pets/7/visits")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"date":"2024-01-01","description":"annual check"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.description").value("annual check"))
            .andExpect(jsonPath("$.petId").value(7))
            .andReturn();
        int ownerVisitId = JsonPath.read(createdOwnerVisit.getResponse().getContentAsString(), "$.id");
        assertEquals("/api/visits/" + ownerVisitId, createdOwnerVisit.getResponse().getHeader("Location"));
        assertEquals(1, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM visits WHERE pet_id = ? AND description = ?",
            Integer.class, 7, "annual check"));
    }

    @Test
    void shouldRejectPetWithFutureBirthDate() throws Exception {
        String birthDate = LocalDate.now().plusDays(1).toString();
        mockMvc.perform(post("/api/owners/1/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"Future Pet","birthDate":"%s","type":{"id":2,"name":"dog"}}
                    """.formatted(birthDate)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.schemaValidationErrors", hasSize(1)))
            .andExpect(jsonPath("$.schemaValidationErrors[0].field").value("birthDate"));
    }

    @Test
    void shouldListUpdateAndDeletePets() throws Exception {
        mockMvc.perform(get("/api/pets"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(13)));

        mockMvc.perform(get("/api/pets/2"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Basil"));

        mockMvc.perform(get("/api/pets/999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/pets/2")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":2,"name":"Basil Updated","birthDate":"2011-07-05",
                     "type":{"id":6,"name":"hamster"}}
                    """))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/pets/2"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Basil Updated"))
            .andExpect(jsonPath("$.birthDate").value("2011-07-05"))
            .andExpect(jsonPath("$.type.id").value(6));

        mockMvc.perform(delete("/api/pets/2"))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/pets/2"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateUpdateAndDeletePetType() throws Exception {
        mockMvc.perform(get("/api/pettypes"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(6)));

        mockMvc.perform(get("/api/pettypes/999"))
            .andExpect(status().isNotFound());

        MvcResult created = mockMvc.perform(post("/api/pettypes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"ferret"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("ferret"))
            .andReturn();
        int petTypeId = JsonPath.read(created.getResponse().getContentAsString(), "$.id");
        assertEquals("/api/pettypes/" + petTypeId, created.getResponse().getHeader("Location"));

        mockMvc.perform(put("/api/pettypes/{petTypeId}", petTypeId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":%d,"name":"updated ferret"}
                    """.formatted(petTypeId)))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/pettypes/{petTypeId}", petTypeId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("updated ferret"));

        mockMvc.perform(delete("/api/pettypes/{petTypeId}", petTypeId))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/pettypes/{petTypeId}", petTypeId))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateUpdateAndDeleteSpecialty() throws Exception {
        mockMvc.perform(get("/api/specialties"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(3)));

        mockMvc.perform(get("/api/specialties/999"))
            .andExpect(status().isNotFound());

        MvcResult created = mockMvc.perform(post("/api/specialties")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"dermatology"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("dermatology"))
            .andReturn();
        int specialtyId = JsonPath.read(created.getResponse().getContentAsString(), "$.id");
        assertEquals("/api/specialties/" + specialtyId, created.getResponse().getHeader("Location"));

        mockMvc.perform(put("/api/specialties/{specialtyId}", specialtyId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":%d,"name":"ophthalmology"}
                    """.formatted(specialtyId)))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/specialties/{specialtyId}", specialtyId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("ophthalmology"));

        mockMvc.perform(delete("/api/specialties/{specialtyId}", specialtyId))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/specialties/{specialtyId}", specialtyId))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateUpdateAndDeleteVetsWithAndWithoutSpecialties() throws Exception {
        mockMvc.perform(get("/api/vets"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(6)));

        mockMvc.perform(get("/api/vets/999"))
            .andExpect(status().isNotFound());

        MvcResult created = mockMvc.perform(post("/api/vets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"Taylor","lastName":"Test","specialties":[{"name":"surgery"}]}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.specialties", hasSize(1)))
            .andExpect(jsonPath("$.specialties[0].name").value("surgery"))
            .andReturn();
        int vetId = JsonPath.read(created.getResponse().getContentAsString(), "$.id");
        assertEquals("/api/vets/" + vetId, created.getResponse().getHeader("Location"));

        mockMvc.perform(put("/api/vets/{vetId}", vetId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":%d,"firstName":"Updated","lastName":"Provider",
                     "specialties":[{"name":"surgery"}]}
                    """.formatted(vetId)))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/vets/{vetId}", vetId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("Updated"))
            .andExpect(jsonPath("$.lastName").value("Provider"))
            .andExpect(jsonPath("$.specialties", hasSize(1)))
            .andExpect(jsonPath("$.specialties[0].name").value("surgery"));

        mockMvc.perform(put("/api/vets/{vetId}", vetId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":%d,"firstName":"Taylor","lastName":"Test","specialties":[]}
                    """.formatted(vetId)))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/vets/{vetId}", vetId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.specialties", hasSize(0)));

        mockMvc.perform(delete("/api/vets/{vetId}", vetId))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/vets/{vetId}", vetId))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateUpdateDeleteAndFindVisits() throws Exception {
        mockMvc.perform(get("/api/visits"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(4)));

        mockMvc.perform(get("/api/visits/999"))
            .andExpect(status().isNotFound());

        MvcResult created = mockMvc.perform(post("/api/visits")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"date":"2024-02-01","description":"new visit","petId":7}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.description").value("new visit"))
            .andExpect(jsonPath("$.petId").value(7))
            .andReturn();
        int visitId = JsonPath.read(created.getResponse().getContentAsString(), "$.id");
        assertEquals("/api/visits/" + visitId, created.getResponse().getHeader("Location"));

        mockMvc.perform(put("/api/visits/{visitId}", visitId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"date":"2024-02-02","description":"updated visit"}
                    """))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/visits/{visitId}", visitId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.description").value("updated visit"))
            .andExpect(jsonPath("$.date").value("2024-02-02"));

        mockMvc.perform(delete("/api/visits/{visitId}", visitId))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/visits/{visitId}", visitId))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldHandleDataIntegrityAndUnexpectedServiceErrors() throws Exception {
        mockMvc.perform(post("/api/visits")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"date":"2024-02-01","description":"invalid pet reference","petId":9999}
                    """))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.status").value(404))
            .andExpect(jsonPath("$.title").value("DataIntegrityViolationException"))
            .andExpect(jsonPath("$.detail")
                .value("The requested resource could not be processed due to a data constraint violation"));

        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"empty-roles","password":"secret","enabled":true,"roles":[]}
                    """))
            .andExpect(status().isInternalServerError())
            .andExpect(jsonPath("$.status").value(500))
            .andExpect(jsonPath("$.title").value("IllegalArgumentException"))
            .andExpect(jsonPath("$.detail")
                .value("An unexpected error occurred while processing your request"));
    }

    @Test
    void shouldReturnNotFoundForMissingResourcesOnUpdateAndDelete() throws Exception {
        mockMvc.perform(put("/api/owners/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"Missing","lastName":"Owner","address":"12 Main St",
                     "city":"Springfield","telephone":"5555555555"}
                    """))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/owners/999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/pets/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":999,"name":"Missing","birthDate":"2020-01-02",
                     "type":{"id":2,"name":"dog"}}
                    """))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/pets/999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/pettypes/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":999,"name":"missing"}
                    """))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/pettypes/999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/specialties/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":999,"name":"missing"}
                    """))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/specialties/999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/vets/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"id":999,"firstName":"Taylor","lastName":"Test","specialties":[]}
                    """))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/vets/999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/visits/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"date":"2024-02-02","description":"missing visit"}
                    """))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/visits/999"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateUserWithRequestedRoles() throws Exception {
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"api-user","password":"secret","enabled":true,
                     "roles":[{"name":"OWNER_ADMIN"}]}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.username").value("api-user"))
            .andExpect(jsonPath("$.enabled").value(true))
            .andExpect(jsonPath("$.roles", hasSize(1)))
            .andExpect(jsonPath("$.roles[0].name").value("ROLE_OWNER_ADMIN"));
    }

    @Test
    void shouldRedirectRootToSwaggerUi() throws Exception {
        mockMvc.perform(get("/"))
            .andExpect(status().isFound())
            .andExpect(header().string("Location", "/swagger-ui/index.html"));
    }

    @Test
    void shouldSerializeBodyIdAndSpringBindingErrors() {
        BindingErrorsResponse empty = new BindingErrorsResponse();
        assertEquals("[]", empty.toJSON());

        BindingErrorsResponse bodyIdOnly = new BindingErrorsResponse(7);
        assertTrue(bodyIdOnly.toJSON().contains("\"objectName\":\"body\""));
        assertTrue(bodyIdOnly.toJSON().contains("\"fieldName\":\"id\""));
        assertTrue(bodyIdOnly.toJSON().contains("\"fieldValue\":\"7\""));
        assertTrue(bodyIdOnly.toJSON().contains("\"errorMessage\":\"must not be specified\""));
        assertTrue(bodyIdOnly.toString().contains("BindingError [objectName=body, fieldName=id"));

        BindingErrorsResponse mismatchedIds = new BindingErrorsResponse(5, 7);
        assertTrue(mismatchedIds.toJSON().contains("\"errorMessage\":\"does not match pathId: 5\""));

        BindingErrorsResponse matchingIds = new BindingErrorsResponse(5, 5);
        assertEquals("[]", matchingIds.toJSON());

        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "owner");
        bindingResult.addError(new FieldError("owner", "lastName", "Invalid", false, null, null, "must be valid"));
        matchingIds.addAllErrors(bindingResult);
        String serializedErrors = matchingIds.toJSON();
        assertTrue(serializedErrors.contains("\"objectName\":\"owner\""));
        assertTrue(serializedErrors.contains("\"fieldName\":\"lastName\""));
        assertTrue(serializedErrors.contains("\"fieldValue\":\"Invalid\""));
        assertTrue(serializedErrors.contains("\"errorMessage\":\"must be valid\""));
    }

    @Test
    void shouldReturnEmptyValidationErrorListForBindingExceptionWithoutFieldErrors() {
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "body");
        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(null, bindingResult);
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setServerName("localhost");
        request.setRequestURI("/api/owners");

        ResponseEntity<ProblemDetail> response =
            exceptionControllerAdvice.handleMethodArgumentNotValidException(exception, request);

        assertEquals(400, response.getStatusCode().value());
        assertEquals(java.util.List.of(), response.getBody().getProperties().get("schemaValidationErrors"));
    }

    @Test
    void shouldReturnNotFoundWhenResourceListsAreEmpty() throws Exception {
        jdbcTemplate.update("DELETE FROM visits");
        jdbcTemplate.update("DELETE FROM vet_specialties");
        jdbcTemplate.update("DELETE FROM pets");
        jdbcTemplate.update("DELETE FROM vets");
        jdbcTemplate.update("DELETE FROM specialties");
        jdbcTemplate.update("DELETE FROM owners");
        jdbcTemplate.update("DELETE FROM types");

        mockMvc.perform(get("/api/owners"))
            .andExpect(status().isNotFound());
        mockMvc.perform(get("/api/pets"))
            .andExpect(status().isNotFound());
        mockMvc.perform(get("/api/pettypes"))
            .andExpect(status().isNotFound());
        mockMvc.perform(get("/api/specialties"))
            .andExpect(status().isNotFound());
        mockMvc.perform(get("/api/vets"))
            .andExpect(status().isNotFound());
        mockMvc.perform(get("/api/visits"))
            .andExpect(status().isNotFound());
    }
}
