package com.mycompany.produtos.dao;

import com.mycompany.produtos.model.Produto;
import java.util.ArrayList;

public class ProdutoDAO {
    // O ArrayList estático garante que os dados não sumam ao trocar de tela
    private static ArrayList<Produto> listaProdutos = new ArrayList<>();

    public void salvar(Produto p) {
        listaProdutos.add(p);
    }

    public ArrayList<Produto> listarTodos() {
        return listaProdutos;
    }

    public boolean alterar(Produto produtoAlterado) {
        for (int i = 0; i < listaProdutos.size(); i++) {
            if (listaProdutos.get(i).getId() == produtoAlterado.getId()) {
                listaProdutos.set(i, produtoAlterado);
                return true;
            }
        }
        return false;
    }

    public boolean remover(int id) {
        return listaProdutos.removeIf(p -> p.getId() == id);
    }

    public Produto pesquisarPorId(int id) {
        for (Produto p : listaProdutos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}