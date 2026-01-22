//Napiši Java konzolnu aplikaciju sa sljedećim funkcionalnostima:
//Korisniku se prikazuje izbornik sa sljedećim opcijama:
//        1 – nova država
//2 - izmjena postojeće države
//3 - brisanje postojeće države
//4 – prikaz svih država sortiranih po nazivu
//5 – kraj
//
//Opcije 1 do 4 odnose se na CRUD operacije and tablicom Drzava u bazi AdventureWorks
//Odabirom opcije 2 i 3, od korisnika je potrebno tražiti ID države koje želite izmijeniti ili pobrisati
//Napomena: brišite i mijenjajte samo one države koje ste Vi ubacili (one za koje je IdDrzava veći od 3)

public class Main {
    public static void main(String[] args) {
        ListaDrzava lista = new ListaDrzava();

        String[] akcije = {" 1. Dodaj drzavu", " 2. Promjeni naziv drzave", " 3. Obrisi drzavu", " 4. Ispis liste drzava", " 5. Izlaz"};

        beskonacnaPetlja:
        while (true) {

            System.out.println("\r\nManipulacija [AdventureWorksOBP].[dbo].[Drzava]");
            for (String akcija : akcije) {
                System.out.println(akcija);
            }
            System.out.println("Odaberite jednu od ponudjenih akcija (1-5):");
            int akcija = ObradaAkcija.odabirAkcije(5);

            switch (akcija) {
                case 1:
                    ObradaAkcija.dodajDrzavu(lista);
                    break;
                case 2:
                    ObradaAkcija.azurirajDrzavu(lista);
                    break;
                case 3:
                    ObradaAkcija.obrisiDrzavu(lista);
                    break;
                case 4:
                    ObradaAkcija.ispisDrzava(lista);
                    break;
                case 5:
                    break beskonacnaPetlja;
                default:
            }
        }
    }
}
