import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MagatzemTest {

    @Test
    public void testArticleNormalAbansDeVencer() {
        Article[] articles = { new Article("Normal", 10, 20) };
        Magatzem magatzem = new Magatzem(articles);
        magatzem.actualitzarEstat();
        assertEquals(9, articles[0].diesPerVendre);
        assertEquals(19, articles[0].qualitat);
    }

    @Test
    public void testArticleNormalVencut() {
        Article[] articles = { new Article("Normal", 0, 20) };
        Magatzem magatzem = new Magatzem(articles);
        magatzem.actualitzarEstat();
        assertEquals(-1, articles[0].diesPerVendre);
        assertEquals(18, articles[0].qualitat); 
    }

    @Test
    public void testFormatgeGidurat() {
        Article[] articles = { new Article("Formatge Gidurat", 10, 20) };
        Magatzem magatzem = new Magatzem(articles);
        magatzem.actualitzarEstat();
        assertEquals(21, articles[0].qualitat); 
    }

    @Test
    public void testMartellDeThor() {
        Article[] articles = { new Article("Martell de Thor (Llegendari)", 10, 80) };
        Magatzem magatzem = new Magatzem(articles);
        magatzem.actualitzarEstat();
        assertEquals(10, articles[0].diesPerVendre); 
        assertEquals(80, articles[0].qualitat);      
    }

    @Test
    public void testEntradesConcertMesDeDeuDies() {
        Article[] articles = { new Article("Entrades per al Concert del Trobador", 12, 20) };
        Magatzem magatzem = new Magatzem(articles);
        magatzem.actualitzarEstat();
        assertEquals(21, articles[0].qualitat);
    }

    @Test
    public void testEntradesConcertEntreSisIDeuDies() {
        Article[] articles = { new Article("Entrades per al Concert del Trobador", 10, 20) };
        Magatzem magatzem = new Magatzem(articles);
        magatzem.actualitzarEstat();
        assertEquals(22, articles[0].qualitat); 
    }

    @Test
    public void testEntradesConcertMenysDeCincDies() {
        Article[] articles = { new Article("Entrades per al Concert del Trobador", 5, 20) };
        Magatzem magatzem = new Magatzem(articles);
        magatzem.actualitzarEstat();
        assertEquals(23, articles[0].qualitat); 
    }

    @Test
    public void testEntradesConcertDespresDelConcert() {
        Article[] articles = { new Article("Entrades per al Concert del Trobador", 0, 20) };
        Magatzem magatzem = new Magatzem(articles);
        magatzem.actualitzarEstat();
        assertEquals(0, articles[0].qualitat); 
    }

    @Test
    public void testEntradesConcertCasLimitSisDies() {
        Article[] articles = { new Article("Entrades per al Concert del Trobador", 6, 20) };
        Magatzem magatzem = new Magatzem(articles);
        magatzem.actualitzarEstat();
        assertEquals(23, articles[0].qualitat); 
    }

    @Test
    public void testEntradesConcertCasLimitOnzeDies() {
        Article[] articles = { new Article("Entrades per al Concert del Trobador", 11, 20) };
        Magatzem magatzem = new Magatzem(articles);
        magatzem.actualitzarEstat();
        assertEquals(22, articles[0].qualitat); 
    }
}