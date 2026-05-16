public class TesteClassHora {

    public static void main(String[] args) {

        System.out.println("=== TESTE CONSTRUTOR VAZIO ===");

        Hora h1 = new Hora();

        System.out.println();
        System.out.println("Hora 1: " + h1.getHora1());
        System.out.println("Hora 2: " + h1.getHora2());
        System.out.println("Total de segundos: "
                + h1.getSegundos());

        System.out.println();

        System.out.println("=== TESTE CONSTRUTOR COM PARÂMETROS ===");

        Hora h2 = new Hora(14, 30, 45);

        System.out.println("Hora 1: " + h2.getHora1());
        System.out.println("Hora 2: " + h2.getHora2());
        System.out.println("Total de segundos: "
                + h2.getSegundos());
    }
}