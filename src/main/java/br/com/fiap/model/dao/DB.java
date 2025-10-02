package br.com.fiap.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.InputStream;

public class DB {
    private static final String DEFAULT_URL  = "jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL";

    private static Properties loadProps() {
        Properties p = new Properties();
        try (InputStream in = DB.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) p.load(in);
        } catch (Exception ignored) {}
        return p;
    }

    public static Connection getConnection() throws Exception {
        Properties p = loadProps();
        String url  = p.getProperty("db.url", System.getenv("DB_URL"));
        if (url == null || url.isBlank()) url = DEFAULT_URL;

        String user = p.getProperty("db.user", System.getenv("DB_USER"));
        String pass = p.getProperty("db.pass", System.getenv("DB_PASS"));

        if (user == null || pass == null) {
            throw new RuntimeException("Configure db.properties (db.user/db.pass) em src/main/resources "
                    + "ou defina as variáveis de ambiente DB_USER/DB_PASS.");
        }
        return DriverManager.getConnection(url, user, pass);
    }
}

