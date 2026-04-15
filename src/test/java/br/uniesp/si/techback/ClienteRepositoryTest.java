package br.uniesp.si.techback;

import br.uniesp.si.techback.model.Cliente;
import br.uniesp.si.techback.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class ClienteRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ClienteRepository clienteRepository;

    @Test
    public void whenBuscarPorId_entaoRetornaCliente() {
        // given
        Cliente cliente = new Cliente();
        cliente.setNome("Cliente Teste");
        cliente.setEmail("cliente@teste.com");
        cliente.setCpf("12345678900");
        cliente.setTelefone("11999999999");
        entityManager.persist(cliente);
        entityManager.flush();

        // when
        Cliente clienteEncontrado = clienteRepository.findById(cliente.getId()).orElse(null);

        // then
        assertThat(clienteEncontrado).isNotNull();
        assertThat(clienteEncontrado.getNome()).isEqualTo(cliente.getNome());
    }

    @Test
    public void whenBuscarPorIdInexistente_entaoNaoRetornaCliente() {
        // when
        Cliente clienteEncontrado = clienteRepository.findById(999L).orElse(null);

        // then
        assertThat(clienteEncontrado).isNull();
    }
}