package padroescriacao.builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoBuilderTest {

    @Test
    void deveRetornarExcecaoParaProdutoSemNome() {
        try {
            Produto produto = new ProdutoBuilder()
                    .setPreco(50.0)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nome inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaProdutoSemPreco() {
        try {
            Produto produto = new ProdutoBuilder()
                    .setNome("Caderno")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Preço inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarProdutoValido() {
        Produto produto = new ProdutoBuilder()
                .setNome("Teclado")
                .setPreco(120.00)
                .setCategoria("Periféricos")
                .build();

        assertNotNull(produto);
        assertEquals("Teclado", produto.getNome());
        assertEquals(120.00, produto.getPreco());
        assertEquals("Periféricos", produto.getCategoria());
    }
}
