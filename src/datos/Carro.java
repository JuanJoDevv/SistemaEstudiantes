package datos;

public class Carro {
    public String modelo;
    public String marca;
    private String placa;

    public void setPlaca(String placa) {
        if (placa != null && !placa.isEmpty()) {
            this.placa = placa;
        } else {
            System.out.println("Error: La placa no es válida.");
        }
    }

    public String getPlaca() {
        return placa;
    }
}