package com.fisiofino.database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

/****AQUESTA CLASSE DEFINEIX LA CONNEXIÓ I EL DATASOURCE */

public class Connexio {

    /************** S'HA D'IMPLEMENTAR TOT INCLOSES LES FUNCIONS
                  DEFINIDES A SOTA        ********************/

    // Fitxer de configuració amb les dades de connexió (src/main/resources)
    private static final String FITXER_CONFIG = "conn.properties";

    // Pool de connexions (DataSource) compartit per tota l'aplicació
    private static HikariDataSource dataSource;

    public static void iniciaConnexio () throws IOException {
       /************* HAS DE COMPLETAR EL CODI ******************/
        Properties props = new Properties();

        // Llegim el fitxer de propietats des del classpath
        try (InputStream input = Connexio.class.getClassLoader().getResourceAsStream(FITXER_CONFIG)) {
            if (input == null) {
                throw new IOException("No s'ha trobat el fitxer " + FITXER_CONFIG);
            }
            props.load(input);
        }

        // Configurem el pool amb les dades del fitxer
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(props.getProperty("DB_URL"));
        config.setUsername(props.getProperty("DB_USER"));
        config.setPassword(props.getProperty("DB_PASSWORD"));
        // 4 connexions al pool (DB_MAX_POOL), per defecte 4 si no hi és
        config.setMaximumPoolSize(Integer.parseInt(props.getProperty("DB_MAX_POOL", "4")));

        dataSource = new HikariDataSource(config);
    }

    // Retorna una connexió del pool (s'ha de tancar amb try-with-resources per retornar-la al pool)
    public static Connection getConnexio() throws SQLException {
        if (dataSource == null) {
            throw new SQLException("El pool de connexions no està inicialitzat");
        }
        return dataSource.getConnection();
    }

    public static void tancaConnexio() {
    /************* HAS DE COMPLETAR EL CODI ******************/
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }

}
