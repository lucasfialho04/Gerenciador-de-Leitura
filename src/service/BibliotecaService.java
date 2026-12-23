package service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

import model.Livro;
import model.StatusLeitura;

public class BibliotecaService {
    private List<Livro> livros = new ArrayList<>();
    private int id;

    public void adicionarLivro(Livro livro) {
        this.livros.add(livro);
        livro.setId(++id);
    }

    public List<Livro> listarLivros() {
        return new ArrayList<>(livros);
    }

    public Boolean removePorId(int id) {
        Iterator<Livro> livroIterator = livros.iterator();
        while (livroIterator.hasNext()) {
            if (livroIterator.next().getId() == id) {
                livroIterator.remove();
                return true;
            }
        }
        return false;
    }

    public Optional<Livro> buscarPorId(int id) {
        for (Livro livro : livros) {
            if (livro.getId() == id) {
                return Optional.of(livro);
            }
        }
        return Optional.empty();
    }

    public List<Livro> findByTitle(String title) {
        List<Livro> livrosEncontrados = new ArrayList<>();
        for (var livroByTitle : livros) {
            boolean livro = livroByTitle.getTitulo().toLowerCase().contains(title.trim().toLowerCase());
            if (livro) {
                livrosEncontrados.add(livroByTitle);
            }
        }
        return livrosEncontrados;
    }

    public List<Livro> findByStatus(StatusLeitura status) {
        List<Livro> livrosEncontrados = new ArrayList<>();
        for (Livro livroStatus : livros) {
            StatusLeitura statusOfLivro = livroStatus.getStatus();
            if (statusOfLivro == status) {
                livrosEncontrados.add(livroStatus);
            }
        }
        return livrosEncontrados;
    }

    public List<Livro> findByStatusLambda(Predicate<Livro> lambPredicate) {

        List<Livro> livrosEncontrados = livros.stream()
                .filter(lambPredicate)
                .toList();
        return livrosEncontrados;

    }

    public List<Livro> findByTitleLambda(String title){
        List<Livro> list = livros.stream()
            .filter((l) -> l.getTitulo().toLowerCase().contains(title.trim().toLowerCase()))
            .toList();
            return list;
    }
}
