package br.uniesp.si.techback.controller;

import br.uniesp.si.techback.dto.ClienteDTO;
import br.uniesp.si.techback.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@Slf4j
@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    @Operation(summary = "Criar um novo cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cliente criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    public ResponseEntity<ClienteDTO> salvar(@Valid @RequestBody ClienteDTO clienteDTO) {
        log.info("Recebida requisição para salvar cliente: {}", clienteDTO);
        ClienteDTO clienteSalvo = clienteService.salvar(clienteDTO);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}")
                .buildAndExpand(clienteSalvo.getId()).toUri();
        return ResponseEntity.created(uri).body(clienteSalvo);
    }

    @GetMapping
    @Operation(summary = "Listar clientes com paginação")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de clientes retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    public ResponseEntity<Page<ClienteDTO>> listar(@PageableDefault(size = 10) Pageable pageable) {
        log.info("Recebida requisição para listar clientes com paginação: {}", pageable);
        Page<ClienteDTO> clientes = clienteService.listar(pageable);
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar cliente por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    public ResponseEntity<ClienteDTO> buscarPorId(@PathVariable Long id) {
        log.info("Recebida requisição para buscar cliente com ID: {}", id);
        try {
            ClienteDTO cliente = clienteService.buscarPorId(id);
            return ResponseEntity.ok(cliente);
        } catch (jakarta.persistence.EntityNotFoundException e) {
            log.error("Cliente não encontrado com o ID: {}", id, e);
            return ResponseEntity.notFound().build();
        }

    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar cliente por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    public ResponseEntity<ClienteDTO> atualizar(@PathVariable Long id, @Valid @RequestBody ClienteDTO clienteDTO) {
        log.info("Recebida requisição para atualizar cliente com ID: {} e dados: {}", id, clienteDTO);
        try {
            ClienteDTO clienteAtualizado = clienteService.atualizar(id, clienteDTO);
            return ResponseEntity.ok(clienteAtualizado);
        } catch (jakarta.persistence.EntityNotFoundException e) {
            log.error("Cliente não encontrado com o ID: {}", id, e);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir cliente por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cliente excluído com sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        log.info("Recebida requisição para excluir cliente com ID: {}", id);
        try {
            clienteService.excluir(id);
            return ResponseEntity.noContent().build();
        } catch (jakarta.persistence.EntityNotFoundException e) {
            log.error("Cliente não encontrado com o ID: {}", id, e);
            return ResponseEntity.notFound().build();
        }
    }
}