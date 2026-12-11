import java.sql.*;
import java.util.ArrayList;

public class Personne {
    private int id;
    private String nom;
    private String prenom;


    int getId(){
        return id;
    }

    String getNom(){
        return nom;
    }

    String getPrenom(){
        return prenom;
    }

    public Personne(String n, String p) {
        this.nom = n;
        this.prenom = p;
        this.id = -1;
    }


    public static ArrayList<Personne> findAll() throws SQLException {
        ArrayList<Personne> lp = new ArrayList<Personne>();
        Connection c = DBConnection.getConnection();
        PreparedStatement pr = c.prepareStatement("SELECT * FROM personne");
        ResultSet rs = pr.executeQuery();
        while(rs.next()){
            Personne p = new Personne(rs.getString("nom"), rs.getString("prenom"));
            p.id = rs.getInt("id");
            lp.add(p);
        }
        return lp;

    }


    public static Personne findById(int id) throws SQLException {
        Connection connect = DBConnection.getConnection();
        PreparedStatement pr = connect.prepareStatement("SELECT * FROM personne WHERE id = ?");
        pr.setInt(1, id);
        ResultSet rs = pr.executeQuery();
        if (rs.next()) {
            Personne p = new Personne(rs.getString("nom"), rs.getString("prenom"));
            p.id = rs.getInt("id");
            return p;
        }
        return null;
    }

    public static ArrayList<Personne> findByName(String nom) throws SQLException {
        Connection connect = DBConnection.getConnection();
        ArrayList<Personne> lp = new ArrayList<Personne>();
        PreparedStatement pr = connect.prepareStatement("SELECT * FROM personne WHERE nom = ?");
        pr.setString(1, nom);
        ResultSet rs = pr.executeQuery();
        while (rs.next()) {
            Personne p = new Personne(rs.getString("nom"), rs.getString("prenom"));
            p.id = rs.getInt("id");
            lp.add(p);
        }
        return lp;
    }


    public static void createTable() throws SQLException{
        Connection c = DBConnection.getConnection();
        String sql  = "CREATE TABLE personne (" + "id INT NOT NULL AUTO_INCREMENT," +
                "nom VARCHAR(40) NOT NULL," + "prenom VARCHAR(40) NOT NULL," +
                "PRIMARY KEY (id))";
        Statement s = c.createStatement();
        s.executeUpdate(sql);
    }

    public static void deleteTable() throws SQLException{
        Connection c = DBConnection.getConnection();
        Statement s = c.createStatement();
        s.executeUpdate("DROP TABLE IF EXISTS personne");
    }
}
