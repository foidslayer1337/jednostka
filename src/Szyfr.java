public class Szyfr {
    public static String szyfrujCezarem(String slowoDoSzyfrowania, int klucz){
        String zaszyfrowane = "";
        String alfabet = "abcdefghijklmnopqrstuvwxyz";
        if (klucz>26){
            klucz= klucz%26;
        }
        else if (klucz < 0){
            klucz = (klucz % 26) + 26;
        }
        String alfabetPrzesuniety = alfabet.substring(klucz) + alfabet.substring(0, klucz);
        for (int i = 0; i < slowoDoSzyfrowania.length(); i++) {
            char litera = slowoDoSzyfrowania.charAt(i);
            if (litera == ' '){
                zaszyfrowane = zaszyfrowane + ' ';
            }
            else {
                int indeks = alfabet.indexOf(litera);
                zaszyfrowane = zaszyfrowane + alfabetPrzesuniety.charAt(indeks);
            }
        }
        return zaszyfrowane;
    }

}
