package org.springframework.samples.petclinic;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.samples.petclinic.rest.controller.OwnerRestController;
import org.springframework.samples.petclinic.rest.advice.ExceptionControllerAdvice;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:rest_api;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
    "petclinic.security.enable=false"
})
@AutoConfigureMockMvc
class RestApiIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OwnerRestController ownerRestController;

    @Autowired
    private ExceptionControllerAdvice exceptionControllerAdvice;

    @Test
    void shouldReturnOwnerWithNestedPetDetails() throws Exception {
        mockMvc.perform(get("/api/owners/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("George"))
            .andExpect(jsonPath("$.lastName").value("Franklin"))
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Leo")));
    }

    @Test
    void shouldReturnNotFoundForMissingOwnerPetAndEmptyOwnerSearch() throws Exception {
        mockMvc.perform(get("/api/owners/999999"))
            .andExpect(status().isNotFound())
            .andExpect(content().string(""));

        mockMvc.perform(get("/api/owners/1/pets/999999"))
            .andExpect(status().isNotFound())
            .andExpect(content().string(""));

        mockMvc.perform(post("/api/owners/999999/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "name": "Orphan",
                      "birthDate": "2020-01-02",
                      "type": {"id": 1, "name": "cat"}
                    }
                    """))
            .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/owners/999999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "firstName": "Missing",
                      "lastName": "Owner",
                      "address": "1 Test Street",
                      "city": "Testville",
                      "telephone": "1234567890"
                    }
                    """))
            .andExpect(status().isNotFound());

        mockMvc.perform(delete("/api/owners/999999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(get("/api/pets/999999"))
            .andExpect(status().isNotFound())
            .andExpect(content().string(""));

        mockMvc.perform(put("/api/pets/999999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "id": 999999,
                      "name": "Missing",
                      "birthDate": "2020-01-02",
                      "type": {"id": 1, "name": "cat"},
                      "ownerId": 1,
                      "visits": []
                    }
                    """))
            .andExpect(status().isNotFound());

        mockMvc.perform(delete("/api/pets/999999"))
            .andExpect(status().isNotFound());

        mockMvc.perform(put("/api/owners/1/pets/999999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "name": "Missing",
                      "birthDate": "2020-01-02",
                      "type": {"id": 1, "name": "cat"}
                    }
                    """))
            .andExpect(status().isNotFound());

        mockMvc.perform(get("/api/owners").param("lastName", "NoSuchOwner"))
            .andExpect(status().isNotFound())
            .andExpect(content().string(""));

        mockMvc.perform(get("/api/pettypes/999999"))
            .andExpect(status().isNotFound());
        mockMvc.perform(get("/api/specialties/999999"))
            .andExpect(status().isNotFound());
        mockMvc.perform(get("/api/vets/999999"))
            .andExpect(status().isNotFound());
        mockMvc.perform(get("/api/visits/999999"))
            .andExpect(status().isNotFound());
        mockMvc.perform(put("/api/visits/999999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "date": "2022-01-02",
                      "description": "Missing"
                    }
                    """))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/visits/999999"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnFilteredAndPagedOwners() throws Exception {
        mockMvc.perform(get("/api/owners"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(10));

        mockMvc.perform(get("/api/owners").param("lastName", "Franklin"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].lastName").value("Franklin"));

        mockMvc.perform(get("/api/v2/owners").param("page", "1").param("size", "3"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.page").value(1))
            .andExpect(jsonPath("$.size").value(3))
            .andExpect(jsonPath("$.totalElements").value(10))
            .andExpect(jsonPath("$.content").isArray());

        mockMvc.perform(get("/api/v2/owners"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.page").value(0))
            .andExpect(jsonPath("$.size").value(20));
    }

    @Test
    void shouldCreateOwnerAndReturnResourceLocation() throws Exception {
        String location = mockMvc.perform(post("/api/owners")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "firstName": "Api",
                      "lastName": "Owner",
                      "address": "5 Test Street",
                      "city": "Testville",
                      "telephone": "1234567890"
                    }
                    """))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", org.hamcrest.Matchers.containsString("/api/owners/")))
            .andExpect(jsonPath("$.firstName").value("Api"))
            .andExpect(jsonPath("$.pets").isArray())
            .andReturn()
            .getResponse()
            .getHeader("Location");
        int ownerId = Integer.parseInt(location.substring(location.lastIndexOf('/') + 1));

        mockMvc.perform(put("/api/owners/{ownerId}", ownerId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "firstName": "ApiUpdated",
                      "lastName": "OwnerUpdated",
                      "address": "6 Test Street",
                      "city": "Newville",
                      "telephone": "0987654321"
                    }
                    """))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/owners/{ownerId}", ownerId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("ApiUpdated"))
            .andExpect(jsonPath("$.lastName").value("OwnerUpdated"))
            .andExpect(jsonPath("$.address").value("6 Test Street"))
            .andExpect(jsonPath("$.city").value("Newville"))
            .andExpect(jsonPath("$.telephone").value("0987654321"));

        mockMvc.perform(put("/api/owners/{ownerId}", ownerId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "firstName": "Api",
                      "lastName": "Owner",
                      "address": "5 Test Street",
                      "city": "Testville",
                      "telephone": "1234567890"
                    }
                    """))
            .andExpect(status().isNoContent());

        mockMvc.perform(delete("/api/owners/{ownerId}", ownerId))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/owners/{ownerId}", ownerId))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldDescribeInvalidOwnerInputInProblemResponse() throws Exception {
        mockMvc.perform(post("/api/owners")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "firstName": "",
                      "lastName": "Invalid",
                      "address": "1 Test Street",
                      "city": "Testville"
                    }
                    """))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.title").value("MethodArgumentNotValidException"))
            .andExpect(jsonPath("$.schemaValidationErrors").isArray())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("telephone")));
    }

    @Test
    void shouldReturnEmptyValidationErrorsWhenExceptionHasNoBindingErrors() {
        MethodArgumentNotValidException exception = mock(MethodArgumentNotValidException.class);
        BindingResult bindingResult = mock(BindingResult.class);
        HttpServletRequest request = mock(HttpServletRequest.class);
        when(exception.getBindingResult()).thenReturn(bindingResult);
        when(bindingResult.hasErrors()).thenReturn(false);
        when(request.getMethod()).thenReturn("POST");
        when(request.getRequestURI()).thenReturn("/api/owners");
        when(request.getRequestURL()).thenReturn(new StringBuffer("http://localhost/api/owners"));

        var response = exceptionControllerAdvice.handleMethodArgumentNotValidException(exception, request);

        assertThat(response.getStatusCode().value()).isEqualTo(400);
        assertThat(response.getBody().getDetail())
            .isEqualTo("The request contains invalid or missing parameters");
        assertThat(response.getBody().getProperties().get("schemaValidationErrors")).isEqualTo(java.util.List.of());
    }

    @Test
    void shouldCreateAndRetrieveOwnerPetOverHttp() throws Exception {
        String location = mockMvc.perform(post("/api/owners/1/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "name": "ApiPet",
                      "birthDate": "2020-01-02",
                      "type": {"id": 1, "name": "client-supplied-name"}
                    }
                    """))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", org.hamcrest.Matchers.containsString("/api/pets/")))
            .andExpect(jsonPath("$.name").value("ApiPet"))
            .andReturn()
            .getResponse()
            .getHeader("Location");
        int petId = Integer.parseInt(location.substring(location.lastIndexOf('/') + 1));

        mockMvc.perform(get("/api/owners/1/pets/{petId}", petId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("ApiPet"))
            .andExpect(jsonPath("$.ownerId").value(1))
            .andExpect(jsonPath("$.type.name").value("cat"));

        mockMvc.perform(put("/api/owners/1/pets/{petId}", petId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "name": "ApiOwnerPetUpdated",
                      "birthDate": "2021-02-03",
                      "type": {"id": 2, "name": "dog"}
                    }
                    """))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/owners/1/pets/{petId}", petId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("ApiOwnerPetUpdated"))
            .andExpect(jsonPath("$.birthDate").value("2021-02-03"))
            .andExpect(jsonPath("$.type.name").value("dog"));

        mockMvc.perform(put("/api/pets/{petId}", petId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "id": %d,
                      "name": "StandaloneUpdated",
                      "birthDate": "2021-03-04",
                      "type": {"id": 1, "name": "cat"},
                      "ownerId": 1,
                      "visits": []
                    }
                    """.formatted(petId)))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/pets/{petId}", petId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("StandaloneUpdated"))
            .andExpect(jsonPath("$.birthDate").value("2021-03-04"))
            .andExpect(jsonPath("$.type.id").value(1))
            .andExpect(jsonPath("$.type.name").value("cat"))
            .andExpect(jsonPath("$.ownerId").value(1));

        mockMvc.perform(delete("/api/pets/{petId}", petId))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/pets/{petId}", petId))
            .andExpect(status().isNotFound());
    }

    @ParameterizedTest
    @ValueSource(strings = {"9999-12-31", "1700-01-01"})
    void shouldRejectBirthDatesOutsideSupportedAgeRange(String birthDate) throws Exception {
        mockMvc.perform(post("/api/owners/1/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "name": "InvalidAgePet",
                      "birthDate": "%s",
                      "type": {"id": 1, "name": "cat"}
                    }
                    """.formatted(birthDate)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.schemaValidationErrors").isArray())
            .andExpect(jsonPath("$.schemaValidationErrors.length()").value(1))
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Birth date")));
    }

    @Test
    void shouldRejectPetWithoutBirthDate() throws Exception {
        mockMvc.perform(post("/api/owners/1/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "name": "MissingBirthDate",
                      "type": {"id": 1, "name": "cat"}
                    }
                    """))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.schemaValidationErrors.length()").value(1))
            .andExpect(content().string(org.hamcrest.Matchers.containsString("birthDate")));
    }

    @Test
    void shouldAcceptBirthDatesAtTheAgeValidationLimits() throws Exception {
        LocalDate today = LocalDate.now();
        for (LocalDate birthDate : java.util.List.of(today, today.minusYears(50))) {
            String location = mockMvc.perform(post("/api/owners/1/pets")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {
                          "name": "BoundaryPet",
                          "birthDate": "%s",
                          "type": {"id": 1, "name": "cat"}
                        }
                        """.formatted(birthDate)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.birthDate").value(birthDate.toString()))
                .andReturn()
                .getResponse()
                .getHeader("Location");
            int petId = Integer.parseInt(location.substring(location.lastIndexOf('/') + 1));
            mockMvc.perform(delete("/api/pets/{petId}", petId))
                .andExpect(status().isNoContent());
        }
    }

    @Test
    void shouldReadPetTypesSpecialtiesVisitsAndVets() throws Exception {
        mockMvc.perform(get("/api/pettypes"))
            .andExpect(status().isOk())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("cat")));

        mockMvc.perform(get("/api/specialties"))
            .andExpect(status().isOk())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("radiology")));

        mockMvc.perform(get("/api/visits"))
            .andExpect(status().isOk())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("rabies shot")));

        mockMvc.perform(get("/api/vets/2"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.lastName").value("Leary"))
            .andExpect(content().string(org.hamcrest.Matchers.containsString("radiology")));

        mockMvc.perform(get("/api/vets"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].specialties").isArray());

        mockMvc.perform(get("/api/pets"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].ownerId").value(1));

        mockMvc.perform(get("/api/visits/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.petId").value(7));
    }

    @Test
    void shouldCreateUpdateAndDeleteSpecialtyAndVet() throws Exception {
        String specialtyLocation = mockMvc.perform(post("/api/specialties")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"ApiSpecialty\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("ApiSpecialty"))
            .andReturn()
            .getResponse()
            .getHeader("Location");
        int specialtyId = Integer.parseInt(specialtyLocation.substring(specialtyLocation.lastIndexOf('/') + 1));

        mockMvc.perform(get("/api/specialties/{specialtyId}", specialtyId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(specialtyId));

        mockMvc.perform(put("/api/specialties/{specialtyId}", specialtyId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":" + specialtyId + ",\"name\":\"ApiSpecialtyUpdated\"}"))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/specialties/{specialtyId}", specialtyId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("ApiSpecialtyUpdated"));
        mockMvc.perform(put("/api/specialties/999999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":999999,\"name\":\"Missing\"}"))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/specialties/999999"))
            .andExpect(status().isNotFound());

        String noSpecialtyVetLocation = mockMvc.perform(post("/api/vets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "firstName": "No",
                      "lastName": "Specialty",
                      "specialties": []
                    }
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.specialties").isEmpty())
            .andReturn()
            .getResponse()
            .getHeader("Location");
        int noSpecialtyVetId = Integer.parseInt(
            noSpecialtyVetLocation.substring(noSpecialtyVetLocation.lastIndexOf('/') + 1));
        mockMvc.perform(delete("/api/vets/{vetId}", noSpecialtyVetId))
            .andExpect(status().isNoContent());

        String vetLocation = mockMvc.perform(post("/api/vets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "firstName": "Api",
                      "lastName": "Vet",
                      "specialties": [{"name": "radiology"}]
                    }
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.specialties[0].id").value(1))
            .andExpect(jsonPath("$.specialties[0].name").value("radiology"))
            .andReturn()
            .getResponse()
            .getHeader("Location");
        int vetId = Integer.parseInt(vetLocation.substring(vetLocation.lastIndexOf('/') + 1));

        mockMvc.perform(get("/api/vets/{vetId}", vetId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("Api"))
            .andExpect(jsonPath("$.specialties[0].name").value("radiology"));

        mockMvc.perform(put("/api/vets/{vetId}", vetId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "firstName": "ApiUpdated",
                      "lastName": "VetWithSpecialty",
                      "specialties": [{"name": "radiology"}]
                    }
                    """))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/vets/{vetId}", vetId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("ApiUpdated"))
            .andExpect(jsonPath("$.specialties[0].name").value("radiology"));

        mockMvc.perform(put("/api/vets/{vetId}", vetId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "firstName": "ApiFinal",
                      "lastName": "VetUpdated",
                      "specialties": []
                    }
                    """))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/vets/{vetId}", vetId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("ApiFinal"))
            .andExpect(jsonPath("$.lastName").value("VetUpdated"))
            .andExpect(jsonPath("$.specialties").isEmpty());

        mockMvc.perform(delete("/api/vets/{vetId}", vetId))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/vets/{vetId}", vetId))
            .andExpect(status().isNotFound());
        mockMvc.perform(put("/api/vets/999999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "firstName": "Missing",
                      "lastName": "Vet",
                      "specialties": []
                    }
                    """))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/vets/999999"))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/specialties/{specialtyId}", specialtyId))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/specialties/{specialtyId}", specialtyId))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateReadUpdateAndDeleteVisitOverHttp() throws Exception {
        String location = mockMvc.perform(post("/api/visits")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "date": "2021-03-04",
                      "description": "Api visit",
                      "petId": 1
                    }
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.description").value("Api visit"))
            .andExpect(jsonPath("$.petId").value(1))
            .andReturn()
            .getResponse()
            .getHeader("Location");
        int visitId = Integer.parseInt(location.substring(location.lastIndexOf('/') + 1));

        mockMvc.perform(get("/api/visits/{visitId}", visitId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.date").value("2021-03-04"));

        mockMvc.perform(put("/api/visits/{visitId}", visitId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "date": "2021-03-05",
                      "description": "Updated API visit"
                    }
                    """))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/visits/{visitId}", visitId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.date").value("2021-03-05"))
            .andExpect(jsonPath("$.description").value("Updated API visit"));
        mockMvc.perform(delete("/api/visits/{visitId}", visitId))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/visits/{visitId}", visitId))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateUserAndNormalizeRoleThroughService() throws Exception {
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "username": "api-test-user",
                      "password": "test-password",
                      "enabled": true,
                      "roles": [{"name": "API_TEST"}]
                    }
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.username").value("api-test-user"))
            .andExpect(jsonPath("$.roles[0].name").value("ROLE_API_TEST"));
    }

    @Test
    void shouldTranslatePetTypeForeignKeyViolationToProblemResponse() throws Exception {
        mockMvc.perform(post("/api/owners/1/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "name": "InvalidTypePet",
                      "birthDate": "2020-01-02",
                      "type": {"id": 999999, "name": "missing"}
                    }
                    """))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.title").value("DataIntegrityViolationException"))
            .andExpect(jsonPath("$.detail").value(
                "The requested resource could not be processed due to a data constraint violation"));
    }

    @Test
    void shouldCreateUpdateAndDeletePetType() throws Exception {
        String location = mockMvc.perform(post("/api/pettypes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"ApiType\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("ApiType"))
            .andReturn()
            .getResponse()
            .getHeader("Location");
        int typeId = Integer.parseInt(location.substring(location.lastIndexOf('/') + 1));

        mockMvc.perform(get("/api/pettypes/{petTypeId}", typeId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("ApiType"));

        mockMvc.perform(put("/api/pettypes/{petTypeId}", typeId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":" + typeId + ",\"name\":\"ApiTypeUpdated\"}"))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/pettypes/{petTypeId}", typeId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("ApiTypeUpdated"));

        mockMvc.perform(delete("/api/pettypes/{petTypeId}", typeId))
            .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/pettypes/{petTypeId}", typeId))
            .andExpect(status().isNotFound());
        mockMvc.perform(put("/api/pettypes/999999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":999999,\"name\":\"Missing\"}"))
            .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/pettypes/999999"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldApplyControllerPaginationDefaultsToNullArguments() {
        var page = ownerRestController.listOwnersPage(null, null, null);

        assertThat(page.getStatusCode().value()).isEqualTo(200);
        assertThat(page.getBody().getPage()).isZero();
        assertThat(page.getBody().getSize()).isEqualTo(20);
        assertThat(ownerRestController.getRequest()).isEmpty();
    }

    @Test
    void shouldAddVisitThroughOwnerAndPetRouteAndReturnPetRelationship() throws Exception {
        String location = mockMvc.perform(post("/api/owners/1/pets/1/visits")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "date": "2022-04-05",
                      "description": "Owner route visit"
                    }
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.description").value("Owner route visit"))
            .andExpect(jsonPath("$.petId").value(1))
            .andReturn()
            .getResponse()
            .getHeader("Location");
        int visitId = Integer.parseInt(location.substring(location.lastIndexOf('/') + 1));

        mockMvc.perform(delete("/api/visits/{visitId}", visitId))
            .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturnProblemDetailForServiceExceptionAndRedirectRoot() throws Exception {
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\":\"missing-role-user\"}"))
            .andExpect(status().isInternalServerError())
            .andExpect(jsonPath("$.title").value("IllegalArgumentException"))
            .andExpect(jsonPath("$.type").value("http://localhost/api/users"))
            .andExpect(jsonPath("$.detail").value(
                "An unexpected error occurred while processing your request"))
            .andExpect(jsonPath("$.timestamp").exists())
            .andExpect(jsonPath("$.schemaValidationErrors").isEmpty());

        mockMvc.perform(get("/"))
            .andExpect(status().isFound())
            .andExpect(header().string("Location",
                org.hamcrest.Matchers.endsWith("swagger-ui/index.html")));
    }
}
