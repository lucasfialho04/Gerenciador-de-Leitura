
import static model.StatusLeitura.LENDO;
import static model.StatusLeitura.LIDO;
import static model.StatusLeitura.QUERO_LER;

import java.util.List;
import java.util.function.Predicate;

import model.Livro;
import service.BibliotecaService;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("+ esperto que o diabo", "napoleon");
        Livro livro2 = new Livro("Dom Casmurro", "Machado de Assis");
        Livro livro3 = new Livro("Memórias Póstumas de Brás Cubas ", "Machado de Assis");
        Livro livro4 = new Livro("Dom Quixote ", "Miguel de Cervantes");

        BibliotecaService livros = new BibliotecaService();
        livro1.setStatus(LENDO);
        livro2.setStatus(QUERO_LER);
        livro3.setStatus(LIDO);
        livro4.setStatus(LIDO);

        livros.adicionarLivro(livro1);
        livros.adicionarLivro(livro2);
        livros.adicionarLivro(livro3);
        livros.adicionarLivro(livro4);

        List<Livro> listarLivros = livros.listarLivros();
        // System.out.println(listarLivros);
        // System.out.println("-------------");
        // System.out.println(livros.removePorId(2));

        List<Livro> listarLivros2 = livros.listarLivros();
        // System.out.println(listarLivros2);

      //  System.out.println(livros.findByStatusLambda((l) -> l.getStatus()==LIDO));
            System.out.println(livros.findByTitleLambda("DOM  "));
    



    }
}
