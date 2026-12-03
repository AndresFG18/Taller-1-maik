import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        Estudiante estudiante1 = new Estudiante();
        estudiante1.nombre = "Juan";
        estudiante1.jornada = Jornada.TARDE;

        Estudiante estudiante2 = new Estudiante();
        estudiante2.nombre = "Andres";
        estudiante2.jornada = Jornada.MAÑANA;

        Estudiante estudiante3 = new Estudiante();
        estudiante3.nombre = "Samuel";
        estudiante3.jornada = Jornada.MAÑANA;

        
        Estudiante estudiante4 = new Estudiante();
        estudiante4.nombre = "Doña sandra";
        estudiante4.jornada = Jornada.TARDE;


        estudiantes.add(estudiante1);
        estudiantes.add(estudiante2);
        estudiantes.add(estudiante3);
        estudiantes.add(estudiante4);

        for (Estudiante est : estudiantes) {
            if (est.jornada == Jornada.TARDE) {
                System.out.println(est.nombre);
            }
        }
    }
}