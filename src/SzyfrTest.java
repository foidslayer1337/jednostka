import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrTest {

    @Test
    void szyfrujCezaremJezeliPusteSlowo() {
        Assertions.assertEquals("",Szyfr.szyfrujCezarem("",234));
    }
    @Test
    void szyfrujCezaremJezeliKluczDodatniKrotszyOdAlfabetu() {
        Assertions.assertEquals("def",Szyfr.szyfrujCezarem("abc",3));
    }
    @Test
    void szyfrujCezaremJezeliKluczILiteryWychodzaPoAlfabet() {
        Assertions.assertEquals("abc",Szyfr.szyfrujCezarem("xyz",3));
    }
    @Test
    void szyfrujCezaremJezeliOdszyfrowanie() {
        Assertions.assertEquals("abc",Szyfr.szyfrujCezarem("def",-3));
    }
    @Test
    void szyfrujCezaremJezeliKluczWiekszyOdDlugosciAlfabetu() {
        Assertions.assertEquals("def",Szyfr.szyfrujCezarem("abc",29));
    }
    @Test
    void szyfrujCezaremJezeliSpacjaWTekscie() {
        Assertions.assertEquals("cd ef",Szyfr.szyfrujCezarem("ab cd",2));
    }
}