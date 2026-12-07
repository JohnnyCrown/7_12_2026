public class OsnoveJave {
    public static void main(String[] args) {
        // cijeli
        byte a = 55;
        int b = 454;
        long c = 123321L;

        // decimalni
        float d = 3.14f;
        double e = 14.3;

        // znakovi
        char f = 'f';
        char g = '\u058d';

        // bool
        boolean h = true;
        boolean i = false;

        System.out.println(g);

        int baze = 5;
        int algoritmi = 4;
        int praktikum = 3;
        int osnove = 3;

        // int prosjek = (baze + algoritmi + praktikum + osnove) / 4; rezultat: 3
        // double prosjek = (baze + algoritmi + praktikum + osnove) / 4; // rezultat: 3.0
        double prosjek = (double)(baze + algoritmi + praktikum + osnove) / 4; // rezultat: 3.75

        System.out.println("Prosjek: " + prosjek);

        System.out.println("Broj PI: " + Math.PI);
        System.out.println("Kvadriranje brojem 2: " + Math.pow(baze, 2));
        System.out.println("Kvadriranje brojem 5: " + Math.pow(baze, 5));
        System.out.println("Korijen određenog broja: " + Math.sqrt(b));

        double decimalniBroj = 8.17;
        double negativniBroj = -9.14;
        double zaokruzenaVrijednost = Math.round(decimalniBroj);

        System.out.println("Zaokružena vrijednost: " + zaokruzenaVrijednost);
        System.out.println("Absoulutna vrijednost: " + Math.abs(negativniBroj));
    }
}
