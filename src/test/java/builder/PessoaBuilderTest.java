package builder;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PessoaBuilderTest {

    @Test
    void deveRetornarExcecaoParaPessoaSemId() {
        try {
            PessoaBuilder PessoaBuilder = new PessoaBuilder();
            Pessoa pessoa = PessoaBuilder
                    .setNome("Pessoa 1")
                    .setEmail("pessoa1@email.com")
                    .build();
           fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Id inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaPessoaSemNome() {
        try {
            PessoaBuilder PessoaBuilder = new PessoaBuilder();
            Pessoa pessoa = PessoaBuilder
                    .setId(1)
                    .setEmail("pessoa1@email.com")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nome inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarPessoaValida() {
        PessoaBuilder PessoaBuilder = new PessoaBuilder();
        Pessoa pessoa = PessoaBuilder
                .setId(1)
                .setNome("Pessoa 1")
                .setEmail("pessoa1@email.com")
                .build();

        assertNotNull(pessoa);
    }

}
