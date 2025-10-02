package br.com.fiap.model.dao;

import br.com.fiap.model.Usuario;
import java.sql.*;

public class UsuarioDAO {
    public Usuario autenticar(String email, String senha) throws Exception {
        String sql = "SELECT ID, NOME, EMAIL, SENHA, TIPO FROM SD_USUARIO WHERE EMAIL=? AND SENHA=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, senha); // acadêmico; produção: hash de senha
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                            rs.getLong("ID"),
                            rs.getString("NOME"),
                            rs.getString("EMAIL"),
                            rs.getString("SENHA"),
                            rs.getString("TIPO")
                    );
                }
                return null;
            }
        }
    }
}
