package metier;

public class Personne 
{
    String  pseudo ;
    boolean perdu  ;
    Carte[] main   ;
    int nbCarte    ;
    int nbMain     ; // TODO : A faire nbMain

    public Personne ( String pseudo )
    {
        this.pseudo = pseudo ;
        this.perdu  = false ;

        this.main   = new Carte[20] ;
        nbCarte     = 0 ;
        nbMain      = 0 ;
    }

    public String  getPseudo  () { return this.pseudo  ; }
    public Carte[] getMain    () { return this.main    ; }
    public int     getNbCarte () { return this.nbCarte ; }
    public int     getNbMain  () { return this.nbMain  ; }
    public boolean isPerdu    () { return this.perdu   ; }

    public void    setMain   ( Carte[] main  ) { this.main   = main   ; }

    public void ajouterCarte ( Carte   carte ) 
    { 
        this.main[nbCarte] = carte ;
        nbCarte ++ ;
        calculerMain() ;
    }

    public void estPerdu () 
    { 
        if ( this.nbMain > 21  ) this.perdu = true ;
    }

    public void calculerMain ()
    {
        int total = 0 ;
        int nbAs  = 0 ;

        for ( int cpt = 0 ; cpt < this.nbCarte ; cpt++ )
        {
            String val = this.main[cpt].getValeur() ;

            if ( val.equals("As") )
            {
                total += 11 ;
                nbAs++ ;
            }
            else if ( val.equals("Valet") || val.equals("Reine") || val.equals("Roi") )
            {
                total += 10 ;
            }
            else
            {
                total += Integer.parseInt(val) ;
            }
        }

        while ( total > 21 && nbAs > 0 )
        {
            total -= 10 ;
            nbAs-- ;
        }

        this.nbMain = total ;
        this.estPerdu() ;
    }

    public void reinitialiserMain ()
    {
        this.main    = new Carte[20] ;
        this.nbCarte = 0 ;
        this.nbMain  = 0 ;
        this.perdu   = false ;
    }

    public String afficherMain ()
    {
        String res = "" ;
        for ( int cpt = 0 ; cpt < this.nbCarte ; cpt++ )
        {
            res += this.main[cpt].getValeur() + " de " + this.main[cpt].getCouleur() ;
            if ( cpt < this.nbCarte - 1 ) res += ", " ;
        }
        return res + " (Total : " + this.nbMain + ")" ;
    }
}
