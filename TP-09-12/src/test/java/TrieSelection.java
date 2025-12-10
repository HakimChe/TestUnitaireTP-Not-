public class TrieSelection {

    public int[] trier(int[] tableau) {
        if (tableau == null) {
            throw new IllegalArgumentException("Le tableau ne doit pas être null");
        }

        if (tableau.length == 0) {
            throw new IllegalArgumentException("Le tableau ne doit pas être vide");
        }

        int n = tableau.length;

        for (int i = 0; i < n - 1; i++) {
            int indexMin = i;

            for (int j = i + 1; j < n; j++) {
                if (tableau[j] < 0) {
                    throw new IllegalArgumentException("Le tableau ne doit contenir que des entiers positifs");
                }

                if (tableau[j] < tableau[indexMin]) {
                    indexMin = j;
                }
            }

            if (tableau[i] < 0) {
                throw new IllegalArgumentException("Le tableau ne doit contenir que des entiers positifs");
            }

            // SWAP
            if (indexMin != i) {
                int temporaire = tableau[i];
                tableau[i] = tableau[indexMin];
                tableau[indexMin] = temporaire;
            }
        }

        return tableau;
    }
}