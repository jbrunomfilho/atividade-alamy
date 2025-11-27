import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;

public class LeitorTabuada {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero = 0; 

        try {
            System.out.print("Digite o número da tabuada que deseja ler (Ex: 5): ");
            
            numero = scanner.nextInt(); 
            scanner.close();

            String nomeArquivo = "tabuada_" + numero + ".txt";
            File arquivo = new File(nomeArquivo);

            
            Scanner leitorArquivo = new Scanner(arquivo); 

            System.out.println("Conteúdo do arquivo " + nomeArquivo + ":");
            System.out.println("-------------------------");

            while (leitorArquivo.hasNextLine()) {
                String linha = leitorArquivo.nextLine();
                System.out.println(linha);
            }

            System.out.println("-------------------------");
            leitorArquivo.close();

        } catch (InputMismatchException e) {
            
            System.err.println("Erro na entrada: Por favor, digite um número inteiro válido.");
            if (scanner != null) {
                scanner.close();
            }

        } catch (FileNotFoundException e) {
            
            System.err.println("O arquivo não existe.");
            System.err.println("Mensagem para o usuário: O arquivo **tabuada_" + numero + ".txt** não foi encontrado. Execute o **Exercício 01** primeiro para criá-lo.");
        }
    }
}