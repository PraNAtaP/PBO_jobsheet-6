package Inheritance;

public class Main {
    public static void main(String[] args) {
        Dosen dosen1 = new Dosen("34329837", "Yansy Ayuningtyas", 3000000, "1989432439", 30);
        Dosen dosen2 = new Dosen("12938943", "Pranata Putrandana", 50000000, "1293810932", 25);

        System.out.println(dosen1.getAllInfo());
        System.out.println(dosen2.getAllInfo());
    }
}