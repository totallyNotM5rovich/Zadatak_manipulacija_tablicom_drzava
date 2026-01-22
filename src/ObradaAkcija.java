import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ObradaAkcija {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static int odabirAkcije(int max) {
        boolean validnaAkcija = false;
        int akcija = 1;
        do {
            try {
                String unos = br.readLine().trim();
                akcija = Integer.parseInt(unos);
                if (akcija < 1 || akcija > max) {
                    throw new IllegalArgumentException("Neispravan unos! Odaberite jednu od ponudjenih akcija (1-4)");
                }
                validnaAkcija = true;
            } catch (NumberFormatException e) {
                System.out.println("Neispravan unos! Ocekivani unos je broj (1-4):");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Neispravan unos!");
            }
        } while (!validnaAkcija);
        return akcija;
    }

    public static void ispisDrzava(ListaDrzava lista) {
        lista.ispisDrzava();
    }

    public static void dodajDrzavu(ListaDrzava lista) {
        System.out.println("Unesite naziv drzave:");
        String naziv = unosNaziva();

        if(!lista.evidentiranaDrzava(naziv)) {
            lista.dodajDrzavu(naziv);
        } else {
            System.out.printf("U bazi je vec prisutna drzava: %s", naziv);
        }
    }

    public static void obrisiDrzavu(ListaDrzava lista) {
        lista.ispisDrzava();

        System.out.println("Odaberite drzavu koju zelite obrisati upisivanjem pridruzenog ID-a:");

        int id = odabirID(lista);

        if(id <= 3) {
            System.out.println("Nije moguce obrisati drzavu sa IDem: " + id);
        } else {
            lista.obrisiDrzavu(id, lista.dohvatiNazivDrzavePremaIDu(id));
        }
    }

    public static void azurirajDrzavu(ListaDrzava lista) {
        lista.ispisDrzava();

        System.out.println("Odaberite drzavu koju zelite preimenovati upisivanjem pridruzenog ID-a:");

        int id = odabirID(lista);

        if(id <= 3) {
            System.out.println("Nije moguce preimenovati drzavu sa ID-em: " + id);
            return;
        }

        System.out.println("Unesite novi naziv drzave:");

        String naziv = unosNaziva();

        lista.azurirajDrzavu(id, naziv, lista.dohvatiNazivDrzavePremaIDu(id));
    }

    private static int odabirID(ListaDrzava lista) {
        boolean validan = false;
        int ID = -1;
        do {
            try {
                String unos = br.readLine().trim();
                ID = Integer.parseInt(unos);
                if(!lista.validanID(ID)) {
                    throw new IllegalArgumentException("Neispravan unos! Odaberite drzavu upisivanjem pridruzenog ID-a:");
                }
                validan = true;
            } catch (NumberFormatException e) {
                System.out.println("Neispravan unos! Ocekivani unos je broj (vrijednost ID-a):");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Neispravan unos!");
            }
        } while (!validan);
        return ID;
    }

    private static String unosNaziva() {
        String naziv = null;
        boolean validanUnos = false;
        do {
            try {
                String unos = br.readLine().trim();
                if (unos.isEmpty()) {
                    //String
                    throw new Exception("Neispravan unos! Naziv drzave je obavezan podatak:");
                }
                if (!unos.matches("^[A-ZĆČĐŠŽa-zćčđšž\\s\\-]{2,}")) {
                    throw new Exception("Neispravan unos! Unesite ispravan naziv drzave: ");
                }
                naziv = unos;
                validanUnos = true;
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } while (!validanUnos);
        return naziv;
    }

}
