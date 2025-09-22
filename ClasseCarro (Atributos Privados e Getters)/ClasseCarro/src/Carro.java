public class Carro {
    private String marca;
    private int ano;
    
    public Carro(String marca, int ano) {
        this.marca = marca;
        this.ano = ano;
    }
    
    public String getMarca() {
        return marca;
    }

    public int getAno() {
        return ano;
    }

    public static void main(String[] args) {
        Carro c1 = new Carro("BMW", 2022);
        System.out.println("Marca: " + c1.getMarca() + ", Ano: " + c1.getAno());
    }
}
