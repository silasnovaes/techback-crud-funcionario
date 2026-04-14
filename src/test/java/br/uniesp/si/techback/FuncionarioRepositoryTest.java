package br.uniesp.si.techback;

import br.uniesp.si.techback.model.Funcionario;
import br.uniesp.si.techback.repository.FuncionarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class FuncionarioRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private FuncionarioRepository repository;

    @Test
    public void testFindById_ShouldReturnFuncionario_WhenIdExists() {
        // Arrange
        Funcionario funcionario = new Funcionario();
        funcionario.setNome("John Doe");
        funcionario.setCargo("Developer");
        entityManager.persist(funcionario);
        entityManager.flush();

        // Act
        Optional<Funcionario> found = repository.findById(funcionario.getId());

        // Assert
        assertThat(found).isPresent();
        assertThat(found.get().getNome()).isEqualTo("John Doe");
    }

    @Test
    public void testFindById_ShouldReturnEmptyOptional_WhenIdDoesNotExist() {
        // Act
        Optional<Funcionario> found = repository.findById(100L);

        // Assert
        assertThat(found).isEmpty();
    }
}