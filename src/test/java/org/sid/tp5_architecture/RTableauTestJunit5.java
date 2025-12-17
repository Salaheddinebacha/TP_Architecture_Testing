package org.sid.tp5_architecture;

import org.sid.tp5_architecture.metier.Rtableau;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class RTableauTestJunit5 {
    private Rtableau tableau;

    @BeforeEach
    public void setUp() {
        tableau = new Rtableau(5);
    }

    @AfterEach
    public void tearDown() {
        tableau = null;
    }
    @Test
    void contextLoads() {
    }
    @Test
    public void testAjouterSucces() {
        // Objectif : Vérifier l'ajout d'un élément valide
        Rtableau tableau = new Rtableau(3);
        tableau.ajouter("element1");
        Assertions.assertTrue(tableau.contenir("element1"), "L'élément aurait dû être ajouté");
    }

    // 2. Test : Échec lors de l'ajout d'un élément au-delà de la capacité maximale

    @Test
    public void testAjouterEchec() {
        // Test : Échec lors de l'ajout d'un élément au-delà de la capacité maximale
        Rtableau tableau = new Rtableau(1);
        tableau.ajouter("element1");
        try {
            tableau.ajouter("element2"); // Doit échouer
            Assertions.fail("Une exception aurait dû être levée pour capacité dépassée");
        } catch (Exception e) {
            Assertions.assertTrue(true, "Exception correctement levée");
        }
    }

    // 3. Test : Suppression d'un élément absent

    @Test
    public void testSupprimerElementNonExistant() {
        // Test : Suppression d'un élément absent
        Rtableau tableau = new Rtableau(3);
        Assertions.assertFalse(tableau.supprimer("elementInexistant"), "La suppression aurait dû échouer");
    }

    // 4. Test : Vidage complet du tableau :

    @Test
    public void testViderTableau() {
        // Test : Vidage complet du tableau
        Rtableau tableau = new Rtableau(3);
        tableau.ajouter("element1");
        tableau.ajouter("element2");
        tableau.vider();
        Assertions.assertEquals(0, tableau.taille(), "Le tableau aurait dû être vide");    }
}
