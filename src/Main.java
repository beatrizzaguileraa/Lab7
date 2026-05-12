public class main {
    public static void main(string[] args) {
        gestionsismos gestion = new gestionsismos();

        try {
            gestion.registrarsismo("valparaiso", "costa central", 5.2f);
        } catch (sismoinvalidoexception e) {
            system.out.println(e.getmessage());
        }

        try {
            system.out.println("intentando registrar dato erroneo...");
            gestion.registrarsismo("biobio", "concepcion", "ocho punto dos");
        } catch (sismoinvalidoexception e) {
            system.out.println("excepcion capturada: " + e.getmessage());
        }
    }
}
