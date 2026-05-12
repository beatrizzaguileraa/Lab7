import java.util.arraylist;

public class gestionsismos {
    private arraylist<sismo> listasismos;

    public gestionsismos() {
        this.listasismos = new arraylist<>();
    }

    public void registrarsismo(object region, object epicentro, object magnitud) throws sismoinvalidoexception {
        // validacion de tipos de datos segun requerimiento
        if (!(region instanceof string) || !(epicentro instanceof string) || !(magnitud instanceof float)) {
            throw new sismoinvalidoexception("error: tipos de datos invalidos para el registro del sismo.");
        }

        sismo nuevosismo = new sismo((string) region, (string) epicentro, (float) magnitud);
        listasismos.add(nuevosismo);
        system.out.println("sismo registrado con exito.");
    }
}
