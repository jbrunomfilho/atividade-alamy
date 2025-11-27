import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class GeradorTabuada {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número inteiro para gerar a tabuada: ");
        int numero = scanner.nextInt();
        scanner.close(); 
        
        String nomeArquivo = "tabuada_" + numero + ".txt";

        try {
            FileWriter escritor = new FileWriter(nomeArquivo);

            escritor.write("--- Tabuada do " + numero + " ---\n");

            for (int i = 1; i <= 10; i++) {
                int resultado = numero * i;
                String linha = numero + " x " + i + " = " + resultado + "\n";
                escritor.write(linha);
            }

            escritor.close();
            
            System.out.println("A tabuada do " + numero + " foi salva no arquivo: " + nomeArquivo);

        } catch (IOException e) {
            System.err.println(" erro ao escrever no arquivo: " + e.getMessage());
        }
    }
}