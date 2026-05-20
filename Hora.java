import java.util.Scanner;
import java.util.InputMismatchException;

//Letícia Amaral Xavier CB303920X - Fernanda Cristina Oliveira Pinheiro  CB3038751
//1. Crie a classe Hora conforme especificado...

public class Hora {

    private int hora;
    private int min;
    private int seg;

    Scanner entrada = new Scanner(System.in);

    // Construtor vazio
    public Hora() {

        do {
            try {
                System.out.print("Digite a hora (0-23): ");
                hora = entrada.nextInt();

                if (hora < 0 || hora > 23) {
                    System.out.println("Hora inválida!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números!");
                entrada.nextLine();
                hora = -1;
            }
        } while (hora < 0 || hora > 23);

        do {
            try{
                System.out.print("Digite os minutos (0-59): ");
                min = entrada.nextInt();

                if (min < 0 || min > 59) {
                    System.out.println("Minuto inválido!");
                }
            }catch (InputMismatchException e) {
                System.out.println("Digite apenas números!");
                entrada.nextLine();
                min = -1;
            }
        } while (min < 0 || min > 59);

        do {
            try{
                System.out.print("Digite os segundos (0-59): ");
                seg = entrada.nextInt();

                if (seg < 0 || seg > 59) {
                    System.out.println("Segundo inválido!");
                }
            }catch (InputMismatchException e) {
                System.out.println("Digite apenas números!");
                entrada.nextLine();
                seg = -1;
            }
        }while(seg<0||seg>59);
    }

    // Construtor com parametros
    public Hora(int h, int m, int s) {

        if (h >= 0 && h <= 23)
            hora = h;
        else
            hora = 0;

        if (m >= 0 && m <= 59)
            min = m;
        else
            min = 0;

        if (s >= 0 && s <= 59)
            seg = s;
        else
            seg = 0;
    }

    // SETTERS
    public void setHor(int h) {

        if (h >= 0 && h <= 23) {
            hora = h;
        } else {
            throw new IllegalArgumentException("Hora inválida");
        }
    }

    public void setMin(int m) {

        if (m >= 0 && m <= 59) {
            min = m;
        } else {
            throw new IllegalArgumentException("Minuto inválido");
        }
    }

    public void setSeg(int s) {

        if (s >= 0 && s <= 59) {
            seg = s;
        } else {
            throw new IllegalArgumentException("Segundo inválido");
        }
    }

    public void setHor() {

        try {
            do {
                System.out.print("Digite a hora (0-23): ");
                hora = entrada.nextInt();

                if (hora < 0 || hora > 23) {
                    System.out.println("Hora inválida!");
                }
            } while (hora < 0 || hora > 23);
        } catch (InputMismatchException e) {
            System.out.println("Digite apenas números!");
            entrada.nextLine();
            hora = -1;
        }

    }

    public void setMin() {

        try {
            do {
                System.out.print("Digite os minutos (0-59): ");
                min = entrada.nextInt();

                if (min < 0 || min > 59) {
                    System.out.println("Minuto inválido!");
                }
            } while (min < 0 || min > 59);
        } catch (InputMismatchException e) {
            System.out.println("Digite apenas números!");
            entrada.nextLine();
            min = -1;
        }

    }

    public void setSeg() {
        try {
            do {
                System.out.print("Digite os segundos (0-59): ");
                seg = entrada.nextInt();

                if (seg < 0 || seg > 59) {
                    System.out.println("Segundo inválido!");
                }
            } while (seg < 0 || seg > 59);
        } catch (InputMismatchException e) {
            System.out.println("Digite apenas números!");
            entrada.nextLine();
            seg = -1;
        }
    }

    // GETTERS
    public int getHor() {
        return hora;
    }

    public int getMin() {
        return min;
    }

    public int getSeg() {
        return seg;
    }

    // hh:mm:ss
    public String getHora1() {

        return String.format("%02d:%02d:%02d", hora, min, seg);
    }

    // hh:mm:ss (AM/PM)
    public String getHora2() {

        String periodo = "AM";

        if (hora >= 12) {
            periodo = "PM";
        }

        if (hora == 0) {
            hora = 12;
        } else if (hora > 12) {
            hora -= 12;
        }

        return String.format("%02d:%02d:%02d (%s)", hora, min, seg, periodo);
    }

    // Total de segundos
    public int getSegundos() {

        return (hora * 3600) + (min * 60) + seg;
    }
}
