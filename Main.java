public class Main {
    public static void main(String[] args) {

        Agenda agenda = new Agenda();

        // Testa Exercício 03 (salvar contatinhos)
        agenda.addContatinho(new Contatinho("Nick Ferreira", "nick@gmail.com", "839888888", "Professor"));
        agenda.addContatinho(new Contatinho("Ana Souza", "ana@gmail.com", "119999999", "Amiga"));
        agenda.addContatinho(new Contatinho("Carlos Lima", "carlos@gmail.com", "329111111", "Trabalho"));
        agenda.salvarLista("contatinhos.txt");

        // Testa Exercício 04 (buscar contatinho)
        Contatinho c = agenda.buscarContatinho("Ana Souza", "contatinhos.txt");

        if (c != null) {
            System.out.println("Contatinho encontrado:");
            System.out.println(c);
        } else {
            System.out.println("Contatinho não encontrado.");
        }
    }
}
