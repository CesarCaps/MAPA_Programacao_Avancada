package ex_01;

class Pessoa{
    String nome;
    int idade;
    String cidade;
}

public class ex01 {
    public static void main(String args[]){
        System.out.println("=================================================================");
        System.out.println("                        Classes e objetos                        ");   
        System.out.println("=================================================================");
        Pessoa p1 = new Pessoa();
        p1.nome = "Cesar";
        p1.idade = 27;
        p1.cidade = "Apucarana";
        System.out.println("Nome = " + p1.nome);
        System.out.println("Idade = " + p1.idade);
        System.out.println("Cidade = " + p1.cidade);
    }
}
