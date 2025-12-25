package tp15;

import java.util.*;
import java.util.Comparator;

public class ComparateurCompose {
	public static void main(String[] args) {
        List<Personne1> personnes = Arrays.asList(
            new Personne1("Jean", "Dupont", 30),
            new Personne1("Marie", "Martin", 25),
            new Personne1("Pierre", "Dupont", 40),
            new Personne1("Sophie", "Martin", 35),
            new Personne1("Paul", "Dupont", 20)
        );
        
     
        Comparator<Personne1> comparateur = Comparator
            .comparing(Personne1::getNom)
            .thenComparing(Personne1::getPrenom)
            .thenComparingInt(Personne1::getAge);
        
     
        System.out.println("Liste triée:");
        personnes.stream()
            .sorted(comparateur)
            .forEach(System.out::println);
        
    
        Comparator<? super Personne1> comparateurVariante = Comparator
            .comparing(Personne1::getNom)
            .thenComparing(Personne1::getAge, Comparator.reverseOrder());
        
        System.out.println("\nListe triée (variante):");
        personnes.stream()
            .sorted(comparateurVariante)
            .forEach(System.out::println);
    }
}