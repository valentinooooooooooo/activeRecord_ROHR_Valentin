import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Film {
    private String titre;
    private int id;
    private int id_real;

    public Film(String titre, Personne real){
        this.titre = titre;
        this.id = -1;
        this.id_real = real.getId();
    }

    private Film(String titre, int id, int id_real){
        this.titre = titre;
        this.id = id;
        this.id_real = id_real;
    }

    int getId(){
        return id;
    }

    String getTitre(){
        return titre;
    }

    public static Film findById(int id)throws SQLException{
        Connection c = DBConnection.getConnection();
        PreparedStatement pr = c.prepareStatement("SELECT * FROM film WHERE id = ?");
        pr.setInt(1, id);
        ResultSet rs =  pr.executeQuery();
        if(rs.next()){
            return new Film(rs.getString("titre"),rs.getInt("id"),rs.getInt("id_real"));

        }
        return null;
    }
    public Personne getRealisateur()throws SQLException{
        return Personne.findById(this.id_real);
    }
}
