package br.com.dio.board_dio;

import br.com.dio.board_dio.persistence.migration.MigrationStrategy;

import java.nio.charset.MalformedInputException;
import java.sql.SQLException;

import static br.com.dio.board_dio.persistence.config.ConnectionConfig.getConnection;

public class Main {
    public static void main(String[] args) throws SQLException {
        try(var connection = getConnection()){
            new MigrationStrategy(connection).executeMigration();
        }
    }
}
