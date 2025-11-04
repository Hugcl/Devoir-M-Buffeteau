import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choix;


        do {

            do {

                System.out.println("1: Exercice 1");
                System.out.println("2: Exercice 2");
                System.out.println("3: Exercice 3");
                System.out.println("4: Exercice 4");
                System.out.println("5: Exercice 5");
                System.out.println("6: Exercice 6");
                System.out.println("7: Exercice 7");
                System.out.println("8: Exercice 8");
                System.out.println("0: Quitter");
                System.out.print("Votre choix:");
                choix = input.nextInt();
            } while (choix < 0 || choix > 8);
            switch (choix) {
                case 1:

                    double kms;
                    do {

                        System.out.print("Nombres de kms: ");
                        kms = input.nextDouble();
                    } while (kms <= 0);
                    if(kms < 25000) {
                        System.out.println("Vos frais kilométriques sont de: "+ kms * 0.32);
                    }
                    else {
                        System.out.println("Vos frais kilométriques sont de: "+ kms * 0.22);
                    }

                    break;
                case 2:

                    double ancienR;
                    double nouveauR;
                    System.out.print("Ancien relevé: ");
                    ancienR = input.nextDouble();

                    do {

                        System.out.print("Nouveau relevé: ");
                        nouveauR = input.nextDouble();

                    } while (nouveauR < ancienR);

                    double consomation = nouveauR - ancienR;
                    System.out.println("Votre consommation est de: " + consomation);

                    double tranche1 = 0.083;
                    double tranche2 = 0.076;
                    double tranche3 = 0.06;

                    double facture;

                    if(consomation <= 100.00) {
                        facture = consomation + tranche1;
                    }
                    else if(consomation <= 200.00) {
                        facture = (100 * tranche1) + ((consomation - 100) * tranche2);
                    }
                    else {
                        facture = (100 * tranche1) + (100* tranche2) + ((consomation - 200) * tranche3);
                    }
                    System.out.println("Votre facture est de: " + facture);



                    break;
                case 3:

                    int n;
                    do {
                        System.out.print("Votre nombre : ");
                        n = input.nextInt();
                    } while (n <= 0);

                    int somme = 0;
                    for (int i = 1; i <= n; i++) {
                        somme += i;
                    }

                    System.out.println("La somme est de : " + somme);


                    break;
                case 4:
                    int valeur;
                    int facto = 1;
                    do {
                        System.out.print("Quel est votre nombre : ");
                        valeur = input.nextInt();
                    }while(valeur < 0);

                    for(int i = 1; i <= valeur; i++)
                    {

                        facto = facto * i;
                    }

                    System.out.println("La factorielle est de : " + facto);

                    break;
                case 5:
                    int nbEtoiles;
                    do {
                        System.out.print("Nombre d'étoile : ");
                        n = input.nextInt();
                    } while (nbEtoiles < 0);

                    for (int i = 1 ; i < nbEtoiles; i++) {
                        System.out.print("*  ");
                    }
                    System.out.println();

                    break;
                case 6:
                    int nbLignes, nbColonnes;
                    do {
                        System.out.print("Combien de lignes:");
                                nbLignes = input.nextInt();
                    }while(nbLignes < 0);

                    do {
                        System.out.print("Combien de colonnes:");
                        nbColonnes = input.nextInt();
                    }while nbColonnes < 0);

                    for(int i = 1; i <= nbLignes; i++)
                    {
                        for(int j = 1; j <= nbColonnes; j++);
                        {
                            System.out.print("* ");
                    }
                    System.out.print("\n");
            }
                    break;
                case 7:

                    int du;
                    int jusqua;
                    do {
                        System.out.print("Du : ");
                        du = input.nextInt();
                    }while(du < 0);

                    do {
                        System.out.print("Jusqua : ");
                        jusqua = input.nextInt();
                    }while(jusqua < 0);

                    for (int i = 1; i <= du; i++)
                    {
                        System.out.print(i + " * " + du + " = " + i + * du);
                    }
//                    int nbnombre;
//                    int nbmultiplicateur;
//                    do {
//                        System.out.print("Votre nombre : ");
//                        nbnombre = input.nextInt();
//                        for (int i = 1; i <= nbnombre; i++) {}
//                    }while(nbnombre < 0);
//                    do {
//                        System.out.println("Votre nombre de multiplicateur jusqu'a : ");
//                        nbmultiplicateur = input.nextInt();
//                        for (int i = 1; i <= nbmultiplicateur; i++) {
//                        }
//                    }while(nbmultiplicateur < 0);
//                    System.out.println(nbnombre*nbmultiplicateur);
//                    int [ ] monTab = new int[nbnombre];


                    break;
                case 8:

                    int nbPropose;
                    int nbRechercher;
                    int nbCoups;

                    nbRechercher = 1 + Math.floor(Math.random() * 100);
                    System.out.println("Nombre à trouver : " + nbRechercher);

                    do {
                        System.out.print("Quel est votre nombre : ");
                        nbPropose = input.nextInt();
                    }while(nbPropose < 0);

                    while (nbPropose != nbRechercher && nbCoups<5)
                    {
                        if(nbPropose > nbRechercher);
                        {
                            System.out.print("Trop grand ");
                        }
                        else
                        {
                            System.out.print("Trop petit ");
                        }
                        do {
                            System.out.print("Quel est votre nombre : ");
                            nbPropose = input.nextInt();
                        }while(nbPropose < 0);
                    }
                    if(nbPropose > nbRechercher);
                {
                    System.out.println("Bravo ! Vous avez trouvé le nombre : " + nbRechercher + " en " + nbCoups);
            }
                    else
                {
                    System.out.println("Perdu : il fallait trouver " + nbRechercher);
                }


                    break;
                case 0:
                    System.out.println("Vous avez quitter le projet");
                    break;
            }
        }while(choix != 0);



    }
}