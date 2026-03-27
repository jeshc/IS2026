package mx.pekesoft.persistencia;

import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDatabase {
    private String url;
    private String usr;
    private String paswword;
    private String  puerto;
    private String dbName;
    private Connection miConexion; // JDBC
    private String driver;

    public ConexionDatabase() {
        url="jdbc:mysql://localhost:3306/";
        usr="root";
        paswword="Root.1234";
        puerto="3306";
        dbName="mysql";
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


    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUsr() {
        return usr;
    }

    public void setUsr(String usr) {
        this.usr = usr;
    }

    public String getPaswword() {
        return paswword;
    }

    public void setPaswword(String paswword) {
        this.paswword = paswword;
    }

    public String getPuerto() {
        return puerto;
    }

    public void setPuerto(String puerto) {
        this.puerto = puerto;
    }

    public String getDbName() {
        return dbName;
    }

    public void setDbName(String dbName) {
        this.dbName = dbName;
    }

    public Connection getMiConexion() {
        return miConexion;
    }

    public void setMiConexion(Connection miConexion) {
        this.miConexion = miConexion;
    }

    @Override
    public String toString() {
        return "ConexionDatabase{" +
                "url='" + url + '\'' +
                ", usr='" + usr + '\'' +
                ", paswword='" + paswword + '\'' +
                ", puerto='" + puerto + '\'' +
                ", dbName='" + dbName + '\'' +
                ", miConexion=" + miConexion +
                '}';
    }
}
