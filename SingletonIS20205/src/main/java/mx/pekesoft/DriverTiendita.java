package mx.pekesoft;

import mx.pekesoft.dbsingletos.ConexionDBSingleton;

import java.sql.SQLException;
import java.sql.Statement;

public class DriverTiendita {
    public static void main(String[] args) {
        //ConexionDBSingleton db1 = ConexionDBSingleton.getInstance();
        System.out.println("usuario 1");
        String sql = "insert into productos VALUES('Guama',45.0);";
        try {
            //Statement stm = db1.getMiConexion().createStatement();
            Statement stm = ConexionDBSingleton.getInstance().getMiConexion().createStatement();
            stm.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }



        System.out.println("usuario 2");
        String sql2 = "insert into productos VALUES('Paquetaxo',30.0);";
        try {
            Statement stm = ConexionDBSingleton.getInstance().getMiConexion().createStatement();
            stm.execute(sql2);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        System.out.println("usuario 3");
        String sql3 = "insert into productos VALUES('Chrrumais',25.0);";
        try {
            Statement stm = ConexionDBSingleton.getInstance().getMiConexion().createStatement();
            stm.execute(sql3);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        System.out.println("usuario 4");
        String sql4 = "insert into productos VALUES('Taquis flaming hot ',15.0);";
        try {
            Statement stm = ConexionDBSingleton.getInstance().getMiConexion().createStatement();
            stm.execute(sql4);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        System.out.println("Find");
    }
}
