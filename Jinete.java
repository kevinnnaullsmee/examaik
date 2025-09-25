public class Jinete extends Personaje {
    private String caballo;

    public Jinete(String nombre, int nivel, String caballo) {
        super(nombre, nivel);
        this.caballo = caballo;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Caballo: " + caballo);
    }

    @Override
    public void acciondiferente() {
        System.out.println(getNombre() + " Apoya con su habilidad montando a " + caballo);
    }
}
