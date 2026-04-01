package com.controle;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

/*
Liste complète des tests
------------------------
Getter
1. tester que getLongueurAlphabet retourne la valeur 10

Chiffrage
.... à compléter

Déchiffrage
12. tester que dechiffrer soit l'inverse de chiffrer
*/

class ChiffrementParSubstitutionTest {
    private static ChiffrementParSubstitution chiffrement;

    private static final String CLE_SUBSTITUTION = "2345678901";     // clé valide correspondant au chiffrement :
                                                                     // 0→2, 1→3, 2→4, 3→5, 4→6, 5→7, 6→8, 7→9, 8→0, 9→1

    @Test
    void _1_tester_getLongueurAlphabet() {
        assertThat(ChiffrementParSubstitution.ALPHABET.length()).isEqualTo(10);
    }



    /* 12.- tester dechiffrer()
        1 seul test suffit :
        vérification de l’invariance de la suite d’opérations chiffrer() _puis_ déchiffrer() sur un texte donné
     */
    @Test
    void _12_tester_dechiffrer() {
        chiffrement = new ChiffrementParSubstitution();
        String texteOriginal = "ID 016-789";
        String resultatChiffre = chiffrement.chiffrer("ID 016-789", CLE_SUBSTITUTION);

        String resultatChiffrement = chiffrement.chiffrer(texteOriginal, CLE_SUBSTITUTION);
        String resultatDechiffrement = chiffrement.dechiffrer(resultatChiffrement, CLE_SUBSTITUTION);

        assertThat(resultatDechiffrement).isEqualTo(texteOriginal);
    }
}