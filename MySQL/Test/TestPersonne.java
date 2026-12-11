import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.sql.SQLException;

public class TestPersonne {
    private Personne p1;
    private Personne p2;
    private Personne p3;
    private Personne p4;

    @BeforeEach
    public void setUp()throws SQLException{
        DBConnection.getConnection("testpersonne2");
        Personne.createTable();;
        Personne.deleteTable();

        p1 = new Personne("Spielberg", "Steven");
        p2 = new Personne("Scott", "Ridley");
        p3 = new Personne("Kubrick", "Stanley");
        p4 = new Personne("Fincher", "David");
    }

    @AfterEach
    public void supp ()throws SQLException {
        Personne.deleteTable();
    }
}
