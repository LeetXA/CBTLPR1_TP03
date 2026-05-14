import java.util.Scanner;

public class Hora {

    private int hora;
    private int min;
    private int seg;

    Scanner entrada = new Scanner(System.in);

    // Construtor vazio
    public Hora() {

    System.out.print("Digite a hora (0-23): ");
    setHor(entrada.nextInt());

    System.out.print("Digite os minutos (0-59): ");
    setMin(entrada.nextInt());

    System.out.print("Digite os segundos (0-59): ");
    setSeg(entrada.nextInt());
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

    // setHor(int h)
    public void setHor(int h) {

        while (h < 0 || h > 23) {
            System.out.print("Hora invalida. Digite novamente: ");
            h = entrada.nextInt();
        }

        hora = h;
    }

    // setMin(int m)
    public void setMin(int m) {

        while (m < 0 || m > 59) {
            System.out.print("Minuto invalido. Digite novamente: ");
            m = entrada.nextInt();
        }

        min = m;
    }

    // setSeg(int s)
    public void setSeg(int s) {

        while (s < 0 || s > 59) {
            System.out.print("Segundo invalido. Digite novamente: ");
            s = entrada.nextInt();
        }

        seg = s;
    }

    // setHor()
    public void setHor() {

        do {
            System.out.print("Digite a hora: ");
            hora = entrada.nextInt();
        } while (hora < 0 || hora > 23);
    }

    // setMin()
    public void setMin() {

        do {
            System.out.print("Digite o minuto: ");
            min = entrada.nextInt();
        } while (min < 0 || min > 59);
    }

    // setSeg()
    public void setSeg() {

        do {
            System.out.print("Digite o segundo: ");
            seg = entrada.nextInt();
        } while (seg < 0 || seg > 59);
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

        return String.format("%02d:%02d:%02d",
                hora, min, seg);
    }

    // hh:mm:ss (AM/PM)
    public String getHora2() {

        int h = hora;
        String periodo = "AM";

        if (h >= 12) {
            periodo = "PM";
        }

        if (h == 0) {
            h = 12;
        }
        else if (h > 12) {
            h -= 12;
        }

        return String.format("%02d:%02d:%02d (%s)",
                h, min, seg, periodo);
    }

    // Total de segundos
    public int getSegundos() {

        return (hora * 3600) + (min * 60) + seg;
    }
}