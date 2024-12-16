package commandLine;

import static commandLineMenus.rendering.examples.util.InOut.getString;

import commandLineMenus.ListOption;
import commandLineMenus.Menu;
import commandLineMenus.Option;

import personnel.Employe;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class EmployeConsole 
{
    private Option afficher(final Employe employe)
    {
        return new Option("Afficher l'employé", "l", 
            () -> { System.out.println(employe); });
    }

    ListOption<Employe> editerEmploye()
    {
        return (employe) -> editerEmploye(employe);        
    }

    Option editerEmploye(Employe employe)
    {
        Menu menu = new Menu("Gérer le compte " + employe.getNom(), "c");
        menu.add(afficher(employe));
        menu.add(changerNom(employe));
        menu.add(changerPrenom(employe));
        menu.add(changerMail(employe));
        menu.add(changerPassword(employe));
        menu.add(changerDateArrive(employe)); // Ajout des options pour les dates
        menu.add(changerDateDepart(employe));
        menu.addBack("q");
        return menu;
    }

    private Option changerNom(final Employe employe)
    {
        return new Option("Changer le nom", "n", 
            () -> { employe.setNom(getString("Nouveau nom : ")); });
    }
    
    private Option changerPrenom(final Employe employe)
    {
        return new Option("Changer le prénom", "p", 
            () -> { employe.setPrenom(getString("Nouveau prénom : ")); });
    }
    
    private Option changerMail(final Employe employe)
    {
        return new Option("Changer le mail", "e", 
            () -> { employe.setMail(getString("Nouveau mail : ")); });
    }
    
    private Option changerPassword(final Employe employe)
    {
        return new Option("Changer le password", "x", 
            () -> { employe.setPassword(getString("Nouveau password : ")); });
    }

    private Option changerDateArrive(final Employe employe)
    {
        return new Option("Changer la date d'arrivée", "a", 
            () -> { 
                try {
                    String date = getString("Nouvelle date d'arrivée (YYYY-MM-DD) : ");
                    employe.setDateArrive(LocalDate.parse(date));
                } catch (DateTimeParseException e) {
                    System.out.println("Format de date incorrect. Utilisez le format YYYY-MM-DD.");
                }
            });
    }

    private Option changerDateDepart(final Employe employe)
    {
        return new Option("Changer la date de départ", "d", 
            () -> { 
                try {
                    String date = getString("Nouvelle date de départ (YYYY-MM-DD) : ");
                    employe.setDateDepart(LocalDate.parse(date));
                } catch (DateTimeParseException e) {
                    System.out.println("Format de date incorrect. Utilisez le format YYYY-MM-DD.");
                }
            });
    }
}
