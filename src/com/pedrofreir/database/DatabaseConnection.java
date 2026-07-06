package com.pedrofreir.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:usuarios.db";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL);
    }

    public static void createTables(){
        var sqlUsuarios = "CREATE TABLE IF NOT EXISTS usuarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nome TEXT NOT NULL," +
                "email TEXT NOT NULL UNIQUE," +
                "senha TEXT NOT NULL);";

        var sqlTarefas = "CREATE TABLE IF NOT EXISTS tarefas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "titulo TEXT NOT NULL," +
                "descricao TEXT NOT NULL," +
                "concluida BOOLEAN NOT NULL DEFAULT 0," +
                "idUser INTEGER NOT NULL," +
                "FOREIGN KEY (idUser) REFERENCES usuarios(id));";

        try (Connection conn = getConnection()){
            var stmt = conn.createStatement();
            stmt.execute(sqlUsuarios);
            stmt.execute(sqlTarefas);
        } catch (Exception e) {
            System.out.println("Erro ao criar tabelas: \n" + e.getMessage());
        }
    }

}
