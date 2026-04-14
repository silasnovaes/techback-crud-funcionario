package br.uniesp.si.techback;

import br.uniesp.si.techback.controller.FuncionarioController;
import br.uniesp.si.techback.service.FuncionarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@WebMvcTest(FuncionarioController.class)
public class FuncionarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FuncionarioService service;

    @Test
    public void testGetFuncionarioById_ShouldReturnOk_WhenIdExists() throws Exception {
        // Arrange
        Long id = 1L;

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.get("/funcionarios/" + id)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    public void testGetFuncionarioById_ShouldReturnNotFound_WhenIdDoesNotExist() throws Exception {
        // Arrange
        Long id = 100L;

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.get("/funcionarios/" + id)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }
}