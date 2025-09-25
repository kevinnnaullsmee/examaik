public class Personaje {
    private String nombre;
    private int nivel;

    public Personaje(String nombre, int nivel) {
        this.nombre = nombre;
        this.nivel = nivel;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void subirNivel() {
        this.nivel++;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + "Nivel: " + nivel);
    }

    public void acciondiferente() {
        System.out.println(nombre + " realizan una accion parecida.");
    }
}
