import java.util.ArrayList;

public class Curso {
    String nombre;
    ArrayList<String> estudiante = new ArrayList<>();

    public void agregar(String nombre) {
        estudiante.add(nombre);
    }

    public void mostrar() {
        for (String nombre : estudiante) {
            System.out.println(nombre);
        }
    }
}