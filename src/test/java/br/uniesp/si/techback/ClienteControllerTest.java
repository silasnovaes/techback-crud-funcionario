package br.uniesp.si.techback;

import br.uniesp.si.techback.controller.ClienteController;
import br.uniesp.si.techback.dto.ClienteDTO;
import br.uniesp.si.techback.service.ClienteService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ClienteController.class)
public class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClienteService clienteService;

    @Test
    public void whenBuscarPorId_entaoRetorna200() throws Exception {
        // given
        Long id = 1L;
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setId(id);
        clienteDTO.setNome("Cliente Teste");

        when(clienteService.buscarPorId(id)).thenReturn(clienteDTO);

        // when
        mockMvc.perform(get("/clientes/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    public void whenBuscarPorIdInexistente_entaoRetorna404() throws Exception {
        // given
        Long id = 1L;

        when(clienteService.buscarPorId(id)).thenThrow(new EntityNotFoundException("Cliente não encontrado"));

        // when
        mockMvc.perform(get("/clientes/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}