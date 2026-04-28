public class Main {
    public static void main(String[] args) {
        GestorAcademico gestor = new GestorAcademico();
        String resultado = gestor.procesarInscripcion("EST001", "CUR001");
        System.out.println(resultado);
    }
}
