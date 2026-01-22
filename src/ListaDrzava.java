import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class ListaDrzava {
    private final ArrayList<Drzava> drzave;

    public ListaDrzava() {
        this.drzave = new ArrayList<>();

        ucitajDrzave();
    }

    private void ucitajDrzave() {
        DataSource source = DBconnect.createDataSource();
        try(Connection connection = source.getConnection()) {
            Statement statement = connection.createStatement();

            ResultSet rs = statement.executeQuery("SELECT * FROM Drzava ORDER BY Naziv");
            while(rs.next()) {
                drzave.add(new Drzava(rs.getInt("IDDrzava"), rs.getString("Naziv")));
            }

            rs.close();
            statement.close();

        } catch (SQLException e) {
            System.out.println("Greska prilikom spajanja!");
            e.printStackTrace();
        }
    }

    public void dodajDrzavu(String naziv) {
        DataSource source = DBconnect.createDataSource();
        try(Connection connection = source.getConnection()) {
            Statement statement = connection.createStatement();

            String sqlUpit = String.format("INSERT INTO Drzava VALUES ('%s')", naziv);

            int red = statement.executeUpdate(sqlUpit);

            if(red > 0) {
                System.out.printf("Uspjesno dodana drzava: %s\r\n", naziv);
            } else {
                System.out.println("Greska prilikom dodavanja!");
            }

            statement.close();
        } catch (SQLException e) {
            System.out.println("Greska prilikom spajanja!");
            e.printStackTrace();
        }

        drzave.clear();
        ucitajDrzave();
    }

    public void obrisiDrzavu(int id, String naziv) {
        DataSource source = DBconnect.createDataSource();
        try(Connection connection = source.getConnection()) {
            Statement statement = connection.createStatement();

            int red = statement.executeUpdate("DELETE FROM Drzava WHERE IDDrzava=" + id);

            if(red > 0) {
                System.out.printf("Uspjesno obrisana drzava: %s\r\n", naziv);
            } else {
                System.out.println("Greska prilikom brisanja!");
            }

            statement.close();
        } catch (SQLException e) {
            System.out.println("Greska prilikom spajanja!");
            e.printStackTrace();
        }

        drzave.clear();
        ucitajDrzave();
    }

    public void azurirajDrzavu(int id, String naziv, String stariNaziv) {
        DataSource source = DBconnect.createDataSource();
        try(Connection connection = source.getConnection()) {
            Statement statement = connection.createStatement();

            String sqlUpit = String.format("UPDATE Drzava SET Naziv='%s' WHERE IDDrzava=%d", naziv, id);

            int red = statement.executeUpdate(sqlUpit);

            if(red > 0) {
                System.out.println("Uspjesno preimenovana drzava!");
                System.out.printf("Promjenjen naziv iz %s u %s.", stariNaziv, naziv);
            } else {
                System.out.println("Greska prilikom promjene naziva drzave!");
            }

            statement.close();
        } catch (SQLException e) {
            System.out.println("Greska prilikom spajanja!");
            e.printStackTrace();
        }

        drzave.clear();
        ucitajDrzave();
    }

    public void ispisDrzava() {
        for (Drzava drzava : drzave) {
            drzava.ispisDrzave();
        }
    }

    public boolean evidentiranaDrzava(String naziv) {
        for (Drzava drzava : drzave) {
            if (naziv.equals(drzava.getNaziv())) { return true; }
        }
        return false;
    }

    public boolean validanID(int id) {
        for (Drzava drzava : drzave) {
            if (drzava.getId() == id) { return true;}
        }
        return false;
    }

    public String dohvatiNazivDrzavePremaIDu(int id) {
        for (Drzava drzava : drzave) {
            if (drzava.getId() == id) {
                return drzava.getNaziv();
            }
        }
        return "";
    }
}
