import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;


public class PanierAchatTest {
    @Test
    void TestPourConnaitrePrix() {
        PanierAchat panierAchatTest = new PanierAchat(1, 10);

        int prix =  panierAchatTest.prix() ;

        Exception exception =  assertThrows(IllegalArgumentException.class, () -> {
        });

        assertEquals(prix, Long.valueOf(panierAchatTest.prix()));
    }

    @Test
    void GetFinalPrice() {
        CartRepository cartRepository = mock(CartRepository.class);
    }
}