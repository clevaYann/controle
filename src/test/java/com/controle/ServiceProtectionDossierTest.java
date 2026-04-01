package com.controle;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.mockito.Mockito.mock;

/*
Liste complète des tests
------------------------
Constructeur
1. tester qu'il lève une exception quand le chiffrement est null

Méthode produireResumeDossierChiffre(...)
2. tester qu'elle lève une exception lorsque le nom du client est null
3. tester qu'elle lève une exception lorsque le nom du client est vide
4. tester qu'un message est construit avec un numéro de dossier chiffré
5. tester qu'elle propage l'exception ErreurContenuCle
6. tester qu'elle propage l'exception ErreurLongueurCle
7. tester qu'elle propage l'exception ErreurTexteNull

Méthode produireResumeDossierEnClair(...)
8. tester qu'elle lève une exception lorsque le nom du client est null
9. tester qu'elle lève une exception lorsque le nom du client est vide
10. tester qu'un message est construit avec un numéro de dossier en clair
11. tester qu'elle propage l'exception ErreurContenuCle
12. tester qu'elle propage l'exception ErreurLongueurCle
13. tester qu'elle propage l'exception ErreurTexteNull
 */
class ServiceProtectionDossierTest {

    @Test
    void _1_tester_constructeur() {

        Throwable erreur = catchThrowable(() -> {
            new ServiceProtectionDossier(null);
        });

        assertThat(erreur)
                .isInstanceOf(IllegalArgumentException.class);
    }

}