public class ContaBancaria { 
 
    private double saldo; 
 
    public ContaBancaria(double saldoInicial) { 
        this.saldo = saldoInicial; 
    } 
 
    public void depositar(double valor) { 
        if (valor <= 0) { 
            throw new IllegalArgumentException("Valor inválido"); 
        } 
        this.saldo += valor; 
    } 
 
    public void sacar(double valor) { 
        if (valor <= 0 || valor > saldo) { 
            throw new IllegalArgumentException("Saque inválido"); 
        } 
        this.saldo -= valor; 
} 
public double getSaldo() { 
return saldo; 
} 
}
