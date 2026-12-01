import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class KalkulatorTest {

    @Test
    void testSumaJezeliLiczbyCalkowite() {
        Assertions.assertEquals(5,Kalkulator.suma(2,3));
    }
    @Test
    void testPodzielJezeliWynikCalkowity(){
        Assertions.assertEquals(2.5, Kalkulator.podziel(10,4));
    }
    //tdd
    @Test
    void testCzyPierwszaJezeliAniPierwszaAniZlozona(){
        Assertions.assertFalse(Kalkulator.czyPierwsza(1));
    }
    @Test
    void testCzyPierwszaJezeliParzystaPierwsza(){
        Assertions.assertTrue(Kalkulator.czyPierwsza(2));
    }
    @Test
    void testCzyPierwszaJezeliNieParzystaPierwsza(){
        Assertions.assertTrue(Kalkulator.czyPierwsza(17));
    }
    @Test
    void testCzyPierwszaJezeliLiczbaZlozonaParzysta(){
        Assertions.assertFalse(Kalkulator.czyPierwsza(10));
    }
    @Test
    void testCzyPierwszaJezeliLiczbaZlozonaKwadratPierwszej(){
        Assertions.assertFalse(Kalkulator.czyPierwsza(25));
    }
}