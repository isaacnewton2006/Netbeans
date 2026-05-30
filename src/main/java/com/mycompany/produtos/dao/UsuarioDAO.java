package com.mycompany.produtos.dao;

import com.mycompany.produtos.model.Usuario;

public class UsuarioDAO {
  
    public boolean autenticar(String login, String senha) {
      
        return "admin".equals(login) && "1234".equals(senha);
    }
}
