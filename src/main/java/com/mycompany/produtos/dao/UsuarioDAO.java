package com.mycompany.produtos.dao;

import com.mycompany.produtos.model.Usuario;

public class UsuarioDAO {
    // Método para validar se o login e senha batem com o "banco"
    public boolean autenticar(String login, String senha) {
        // Usuário mockado (padrão) para testes
        return "admin".equals(login) && "1234".equals(senha);
    }
}