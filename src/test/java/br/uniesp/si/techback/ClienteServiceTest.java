package br.uniesp.si.techback;

import br.uniesp.si.techback.dto.ClienteDTO;
import br.uniesp.si.techback.mapper.ClienteMapper;
import br.uniesp.si.techback.model.Cliente;
import br.uniesp.si.techback.repository.ClienteRepository;
import br.uniesp.si.techback.service.ClienteService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private ClienteMapper clienteMapper;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    public void whenBuscarPorId_entaoRetornaClienteDTO() {
        // given
        Long id = 1L;
        Cliente cliente = new Cliente();
        cliente.setId(id);
        cliente.setNome("Cliente Teste");
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setId(id);
        clienteDTO.setNome("Cliente Teste");

        when(clienteRepository.findById(id)).thenReturn(Optional.of(cliente));
        when(clienteMapper.clienteToClienteDTO(cliente)).thenReturn(clienteDTO);

        // when
        ClienteDTO clienteRetornado = clienteService.buscarPorId(id);

        // then
        assertEquals(clienteDTO, clienteRetornado);
    }

    @Test
    public void whenBuscarPorIdInexistente_entaoLancaEntityNotFoundException() {
        // given
        Long id = 1L;

        when(clienteRepository.findById(id)).thenReturn(Optional.empty());

        // when
        assertThrows(EntityNotFoundException.class, () -> clienteService.buscarPorId(id));
    }
}