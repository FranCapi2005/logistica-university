package com.logistica.backend.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * Utilidad para crear y proveer {@link EntityManager} a partir de la unidad
 * de persistencia {@code logisticaPU}. Las credenciales JDBC se leen de
 * {@code database.properties} y se sobrescriben sobre persistence.xml.
 */
public final class JpaUtil {

    private static final String PERSISTENCE_UNIT_NAME = "logisticaPU";
    private static final String DATABASE_PROPERTIES = "database.properties";

    private static EntityManagerFactory emf;
    private static Properties dbProps;

    private JpaUtil() {
        // utilidad estática, no instanciable
    }

    /**
     * Carga las propiedades de conexión desde database.properties (classpath).
     */
    private static Properties cargarDatabaseProperties() {
        if (dbProps != null) {
            return dbProps;
        }
        Properties props = new Properties();
        try (InputStream is = JpaUtil.class.getClassLoader()
                .getResourceAsStream(DATABASE_PROPERTIES)) {
            if (is == null) {
                throw new IllegalStateException(
                        "No se encontró " + DATABASE_PROPERTIES + " en el classpath");
            }
            props.load(is);
        } catch (IOException e) {
            throw new IllegalStateException("Error cargando " + DATABASE_PROPERTIES, e);
        }
        dbProps = props;
        return dbProps;
    }

    /**
     * Construye (una sola vez) el {@link EntityManagerFactory} fusionando las
     * propiedades de persistence.xml con las de database.properties. Las
     * de este archivo tienen prioridad para las claves JDBC.
     */
    public static synchronized EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            Properties jdbc = cargarDatabaseProperties();
            Properties overrides = new Properties();
            overrides.put("javax.persistence.jdbc.driver", jdbc.getProperty("db.driver"));
            overrides.put("javax.persistence.jdbc.url", jdbc.getProperty("db.url"));
            overrides.put("javax.persistence.jdbc.user", jdbc.getProperty("db.username"));
            overrides.put("javax.persistence.jdbc.password", jdbc.getProperty("db.password"));
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME, overrides);
        }
        return emf;
    }

    /**
     * Devuelve un {@link EntityManager} nuevo.
     */
    public static EntityManager getEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }

    /**
     * Cierra el {@link EntityManagerFactory} y libera recursos.
     */
    public static void cerrar() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
        emf = null;
        dbProps = null;
    }
}
