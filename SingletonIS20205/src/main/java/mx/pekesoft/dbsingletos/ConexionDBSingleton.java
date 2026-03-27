package mx.pekesoft.dbsingletos;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDBSingleton {
    private String url;
    private String usr;
    private String paswword;
    private String  puerto;
    private String dbName;
    private Connection miConexion;
    public static ConexionDBSingleton instance;
    private String driver;

    private ConexionDBSingleton(){
        url="jdbc:mysql://localhost:3306/";
        usr="root";
        paswword="Root.1234";
        puerto="3306";
        dbName="productos";
        driver="com.mysql.cj.jdbc.Driver";

        try {
            Class.forName(driver);
            System.out.println(url + dbName);
            miConexion = DriverManager.getConnection(url + dbName, usr, paswword);
            System.out.println("Conectado a:" + miConexion.getCatalog());

        } catch (Exception e) {
            e.printStackTrace();
            System.exit(0);
        }
    }

    public static  ConexionDBSingleton getInstance(){

        if( instance == null ) {
            System.out.println("Primera vez");
            instance = new ConexionDBSingleton();
        }
            return instance;

        //return instance == null? instance = new ConexionDBSingleton():instance;
    }

    public Connection getMiConexion() {
        return miConexion;
    }

    public void setMiConexion(Connection miConexion) {
        this.miConexion = miConexion;
    }


}
