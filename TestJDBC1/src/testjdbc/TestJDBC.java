package testjdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class TestJDBC {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/isimm_lab2";
        String user = "root";
        String password = "root";

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Établir la connexion
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Connexion réussie !");

            // Créer un Statement
            Statement st = con.createStatement();

            // Exécuter la requête SQL
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            // Parcourir et afficher les étudiants
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("section") + " | " +
                    rs.getDouble("grade")
                );
            }
            System.out.println("\nEtudiants de la section GL :");

         // Préparer la requête SQL
         String sql = "SELECT * FROM students WHERE section = ?";

         PreparedStatement ps = con.prepareStatement(sql);

         // Remplacer le paramètre ? par GL
         ps.setString(1, "GL");

         // Exécuter la requête
         ResultSet rs2 = ps.executeQuery();
         

         // Afficher les étudiants de la section GL
         while (rs2.next()) {
             System.out.println(
                 rs2.getInt("id") + " | " +
                 rs2.getString("name") + " | " +
                 rs2.getString("section") + " | " +
                 rs2.getDouble("grade")
             );
         }

         // Fermer les ressources
         rs2.close();
         ps.close();
      // INSERT: Add a new student
         String insertSQL = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";

         PreparedStatement psInsert = con.prepareStatement(insertSQL);

         psInsert.setString(1, "Nour");
         psInsert.setString(2, "GL");
         psInsert.setDouble(3, 16.0);

         int rowsInserted = psInsert.executeUpdate();

         System.out.println("Nombre de lignes insérées : " + rowsInserted);

         psInsert.close();
      // UPDATE: Modify a student's grade
         String updateSQL = "UPDATE students SET grade = ? WHERE name = ?";

         PreparedStatement psUpdate = con.prepareStatement(updateSQL);

         psUpdate.setDouble(1, 18.0);
         psUpdate.setString(2, "Nour");

         int rowsUpdated = psUpdate.executeUpdate();

         System.out.println("Nombre de lignes modifiées : " + rowsUpdated);

         psUpdate.close();
      // DELETE: Remove a student
         String deleteSQL = "DELETE FROM students WHERE id = ?";

         PreparedStatement psDelete = con.prepareStatement(deleteSQL);

         psDelete.setInt(1, 7);

         int rowsDeleted = psDelete.executeUpdate();

         System.out.println("Nombre de lignes supprimées : " + rowsDeleted);

         psDelete.close();
         
            

            // Fermer les ressources
            rs.close();
            st.close();
            con.close();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}
