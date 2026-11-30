package metier;

import java.util.Scanner;

public class Black_Jack
{
    private Table   table   ;
    private Scanner scanner ;

    public Black_Jack ()
    {
        this.table   = new Table() ;
        this.scanner = new Scanner( System.in ) ;
    }

    public void lancerPartie ()
    {
        Joueur   joueur   = this.table.getJoueur()   ;
        Personne croupier = this.table.getCroupier() ;

        System.out.println("=== Bienvenue au Blackjack, " + joueur.getPseudo() + " ===");

        // Boucle principale : continue tant que le joueur a des sous
        while ( joueur.getMonais() > 0 )
        {
            // Réinitialisation des mains et de la pioche pour la nouvelle manche
            joueur.reinitialiserMain();
            croupier.reinitialiserMain();
            this.table.getPioche().initialiserPioche();

            System.out.println("\n----------------------------------------");
            System.out.println("Solde disponible : " + joueur.getMonais() + " jetons.");

            // 1. Demande de la mise
            int mise = 0 ;
            do
            {
                System.out.print("Entrez votre mise : ");
                mise = this.scanner.nextInt();
            }
            while ( !joueur.miser(mise) );

            // 2. Distribution initiale (2 cartes chacun)
            this.table.distribuer();
            this.table.distribuer();

            System.out.println("\nMain du Croupier : " + croupier.getMain()[0].getValeur() + " de " + croupier.getMain()[0].getCouleur() + " + [Carte cachée]");
            System.out.println("Votre main       : " + joueur.afficherMain());

            // 3. Tour du joueur
            while ( !joueur.isPerdu() && joueur.getNbMain() < 21 )
            {
                System.out.print("\nVoulez-vous tirer une carte (t) ou rester (r) ? ");
                String choix = this.scanner.next().toLowerCase();

                if ( choix.equals("t") )
                {
                    this.table.piocherCarte( joueur );
                    System.out.println("Votre main : " + joueur.afficherMain());
                }
                else if ( choix.equals("r") )
                {
                    break ;
                }
            }

            // 4. Tour du croupier et résultat
            if ( joueur.isPerdu() )
            {
                System.out.println("\nVous avez dépassé 21 ! Vous perdez votre mise de " + mise + " jetons.");
            }
            else
            {
                System.out.println("\n--- Tour du Croupier ---");
                System.out.println("Main du Croupier : " + croupier.afficherMain());

                while ( croupier.getNbMain() < 17 )
                {
                    this.table.piocherCarte( croupier );
                    System.out.println("Le croupier tire : " + croupier.afficherMain());
                }

                this.determinerGagnant( joueur, croupier, mise );
            }

            System.out.println("Nouveau solde : " + joueur.getMonais() + " jetons.");

            // Optionnel : proposer de quitter si le joueur a encore des sous
            if ( joueur.getMonais() > 0 )
            {
                System.out.print("\nContinuer à jouer (o/n) ? ");
                String continuer = this.scanner.next().toLowerCase();
                if ( continuer.equals("n") )
                {
                    break ;
                }
            }
        }

        if ( joueur.getMonais() <= 0 )
        {
            System.out.println("\n=== Game Over ! Vous n'avez plus de jetons. ===");
        }
        else
        {
            System.out.println("\n=== Merci d'avoir joué ! Vous repartez avec " + joueur.getMonais() + " jetons. ===");
        }
    }

    private void determinerGagnant ( Joueur joueur, Personne croupier, int mise )
    {
        int scoreJoueur   = joueur.getNbMain()   ;
        int scoreCroupier = croupier.getNbMain() ;

        System.out.println("\n--- Résultat ---");
        if ( croupier.isPerdu() || scoreJoueur > scoreCroupier )
        {
            System.out.println("Gagné ! Vous remportez " + (mise * 2) + " jetons.");
            joueur.setMonais( joueur.getMonais() + (mise * 2) );
        }
        else if ( scoreJoueur == scoreCroupier )
        {
            System.out.println("Égalité (Push) ! Vous récupérez votre mise de " + mise + " jetons.");
            joueur.setMonais( joueur.getMonais() + mise );
        }
        else
        {
            System.out.println("Perdu ! Le croupier gagne avec " + scoreCroupier + " points.");
        }
    }

    public static void main ( String[] args )
    {
        Black_Jack jeu = new Black_Jack();
        jeu.lancerPartie();
    }
}
