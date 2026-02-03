package co.cultivate.Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConfig {
    // create singleton object
    private static Connection conn;

    // invoke sgton obj
    public static Connection getInstance() {
        return conn;
    }

    // initialized singleton
    public static void init() {
        if (conn == null){


            try {
                //
                Class.forName("org.postgresql.Driver");


                String url = "jdbc:postgresql://localhost:5432/postgres";
                String user = "postgres";
                String password = "qwer";
                conn = DriverManager.getConnection(url, user, password);



            }catch (ClassNotFoundException e){
                System.out.println("Class not found " + e.getMessage());

            }catch (SQLException e){
                System.out.println("SQL error: " + e.getMessage());
            }
        }else {
            System.out.println(" Connection already initialized");
        }
    }


}
