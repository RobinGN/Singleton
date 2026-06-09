package main;

import conexion.ArchivoConexion;
import conexion.MySQLConexion;
import dao.LogDAO;
import factory.LogDAOFactory;
import logger.Logger;

public class Main {
    private static void separador(String titulo) {
        System.out.println("\n========== " + titulo + " ==========");
    }

    public static void main(String[] args) {
        //Logger configurado con MySQLLogDAO via Factory.
        separador("1. Logger con MySQLLogDAO (via Factory)");
        LogDAO mysqlDAO = LogDAOFactory.crear("mysql");
        Logger logger = Logger.getInstance(mysqlDAO);

        //Registrar 3 eventos de distintos niveles.
        separador("2. Registro de eventos");
        logger.info("Servidor iniciado", "ServidorWeb");
        logger.error("Fallo en el cobro", "ServicioPagos");
        logger.advertencia("Memoria al 85%", "MonitorSistema");

        //Segunda referencia al Logger: misma instancia.
        separador("3. Verificacion Singleton del Logger");
        Logger logger2 = Logger.getInstance(mysqlDAO);
        System.out.println("logger == logger2 : " + (logger == logger2));
        System.out.println("hashCode logger   : " + logger.hashCode());
        System.out.println("hashCode logger2  : " + logger2.hashCode());

        // Dos referencias a MySQLConexion: mismo objeto.
        separador("4. Verificacion Singleton de MySQLConexion");
        MySQLConexion c1 = MySQLConexion.getInstance();
        MySQLConexion c2 = MySQLConexion.getInstance();
        System.out.println("c1 == c2 : " + (c1 == c2));
        System.out.println("hashCode c1 : " + c1.hashCode());
        System.out.println("hashCode c2 : " + c2.hashCode());

        //Listar todos los eventos guardados.
        separador("5. Listado de eventos en MySQL");
        for (String evento : mysqlDAO.listar()) {
            System.out.println(" - " + evento);
        }

        //ArchivoLogDAO via Factory: texto plano, sin SQL.
        separador("6. Registro en Archivo (texto plano, sin SQL)");
        LogDAO archivoDAO = LogDAOFactory.crear("archivo");
        archivoDAO.guardar(new dto.LogEventoDTO(
                "Usuario desconectado", "INFO", "2024-10-15 14:32:02", "Sesion"));

        //Comparar MySQLConexion vs ArchivoConexion: Singletons independientes.
        separador("7. Singletons independientes entre destinos");
        conexion.Conexion mysqlCon = MySQLConexion.getInstance();
        conexion.Conexion archivoCon = ArchivoConexion.getInstance();
        System.out.println("mysqlCon == archivoCon : " + (mysqlCon == archivoCon));
        System.out.println("hashCode MySQLConexion   : " + mysqlCon.hashCode());
        System.out.println("hashCode ArchivoConexion : " + archivoCon.hashCode());
    }
}
