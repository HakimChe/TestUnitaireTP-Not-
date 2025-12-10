public class PanierAchat {
    int id ;
    int quantite;
    PanierAchat panierAchat;
    int prixArticle = 15 ;

    public PanierAchat(int id, int quantite) {
        this.id = id;
        this.quantite = quantite;
    }

    public int getQuantite() {
        return quantite;
    }

    public int prix() {
        int prixTt = quantite * prixArticle;
        if( prixTt < 50){
            return prixTt + 10 ;
        }
        else if( prixTt > 50){
            return prixTt + 5 ;
        }
        else{
            return prixTt;
        }
    }

}
