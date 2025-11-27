import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Agenda {

    private List<Contatinho> lista;

    public Agenda() {
        this.lista = new ArrayList<>();
    }

    public void addContatinho(Contatinho c) {
        lista.add(c);
    }

    public void ordenarLista() {
        Collections.sort(lista);
    }

    public void salvarLista(String nomeArquivo) {
        ordenarLista();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {

            for (Contatinho c : lista) {
                writer.write(c.toString());
                writer.newLine();
            }

            System.out.println("Arquivo salvo com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }

    // EXERCÍCIO 04
    public Contatinho buscarContatinho(String nomeProcurado, String nomeArquivo) {

        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {

            String linha;

            while ((linha = reader.readLine()) != null) {

                String[] partes = linha.split("#");

                String nome = partes[0];
                String email = partes[1];
                String telefone = partes[2];
                String categoria = partes[3];

                if (nome.equalsIgnoreCase(nomeProcurado)) {
                    return new Contatinho(nome, email, telefone, categoria);
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }

        return null;
    }
}
