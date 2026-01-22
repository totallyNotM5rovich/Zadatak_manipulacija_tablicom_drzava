public class Drzava {
    private int id;
    private String naziv;

    public Drzava(int id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }

    public int getId() {
        return id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void ispisDrzave() {
        System.out.printf("ID: %d, Drzava: %s\r\n", id, naziv);
    }
}
