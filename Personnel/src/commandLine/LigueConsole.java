package commandLine;

import static commandLineMenus.rendering.examples.util.InOut.getString;

import java.util.List;
import commandLineMenus.Menu;
import commandLineMenus.Option;
import personnel.Employe;
import personnel.Ligue;

public class LigueConsole
{
    private Ligue ligue;

    public LigueConsole(Ligue ligue)
    {
        this.ligue = ligue;
    }

    public Option editerLigue()
    {
        Menu menu = new Menu("Gérer la ligue : " + ligue.getNom(), "e");
        menu.add(afficherLigue());
        menu.add(changerNomLigue());
        menu.add(gererEmployes());
        menu.add(changerAdministrateur()); // Nouvelle option ajoutée
        menu.addBack("q");
        return menu;
    }

    private Option afficherLigue()
    {
        return new Option("Afficher la ligue", "l", () -> System.out.println(ligue));
    }

    private Option changerNomLigue()
    {
        return new Option("Changer le nom de la ligue", "n",
            () -> ligue.setNom(getString("Nouveau nom de la ligue : ")));
    }

    private Option gererEmployes()
    {
        return new Option("Gérer les employés de la ligue", "g",
            () -> new EmployeConsole().editerEmploye(ligue));
    }

    private Option changerAdministrateur()
    {
        return new Option("Changer l'administrateur de la ligue", "a", 
            () -> {
                System.out.println("Liste des employés de la ligue : ");
                List<Employe> employes = ligue.getEmployes();

                // Afficher les employés avec un index
                for (int i = 0; i < employes.size(); i++) 
                {
                    System.out.println((i + 1) + " - " + employes.get(i).getNom() + " " + employes.get(i).getPrenom());
                }

                try 
                {
                    int choix = Integer.parseInt(getString("Sélectionnez le numéro de l'employé à promouvoir administrateur : ")) - 1;

                    if (choix >= 0 && choix < employes.size()) 
                    {
                        ligue.setAdministrateur(employes.get(choix));
                        System.out.println("L'administrateur de la ligue a été changé avec succès !");
                    } 
                    else 
                    {
                        System.out.println("Choix invalide. Veuillez réessayer.");
                    }
                } 
                catch (NumberFormatException e) 
                {
                    System.out.println("Entrée invalide. Veuillez entrer un numéro valide.");
                }
            });
    }
}
