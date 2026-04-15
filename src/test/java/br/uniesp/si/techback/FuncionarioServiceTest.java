package br.uniesp.si.techback;

import br.uniesp.si.techback.model.Funcionario;
import br.uniesp.si.techback.repository.FuncionarioRepository;
import br.uniesp.si.techback.service.FuncionarioService;
import br.uniesp.si.techback.mapper.FuncionarioMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.persistence.EntityNotFoundException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FuncionarioServiceTest {

    @Mock
    private FuncionarioRepository repository;

    @Mock
    private FuncionarioMapper mapper;

    @InjectMocks
    private FuncionarioService service;

    @Test
    public void testFindById_ShouldReturnFuncionario_WhenIdExists() {
        // Arrange
        Long id = 1L;
        Funcionario funcionario = new Funcionario();
        funcionario.setId(id);
        funcionario.setNome("John Doe");
        funcionario.setCargo("Developer");

        when(repository.findById(id)).thenReturn(Optional.of(funcionario));
        when(mapper.toDto(funcionario)).thenReturn(new FuncionarioDTO(id, "John Doe", "Developer"));

        // Act
        FuncionarioDTO found = service.buscarPorId(id);

        // Assert
        assertThat(found).isNotNull();
        assertThat(found.getNome()).isEqualTo("John Doe");
    }

        @Test
    public void testBuscarPorId_ShouldThrowEntityNotFoundException_WhenIdDoesNotExist() {
        // Arrange
        Long id = 1L;

        when(repository.findById(id)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> service.buscarPorId(id));
    }

    }