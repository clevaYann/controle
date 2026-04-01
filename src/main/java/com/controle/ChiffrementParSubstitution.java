package com.controle;

public class ChiffrementParSubstitution {
  public final static String ALPHABET = "0123456789";

  public static int getLongueurAlphabet() {
    return ALPHABET.length();
  }


  public String chiffrer(String texte, String cle) throws RuntimeException {
    /* But :
     * - Lorsque les conditions sont réunies (clé et texte à chiffrer valides) chiffre les valeurs 0..9 contenues dans le texte avec la clé de substitution.
     *   Les autres caractères sont conservés.
     * - Sinon, lève une exception
     -----------*/

    // vérification des données du chiffrement
    verifierCle(cle);

    // vérification du texte
    if (texte == null) {
      throw new ErreurTexteNull("Le texte ne peut pas être null");
    }

    // chiffrement du texte initial >> resultatChiffre
    // Stratégie : Parcours complet du texte à chiffre, avec traitement systématique (substitutionOuPas) sur caractère courant
    char caractereCourant;
    int positionCarCourantDansAlphabet;
    char caractereSubstitue;
    StringBuilder resultatChiffre = new StringBuilder(texte.length());  // texte chiffré, à construire
    int longueurTexte = texte.length();

    for (int i = 0; i < longueurTexte; i++) {

      // définir le caractère courant concerné et sa position dans l'alphabet
      caractereCourant = texte.charAt(i);
      positionCarCourantDansAlphabet = ALPHABET.indexOf(caractereCourant);  // retourne -1 si caractereCourant non trouvé dans l'alphabet
                                                                            //             cad si caractereCourant n'est pas un chiffe
      // le substituer ou le laisser à l'identique >> caractereSubstitue, resultatChiffre
      if (positionCarCourantDansAlphabet >= 0) {
        caractereSubstitue = cle.charAt(positionCarCourantDansAlphabet);
        resultatChiffre.append(caractereSubstitue);
      } else {
        resultatChiffre.append(caractereCourant);
      }
    }

    return resultatChiffre.toString();
  }

  public String dechiffrer(String texte, String cle) throws RuntimeException {
    /* But :
     * - Lorsque les conditions sont réunies (clé et texte à déchiffrer valides) DEchiffre les valeurs 0..9 contenues dans le texte avec la clé de substitution.
     *   Les autres caractères sont conservés.
     * - Sinon, lève une exception
     ---------------*/


    // vérification des données du dechiffrement
    verifierCle(cle);

    // vérifier le texte
    if (texte == null) {
      throw new ErreurTexteNull("Le texte ne peut pas être null");
    }

    // déchiffrement du texte fourni >> caractereEnClair, resultatEnClair
    // Stratégie : Parcours complet du texte chiffré, avec traitement systématique (substitutionOuPas) sur caractère courant
    char caractereCourant;
    int positionCarCourantDansCle;
    char caractereEnClair;
    StringBuilder resultatEnClair = new StringBuilder(texte.length()); // texte en clair, à construire
    int longueurTexte = texte.length();

    for (int i = 0; i < longueurTexte; i++) {

      // définir le caractère courant concerné et sa position dans la clé
      caractereCourant = texte.charAt(i);
      positionCarCourantDansCle = cle.indexOf(caractereCourant);    // retourne -1 si caractereCourant non trouvé dans la clé
                                                                    //             cad si caractereCourant n'est pas un chiffe

      // le substituer ou le laisser à l'identique >> caractereEnClair
      if (positionCarCourantDansCle >= 0) {
        // On récupère le caractère original dans l'ALPHABET
        caractereEnClair = ALPHABET.charAt(positionCarCourantDansCle);

        resultatEnClair.append(caractereEnClair);
      } else {
        resultatEnClair.append(caractereCourant);
      }
    }
    return resultatEnClair.toString();
  }

  // ---------------- VALIDATION DE LA CLE ----------------

  private void verifierCle(String cle) throws RuntimeException {

    // Vérification erreur clé null
    if (cle == null) {
      throw new ErreurContenuCle("La clé ne peut pas être null");
    }

    // Vérification erreur mauvaise longueur de clé
    if (cle.length() != ALPHABET.length()) {
      throw new ErreurLongueurCle(
              "La clé doit contenir exactement " + ALPHABET.length() + " caractères");
    }

    // Vérification du contenu de la clé :
    //  - elle ne contient que des chiffres
    //  - elle ne contient pas de doublon.
    // Stratégie : Recherche de 1ere occurrence d'erreur dans la clé : on cherche la première occurrence d'élément courant ne vérifiant pas les propriétés énnoncées.

    boolean[] caracteresDejaUtilises = new boolean[ALPHABET.length()];  // indicateur d'utilisation unique de chaque élement de la clé
    char caractereCourant;
    int positionCaractereCourantDansAlphabet;
    int longueurCle = cle.length();

    int i = 0 ; // indice de parcours dans la cle
    while (i < longueurCle ) {

      // définir le caractère courant concerné et sa position dans l'alphabet
      caractereCourant = cle.charAt(i);
      positionCaractereCourantDansAlphabet = ALPHABET.indexOf(caractereCourant); // retourne -1 si caractereCourant non trouvé dans la clé
                                                                                 //             cad si caractereCourant n'est pas un chiffe
      // le caractère courant n'est pas un chiffre
      if (positionCaractereCourantDansAlphabet < 0) {
        throw new ErreurContenuCle("Caractère interdit dans la clé");
      }

      // le caractère courant est déjà présent dans la clé (doublon)
      if (caracteresDejaUtilises[positionCaractereCourantDansAlphabet]) {
        throw new ErreurContenuCle("Doublon détecté dans la clé");
      }

      // marquer le caractère courant comme déjà utilisé
      caracteresDejaUtilises[positionCaractereCourantDansAlphabet] = true;

      // passer à l'élément suivant
      i++;
    }
  }
}
