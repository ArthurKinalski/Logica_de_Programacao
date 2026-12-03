package aulapoo;

public class Carro {

    String marca;
    String modelo;
    String cor;
    int ano;

    public Carro(String marca, String modelo,
            String cor, int ano) {

        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;

    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if (ano < 1900) {
            System.out.println("Digite um valor valido (> 1900)");
            return;
        }
        this.ano = ano;
    }

    public void ligar() {
        System.out.println("O carro esta ligado!!");
    }

    public void acelerar() {
        System.out.println("O carro esta acelerando!!");
    }

    public void frear() {
        System.out.println("O carro esta freando!!á");
    }
}
