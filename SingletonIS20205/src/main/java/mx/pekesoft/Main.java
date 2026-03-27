package mx.pekesoft;

import mx.pekesoft.persistencia.ConexionDatabase;

import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        System.out.println("Usuario 1, insertando unas coca cola light");
        ConexionDatabase con1 = new ConexionDatabase();
        String sql = "insert into productos VALUES('Cocacola ligth',21.0);";
        try {
            Statement stm = con1.getMiConexion().createStatement();
            stm.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Usuario 2, insertando paleta");
        ConexionDatabase con2 = new ConexionDatabase();
        String sql2 = "insert into productos VALUES('paleta',3.0);";
        try {
            Statement stm = con1.getMiConexion().createStatement();
            stm.execute(sql2);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Fin del programa");
    }
}