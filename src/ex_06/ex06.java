package ex_06;

abstract class Veiculo{

    public void Mover(){
        System.out.println("O veículo está se movendo...");
    }
}

class Carro extends Veiculo{

    @Override
    public void Mover(){
        System.out.println("O carro está se movendo rapidamente");
    }
}

class Bicicleta extends Veiculo{

    @Override
    public void Mover(){
        System.out.println("A bicicleta está se movendo lentamente");
    }
}


public class ex06 {
    public static void main(String []args){
        System.out.println("=================================================================");
        System.out.println("          Sistema de Veículos (Herança e Polimorfismo)           ");   
        System.out.println("=================================================================");
        Veiculo carro = new Carro();
        Veiculo bicicleta = new Bicicleta();
        carro.Mover();
        bicicleta.Mover();
    }
}