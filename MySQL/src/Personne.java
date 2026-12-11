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

    void setNom(String nom) {this.nom = nom;}

    void setPrenom(String prenom) {this.prenom = prenom;}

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

    public void delete() throws SQLException{
        Connection c = DBConnection.getConnection();
        PreparedStatement pr = c.prepareStatement("DELETE FROM personne WHERE id = ?");
        pr.setInt(1, this.id);
        pr.executeUpdate();
        this.id = -1;
    }

    public void save() throws SQLException{
        if (this.id == -1){
            saveNew();
        } else {
            update();
        }
    }

    private void saveNew() throws SQLException{
        Connection c = DBConnection.getConnection();
        PreparedStatement pr = c.prepareStatement("INSERT INTO personne (nom, prenom) VALUES (?,?)",
                Statement.RETURN_GENERATED_KEYS);
        pr.setString(1, this.nom);
        pr.setString(2, this.prenom);
        pr.executeUpdate();
        ResultSet rs = pr.getGeneratedKeys();
        if(rs.next()){
            this.id = rs.getInt(1);
        }
    }

    private void update() throws SQLException{
        Connection c = DBConnection.getConnection();
        PreparedStatement pr = c.prepareStatement("UPDATE personne SET nom = ?, prenom = ? WHERE id = ?");
        pr.setString(1, this.nom);
        pr.setString(2, this.prenom);
        pr.setInt(3, this.id);
        pr.executeUpdate();
    }


}
