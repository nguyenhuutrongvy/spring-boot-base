package com.example.insurance;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class FilterControllerIntegrationTest {

  @Autowired private MockMvc mockMvc;

  @Test
  void shouldFilterPoliciesUsingAndOperatorAndJoin() throws Exception {
    String requestBody =
        """
                {
                  "searchRequestDto": [
                    { "column": "productType", "value": "HEALTH", "operation": "EQUAL" },
                    { "column": "city", "value": "Seattle", "operation": "JOIN", "joinTable": "customer" }
                  ],
                  "globalOperator": "AND"
                }
                """;

    mockMvc
        .perform(
            post("/api/v1/filter/specification")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.data.length()").value(1))
        .andExpect(jsonPath("$.data[0].policyNumber").value("POL-1004"));
  }

  @Test
  void shouldReturn400WhenValidationFails() throws Exception {
    String invalidRequest =
        """
                {
                  "searchRequestDto": [],
                  "globalOperator": "INVALID_OP"
                }
                """;

    mockMvc
        .perform(
            post("/api/v1/filter/specification")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidRequest))
        .andExpect(status().isBadRequest());
  }
}
