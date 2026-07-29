public class Veiculo {
    //atributos
    public String cor;
    public String marca;
    public String modelo;

    //métodos
    public String acelerar (){
        //retorno
        return "vrum";
    }

    public String frear(){
        //retorno
        return "irii";
    }
    //construtor
    public Veiculo(String cor, String marca, String modelo) {
        this.cor = cor;
        this.marca = marca;
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "Veiculo{" +
                "cor='" + cor + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                '}';
    }
}
