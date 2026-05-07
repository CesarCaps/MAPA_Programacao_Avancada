package ex_05;

abstract class Funcionario{
    private String nome;
    private double salario;

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setSalario(double salario){
        this.salario = salario;
    }

    public String getNome(){
        return nome;
    }

    public double getSalario(){
        return salario;
    }

    public double calcularBonus(){
        return salario * 0.1;
    }
}

class Gerente extends Funcionario{
    
    public Gerente(String nome, double salario){
        super.setNome(nome);
        super.setSalario(salario);
    }

    @Override
    public double calcularBonus(){
        return getSalario() * 0.2;
    }
}

public class ex05 {
    public static void main(String []args){
        System.out.println("=================================================================");
        System.out.println("                       Herança e Polimorfismo                    ");   
        System.out.println("=================================================================");
        Funcionario f1 = new Gerente("Cesar", 5000.0);
        System.out.println("Funcionário = " + f1.getNome());
        System.out.println("Salário = R$ " + f1.getSalario());
        System.out.println("Bônus = R$ " + f1.calcularBonus());
        System.out.println("Salário Total = " + (f1.getSalario() + f1.calcularBonus()));
    }
}