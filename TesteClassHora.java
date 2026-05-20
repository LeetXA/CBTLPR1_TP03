public class TesteClassHora {

    //Letícia Amaral Xavier CB303920X - Fernanda Cristina Oliveira Pinheiro  CB3038751
    //2. Agora, desenvolva um programa capaz de testar a classe e os métodos desenvolvidos no exercício anterior.

    public static void main(String[] args) {

        System.out.println("=== TESTE CONSTRUTOR VAZIO ===");

        Hora h1 = new Hora();

        System.out.println("\nHora no formato 24h: " + h1.getHora1());
        System.out.println("Hora no formato 12h: " + h1.getHora2());
        System.out.println("Total de segundos: " + h1.getSegundos());

        
        System.out.println("\n=== TESTE CONSTRUTOR COM PARÂMETROS ===");

        Hora h2 = new Hora(14, 30, 45);

        System.out.println("Hora no formato 24h: " + h2.getHora1());
        System.out.println("Hora no formato 12h: " + h2.getHora2());
        System.out.println("Total de segundos: " + h2.getSegundos());


        System.out.println("\n=== TESTE DOS GETTERS ===");

        System.out.println("Hora: " + h2.getHor());
        System.out.println("Minuto: " + h2.getMin());
        System.out.println("Segundo: " + h2.getSeg());


        System.out.println("\n=== TESTE DOS SETTERS COM PARÂMETROS ===");

        h2.setHor(22);
        h2.setMin(15);
        h2.setSeg(10);

        System.out.println("Nova hora: " + h2.getHora1());
        System.out.println("Formato AM/PM: " + h2.getHora2());
        System.out.println("Total de segundos: " + h2.getSegundos());


        System.out.println("\n=== TESTE DOS SETTERS SEM PARÂMETROS ===");

        System.out.println("Digite novos valores para h2:");

        h2.setHor();
        h2.setMin();
        h2.setSeg();

        System.out.println("\nHora atualizada: " + h2.getHora1());
        System.out.println("Formato AM/PM: " + h2.getHora2());
        System.out.println("Total de segundos: " + h2.getSegundos());


        System.out.println("\n=== TESTE DE VALORES INVÁLIDOS ===");

        try {
            h2.setHor(30);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao definir hora: " + e.getMessage());
        }

        try {
            h2.setMin(80);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao definir minuto: " + e.getMessage());
        }

        try {
            h2.setSeg(100);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao definir segundo: " + e.getMessage());
        }

        System.out.println("\n=== FIM DOS TESTES ===");
    }
}
