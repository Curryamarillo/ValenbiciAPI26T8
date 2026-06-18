package es.gva.edu.iesjuandegaray.bicis;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConexionBDD {



    public static void main(String[] args) {
        System.out.println("Conectando a RDS...");

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://databasedmp.ceisyegp1hn4.us-east-1.rds.amazonaws.com:3306/starwars",
                "admin",
                "123456789")) {

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM maestrojedi");

            while (rs.next()) {
                System.out.println(
                    rs.getString("idmaestro") + " | " +
                    rs.getString("nombre")    + " | " +
                    rs.getString("alias")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
