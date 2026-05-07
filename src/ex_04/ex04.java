package ex_04;

class Produto{
    private String nome;
    private double preco;

    // Métodos setters
    public void setNome( String nome){
        this.nome = nome;
    }

    public void setPreco( double preco){
        this.preco = preco;
    }

    // Métodos getters
    public String getNome(){
        return nome;
    }

    public double getPreco(){
        return preco;
    }
}

public class ex04 {
    public static void main(String []args){
        System.out.println("=================================================================");
        System.out.println("                Encapsulamento (Getters e Setters)               ");   
        System.out.println("=================================================================");
        Produto prod1 = new Produto();
        prod1.setNome("Celular");
        prod1.setPreco(1500);
        System.out.println("Produto = " + prod1.getNome());
        System.out.println("Preço = R$ " + prod1.getPreco());
    }
}
