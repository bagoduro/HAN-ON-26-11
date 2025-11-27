import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContaBancariaTest {

    private ContaBancaria conta;

    @BeforeAll
    public static void beforeAll() {
        System.out.println("Iniciando testes da classe ContaBancaria...");
    }

    @AfterAll
    public static void afterAll() {
        System.out.println("Todos os testes foram finalizados.");
    }

    @BeforeEach
    public void beforeEach() {
        conta = new ContaBancaria(100.00);
    }

    @AfterEach
    public void afterEach() {
        System.out.println("Teste finalizado. Estado atual do saldo: " + conta.getSaldo());
    }

    @Test
    public void testDepositoValido() {
        conta.depositar(50.00);
        assertEquals(150.00, conta.getSaldo());
    }

    @Test
    public void testDepositoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            conta.depositar(-10.00);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            conta.depositar(0.00);
        });
    }

    @Test
    public void testSaqueValido() {
        conta.sacar(30.00);
        assertEquals(70.00, conta.getSaldo());
    }

    @Test
    public void testSaqueInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            conta.sacar(150.00);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            conta.sacar(-20.00);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            conta.sacar(0.00);
        });
    }
}
