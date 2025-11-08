package segundobimestre.exercicio.excecao.contas;

public class ContaBancaria {
    private double saldo;
    private double limite;

    // Construtor
    public ContaBancaria(double valorSaldo, double valorLimite) {
        this.saldo = valorSaldo;
        this.limite = valorLimite;
    }

    // Retorna o saldo atual
    public double getSaldo() {
        return saldo;
    }

    // Retorna o limite (protected)
    protected double getLimite() {
        return limite;
    }

    // Retorna saldo + limite
    public double getSaldoComLimite() {
        return saldo + limite;
    }

    // Saque com regras
    public boolean sacar(double valor) throws ContaException {
        if (valor > 500) {
            throw new ContaException("Erro: Saques acima de R$ 500,00 não são permitidos.");
        }
        if (valor > getSaldoComLimite()) {
            throw new ContaException("Erro: Saldo insuficiente considerando o limite.");
        }

        saldo -= valor;
        return true;
    }

    // Depósito com regras
    public void depositar(double valor) throws ContaException {
        if (valor > 1000) {
            throw new ContaException("Erro: Depósitos acima de R$ 1.000,00 não são permitidos.");
        }

        saldo += valor;
    }
}
