import java.util.Random;
import java.util.Scanner;

public class Adivinha {
    public static void main(String[] args) {
        System.out.println("Iniciando jogo de adivinhação");
        boolean acertou = false;
        int aleatorioNumber = new Random().nextInt(100);
        while (! acertou){
            Scanner leitura = new Scanner(System.in);
            System.out.println("Tente adivinhar o numero: ");
            int numeroDigitado = leitura.nextInt();
            if (numeroDigitado == aleatorioNumber){
                acertou = true;
                break;
            } else {
                boolean numeroMaior = aleatorioNumber > numeroDigitado;
                if (numeroMaior){
                    System.out.println("O numero que vc esta tentando acertar é maior que o digitado");
                } else {
                    System.out.println("O numero que vc esta tentando acertar é menor que o digitado");
                }
            }

        }
        System.out.println("Parabens vc acertou");

    }
}
