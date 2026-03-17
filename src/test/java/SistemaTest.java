import static org.junit.jupiter.api.Assertions.*;

import api.projeto.Auth;
import api.projeto.Calculadora;
import api.projeto.Carrinho;
import api.projeto.Negocio;
import org.junit.jupiter.api.Test;


public class SistemaTest {

    Calculadora calc = new Calculadora();
    Auth auth = new Auth();
    Negocio negocio = new Negocio();
    Carrinho carrinho = new Carrinho();

    // NIVEL 1

    // CENARIO: SOMA DE VALORES
    @Test
    void testeSomaPositivos() {
        assertEquals(5, calc.somar(2,3));
    }

    // CENARIO: SOMA DE NEGATIVOS DE VALORES
    @Test
    void testeSomaNegativo() {
        assertEquals(3, calc.somar(5,-2));
    }

    // CENARIO: SUBTRACAO DE VALORES
    @Test
    void testeSubtracao() {
        assertEquals(4, calc.subtrair(7,3));
    }

    // CENARIO: MULTIPLICACAO DE VALORES
    @Test
    void testeMultiplicacao() {
        assertEquals(12, calc.multiplicar(4,3));
    }

    // CENARIO: DIVISAO DE VALORES
    @Test
    void testeDivisao() {
        assertEquals(5, calc.dividir(10,2));
    }

    // CENARIO: DIVISAO DE VALORES POR ZERO
    @Test
    void testeDivisaoZero() {
        assertThrows(ArithmeticException.class, () -> {
            calc.dividir(10,0);
        });
    }

    // NIVEL 2

    // CENARIO: LOGIN VALIDO
    @Test
    void testeLoginValido() {
        assertTrue(auth.login("admin","123"));
    }

    // CENARIO: LOGIN INVALIDO
    @Test
    void testeLoginInvalido() {
        assertFalse(auth.login("admin","errado"));
    }

    // CENARIO: USUARIO VAZIO
    @Test
    void testeUsuarioVazio() {
        assertFalse(auth.login("", "123"));
    }

    // CENARIO: SENHA VAZIA
    @Test
    void testeSenhaVazia() {
        assertFalse(auth.login("admin",""));
    }

    // CENARIO: EMAIL VALIDO
    @Test
    void testeEmailValido() {
        assertTrue(auth.emailValido("teste@email.com"));
    }

    // CENARIO: EMAIL INVALIDO
    @Test
    void testeEmailInvalido() {
        assertFalse(auth.emailValido("testeemail.com"));
    }

    // NIVEL 3

    // CENARIO: DESCONTO 10%
    @Test
    void testeDesconto10() {
        assertEquals(90, negocio.desconto(100));
    }

    // CENARIO: DESCONTO VIP
    @Test
    void testeDescontoVIP() {
        assertEquals(80, negocio.descontoVIP(100));
    }

    // CENARIO: MEDIA ALUNO
    @Test
    void testeMediaAluno() {
        assertEquals(7, negocio.media(6,8));
    }

    // CENARIO: ALUNO APROVADO
    @Test
    void testeAlunoAprovado() {
        assertTrue(negocio.aprovado(7));
    }

    // CENARIO: ALUNO REPROVADO
    @Test
    void testeAlunoReprovado() {
        assertFalse(negocio.aprovado(5));
    }

    // NIVEL 4

    // CENARIO: ADICIONAR ITEM
    @Test
    void testeAdicionarItem() {
        carrinho.adicionarItem("Mouse",50);
        assertEquals(1, carrinho.totalItens());
    }

    // CENARIO: LOGIN VALIDO
    @Test
    void testeRemoverItem() {
        carrinho.adicionarItem("Mouse",50);
        carrinho.removerItem("Mouse");
        assertEquals(0, carrinho.totalItens());
    }

    // CENARIO: TOTAL CARRINHO
    @Test
    void testeTotalCarrinho() {
        carrinho.adicionarItem("Mouse",50);
        carrinho.adicionarItem("Teclado",100);
        assertEquals(150, carrinho.total());
    }
}