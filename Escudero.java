public class Escudero extends Personaje {
    private String tarea;

    public Escudero(String nombre, int nivel, String tarea) {
        super(nombre, nivel);
        this.tarea = tarea;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tarea: " + tarea);
    }

    @Override
    public void acciondiferente() {
        System.out.println(getNombre() + " sorprende con su inteligencia ayudando a " + tarea);
    }
}
