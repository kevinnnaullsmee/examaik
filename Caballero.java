public class Caballero extends Personaje {
    private String arma;

    public Caballero(String nombre, int nivel, String arma) {
        super(nombre, nivel);
        this.arma = arma;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Arma: " + arma);
    }

    @Override
    public void acciondiferente() {
        System.out.println(getNombre() + " Ayuda en el campo con su fuerza usando la " + arma);
    }
}
