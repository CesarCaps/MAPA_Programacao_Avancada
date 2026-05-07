package ex_02;

class Retangulo{
    double largura;
    double altura;

    public double calcularArea(){
        return largura * altura;
    }
}

public class ex02 {
    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println("                      Métodos e Construtores                     ");   
        System.out.println("=================================================================");
        Retangulo r1 = new Retangulo();
        r1.largura = 5;
        r1.altura = 3;
        double area = r1.calcularArea();
        System.out.println("A área do retângulo é de " + area);

    }
}
