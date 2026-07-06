package com.pedrofreir.services;

import com.pedrofreir.database.DatabaseConnection;
import com.pedrofreir.models.User;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    public List<User> listarUsuarios(){
        List<User> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try(Connection conn = DatabaseConnection.getConnection()){
            var stmt = conn.createStatement();
            var result = stmt.executeQuery(sql);

            while (result.next()){
                int id = result.getInt("id");
                String nome = result.getString("nome");
                String email = result.getString("email");
                String senha = result.getString("senha");

                User user = new User(id, nome, email, senha);
                usuarios.add(user);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar os usuários " + e.getMessage());
        }

        return usuarios;
    }

    public void criarUsuarios(String nome, String email, String senha){
        String sqlCriarUser = "INSERT INTO usuarios (nome, email, senha) VALUES (?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection()) {
            var pstmt = conn.prepareStatement(sqlCriarUser);

            pstmt.setString(1,nome);
            pstmt.setString(2, email);
            pstmt.setString(3, senha);
            pstmt.executeUpdate();
            System.out.println("Usuário criado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar usuário " + e.getMessage());
        }
    }

    public User obterUsuario(int id){
        String sqlObterUser = "SELECT * FROM usuarios WHERE id = ?";

        try(Connection conn = DatabaseConnection.getConnection()){
            var pstmt = conn.prepareStatement(sqlObterUser);
            pstmt.setInt(1, id);
            var result = pstmt.executeQuery();

            if (result.next()){
                int userId = result.getInt("id");
                String nome = result.getString("nome");
                String email = result.getString("email");
                String senha = result.getString("senha");

                return new User(userId, nome, email, senha);
            }
        } catch (SQLException e) {
            System.out.println("Usuário não encontrado! " + e.getMessage());
        }
        return null;
    }

    public void deletarUsuario(int id){
        String sqlDelUser = "DELETE FROM usuarios WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection()){
            var pstmt = conn.prepareStatement(sqlDelUser);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Usuário deletado com sucesso!");
        } catch (Exception e) {
            System.out.println("Usuário não encontrado! " + e.getMessage());
        }
    }

    public void atualizarUsuario(int id, String nome, String email){
        String sqlUpdateUser = "UPDATE usuarios SET nome = ?, email = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection()){
            var pstmt = conn.prepareStatement(sqlUpdateUser);

            pstmt.setString(1, nome);
            pstmt.setString(2, email);
            pstmt.setInt(3, id);
            pstmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Usuário não encontrado! " +e.getMessage());
        }
        System.out.println("Usuário atualizado com sucesso!");
    }
}
