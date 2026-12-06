package com.cwa.crud_java;

import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.cookie;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CrudJavaApplicationTests {
	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void csrfEndpointReturnsTokenForCrossOriginFrontend() throws Exception {
		MvcResult result = mockMvc.perform(get("/api/auth/csrf")
				.header("Origin", "https://parc-automobile.onrender.com"))
			.andExpect(status().isOk())
			.andExpect(header().string("Access-Control-Allow-Origin",
				"https://parc-automobile.onrender.com"))
			.andExpect(header().string("Access-Control-Allow-Credentials", "true"))
			.andExpect(cookie().exists("XSRF-TOKEN"))
			.andExpect(jsonPath("$.token").isNotEmpty())
			.andReturn();

		Cookie csrfCookie = result.getResponse().getCookie("XSRF-TOKEN");
		assertEquals("None", csrfCookie.getAttribute("SameSite"));
		assertTrue(csrfCookie.getSecure());
	}

	@Test
	void corsPreflightAllowsPatchAndRequiredHeaders() throws Exception {
		mockMvc.perform(options("/api/vehicules")
				.header("Origin", "https://parc-automobile.onrender.com")
				.header("Access-Control-Request-Method", "PATCH")
				.header("Access-Control-Request-Headers",
					"Content-Type, X-XSRF-TOKEN, Authorization"))
			.andExpect(status().isOk())
			.andExpect(header().string("Access-Control-Allow-Origin",
				"https://parc-automobile.onrender.com"))
			.andExpect(header().string("Access-Control-Allow-Credentials", "true"))
			.andExpect(header().string("Access-Control-Allow-Methods",
				org.hamcrest.Matchers.containsString("PATCH")))
			.andExpect(header().string("Access-Control-Allow-Headers",
				org.hamcrest.Matchers.containsString("X-XSRF-TOKEN")))
			.andExpect(header().string("Access-Control-Allow-Headers",
				org.hamcrest.Matchers.containsString("Authorization")))
			.andExpect(header().string("Access-Control-Allow-Headers",
				org.hamcrest.Matchers.containsString("Content-Type")));
	}

	@Test
	void csrfHeaderIsRequiredAndValidatedForProtectedRequests() throws Exception {
		mockMvc.perform(put("/api/vehicules/1"))
			.andExpect(status().isForbidden());

		MvcResult csrfResult = mockMvc.perform(get("/api/auth/csrf"))
			.andExpect(status().isOk())
			.andReturn();
		Cookie csrfCookie = csrfResult.getResponse().getCookie("XSRF-TOKEN");

		mockMvc.perform(put("/api/vehicules/1")
				.cookie(csrfCookie)
				.header("X-XSRF-TOKEN", csrfCookie.getValue()))
			.andExpect(status().isUnauthorized());
	}

}
