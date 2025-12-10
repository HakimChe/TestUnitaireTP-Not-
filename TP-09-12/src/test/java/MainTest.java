import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    void TestUtilisation() {
        TrieSelection trie = new TrieSelection();
        int[] arr = {4,6,1,2,0,3};
        int[] resultat = {0,1,2,3,4,6};

        int[] tabTrier = trie.trier(arr);

        assertArrayEquals(tabTrier, resultat, "Le tableau n'est pas trier");
    }

    @Test
    void TestTabVide() {
        TrieSelection trie = new TrieSelection();
        int[] tab = { };

        //double[] tabTrier = trie.trier(tab);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            trie.trier(tab);
            });

        assertEquals("Le tableau ne doit pas être vide", exception.getMessage());

    }

}

