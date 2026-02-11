package datos;

public class Main1 {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.modelo = "2020";
        carro.marca = "Suzuki";

        carro.setPlaca("ghd234");

        System.out.println("Placa registrada: " + carro.getPlaca());
    }
}