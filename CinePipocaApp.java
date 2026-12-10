import java.util.ArrayList;

public class CinePipocaApp {

    public static void main(String[] args) {

       
        String nome = IOP.lerString("=== CINEPIPOCA - CADASTRO ===\nDigite seu nome:");
        String email = IOP.lerString("Digite seu e-mail:");
        String senha = IOP.lerString("Crie uma senha:");

        Usuario cliente = new Usuario(nome, email, senha);
        IOP.mostrar("Bem-vindo(a), " + cliente.getNome() + "!");

        
        ArrayList<Filme> filmes = new ArrayList<Filme>();
        filmes.add(new Filme("Como Eu Era Antes de Você", "Romance/Drama", "A12", 24.00));
        filmes.add(new Filme("O Diabo Veste Prada 2", "Comédia/Drama", "A12", 24.00));
        filmes.add(new Filme("Vingadores: Ultimato", "Ação/Ficção", "A12", 24.00));

        String menuFilmes = "=== FILMES EM CARTAZ ===\n\n";
        for (int i = 0; i < filmes.size(); i++) {
            Filme f = filmes.get(i);
            menuFilmes += (i + 1) + " - " + f.getTitulo() + " (" + f.getGenero() + ")\n";
        }
        menuFilmes += "\nDigite o número do filme:";

        int escolhaFilme = IOP.lerInt(menuFilmes);
        Filme filmeSelecionado = filmes.get(escolhaFilme - 1);

        
        Pedido pedido = new Pedido("#CINE77", cliente, filmeSelecionado);

        ArrayList<String> assentosOcupados = new ArrayList<String>();
        assentosOcupados.add("C10");

        int qtd = IOP.lerInt("Quantos ingressos deseja comprar?");

        for (int i = 1; i <= qtd; i++) {
            String assento = IOP.lerString("Digite o assento " + i + " (ex: C110, B124):").toUpperCase();

            if (assentosOcupados.contains(assento)) {
                IOP.mostrar("Esse assento já está ocupado! Escolha outro.");
                i--;
            } else {
                pedido.adicionarAssento(assento);
                assentosOcupados.add(assento);
            }
        }

        String menuPagamento = "=== FORMAS DE PAGAMENTO ===\n\n"
                + "1 - Cartão de Crédito\n"
                + "2 - Cartão de Débito\n"
                + "3 - PIX\n\n"
                + "Escolha a opção:";

        int opPagamento = IOP.lerInt(menuPagamento);

        if (opPagamento == 1) {
            pedido.setFormaPagamento("Cartão de Crédito");
        } else if (opPagamento == 2) {
            pedido.setFormaPagamento("Cartão de Débito");
        } else {
            pedido.setFormaPagamento("PIX");
        }

       
        pedido.mostrarComprovante();
    }
}