package ex_03;

class ContaBancaria {
    String titular;
    double saldo;

    public void depositar(double valor){
        saldo += valor;
    }

    public void sacar(double valor){
        if(saldo < valor){
            System.out.println("Saldo insuficiente para saque.");
        }else{
            saldo -= valor;
        }
    }
}

public class ex03 {
    public static void main(String args[]){
        System.out.println("=================================================================");
        System.out.println("              Conta Bancária (Construtor e Métodos)              ");   
        System.out.println("=================================================================");
        ContaBancaria conta001 = new ContaBancaria();
        conta001.titular = "Cesar";
        conta001.saldo = 15000;         // Quem me dera....
        System.out.println("Saldo inicial: R$" + conta001.saldo);
        conta001.sacar(16000);   // Dispara o saldo insuficiente
        conta001.sacar(1500);    // Realiza saque válido
        System.out.println("Saldo atual: R$" + conta001.saldo);
        conta001.depositar(3500);  // Realiza depósito
        System.out.println("Saldo final: R$" + conta001.saldo);
    }
}
