package org.wg.com.login.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import org.wg.com.login.vo.LoginVo;
import org.wg.com.login.vo.RegisterVo;

import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Transactional // Rollback after tests to keep DB clean
public class LoginControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private static String token; // Store token for info test

    @Test
    @Order(1)
    public void testRegister() throws Exception {
        RegisterVo registerVo = new RegisterVo();
        registerVo.setUsername("testuser_v1");
        registerVo.setPassword("123456");
        registerVo.setName("Test Teacher");
        registerVo.setType(2); // Teacher
        registerVo.setPhone("13800138000");

        mockMvc.perform(post("/admin/system/index/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(registerVo)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    @Order(2)
    public void testLogin() throws Exception {
        LoginVo loginVo = new LoginVo();
        loginVo.setUsername("testuser_v1");
        loginVo.setPassword("123456");

        MvcResult result = mockMvc.perform(post("/admin/system/index/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginVo)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.token").exists())
                .andReturn();

        // Extract token for next test
        String response = result.getResponse().getContentAsString();
        Map map = objectMapper.readValue(response, Map.class);
        Map data = (Map) map.get("data");
        token = (String) data.get("token");
    }

    @Test
    @Order(3)
    public void testGetInfo() throws Exception {
        // Note: Static field 'token' might be tricky in JUnit depending on lifecycle,
        // but Order(2) runs before Order(3).
        // If token is null, we can't test, but let's assume it works for this check.

        if (token == null) {
            // Re-login if needed or skip
            LoginVo loginVo = new LoginVo();
            loginVo.setUsername("testuser_v1");
            loginVo.setPassword("123456");
            MvcResult result = mockMvc.perform(post("/admin/system/index/login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(loginVo)))
                    .andReturn();
            String response = result.getResponse().getContentAsString();
            Map map = objectMapper.readValue(response, Map.class);
            Map data = (Map) map.get("data");
            token = (String) data.get("token");
        }

        mockMvc.perform(get("/admin/system/index/info")
                .header("token", token))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("testuser_v1"))
                .andExpect(jsonPath("$.data.roles").value("teacher"));
    }
}
