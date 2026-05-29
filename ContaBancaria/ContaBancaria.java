package ContaBancaria;

public class ContaBancaria {
    private String titular;
    private double saldo;
    private int numeroConta;


    public ContaBancaria(String titular, double saldo, int numeroConta)
{
    this.titular = titular;
    this.saldo = saldo;
    this.numeroConta = numeroConta;

}

    public void depositar(double valor) {

        if (valor <= 0) {
            System.out.println("O valor do depósito deve ser maior que zero.");
            return;
        }

        this.saldo += valor;

        System.out.println("Depósito realizado com sucesso.");
    }
    
 public void sacar(double valor)
 {
   if (valor <= 0 ){
    System.out.println("Valor de saque inválido. O valor deve ser positivo.");
    return;
   }
   if (valor > saldo){
    System.out.println("Saldo insulficiente para saque. ");
    return;
   }

    this.saldo -= valor;
    System.out.println("Saque de " + valor + " realizado com sucesso.");

 }

 
    public void exibirInformacoes() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("Número da Conta: " + numeroConta);
    }

    public static void main(String[] args) {

        ContaBancaria conta1 =
                new ContaBancaria("Leonardo", 1000.0, 2323);

        System.out.println("=== DADOS INICIAIS ===");
        conta1.exibirInformacoes();

        System.out.println();

        System.out.println("=== REALIZANDO DEPÓSITO ===");
        conta1.depositar(200);

        System.out.println();

        System.out.println("=== DADOS APÓS DEPÓSITO ===");
        conta1.exibirInformacoes();

        System.out.println();

        System.out.println("=== REALIZANDO SAQUE ===");
        conta1.sacar(150);

        System.out.println();

        System.out.println("=== DADOS FINAIS ===");
        conta1.exibirInformacoes();

    }

}
