package br.uniesp.si.techback.service;

import br.uniesp.si.techback.dto.ClienteDTO;
import br.uniesp.si.techback.mapper.ClienteMapper;
import br.uniesp.si.techback.model.Cliente;
import br.uniesp.si.techback.repository.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteDTO salvar(ClienteDTO clienteDTO) {
        log.info("Salvando cliente: {}", clienteDTO);
        Cliente cliente = clienteMapper.clienteDTOToCliente(clienteDTO);
        Cliente clienteSalvo = clienteRepository.save(cliente);
        return clienteMapper.clienteToClienteDTO(clienteSalvo);
    }

    public Page<ClienteDTO> listar(Pageable pageable) {
        log.info("Listando clientes com paginação: {}", pageable);
        Page<Cliente> clientes = clienteRepository.findAll(pageable);
        return clientes.map(clienteMapper::clienteToClienteDTO);
    }

    public ClienteDTO buscarPorId(Long id) {
        log.info("Buscando cliente com ID: {}", id);
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com o ID: " + id));
        return clienteMapper.clienteToClienteDTO(cliente);
    }

    public ClienteDTO atualizar(Long id, ClienteDTO clienteDTO) {
        log.info("Atualizando cliente com ID: {} e dados: {}", id, clienteDTO);
        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com o ID: " + id));

        // Atualizar os dados do clienteExistente com os dados do clienteDTO
        Cliente clienteAtualizado = clienteMapper.clienteDTOToCliente(clienteDTO);
        clienteAtualizado.setId(id);
        clienteAtualizado = clienteRepository.save(clienteAtualizado);

        return clienteMapper.clienteToClienteDTO(clienteAtualizado);
    }

    public void excluir(Long id) {
        log.info("Excluindo cliente com ID: {}", id);
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com o ID: " + id));
        clienteRepository.delete(cliente);
    }
}