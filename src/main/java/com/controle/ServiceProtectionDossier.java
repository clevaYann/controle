package com.controle;

public class ServiceProtectionDossier {

    private final ChiffrementParSubstitution chiffrementParSubstitution;

    public ServiceProtectionDossier(ChiffrementParSubstitution chiffrement) {
        if (chiffrement == null) {
            throw new IllegalArgumentException("Le service de chiffrement ne peut pas être null");
        }
        this.chiffrementParSubstitution = chiffrement;
    }

    public String produireResumeDossierChiffre(String nomClient, String numeroDossier, String cle) {
        /*
         * But :
         * - chiffrer le numéro de dossier
         * - construire un message à retourner
         -----------------*/

        if (nomClient == null || nomClient.isBlank()) {
            throw new IllegalArgumentException("Le nom du client est obligatoire");
        }

        String numeroDossierChiffre = chiffrementParSubstitution.chiffrer(numeroDossier, cle);

        return "Client : " + nomClient + " - Dossier chiffré : " + numeroDossierChiffre;

    }

    public String produireResumeDossierEnClair(String nomClient, String numeroDossierChiffre, String cle) {
        /*
         * But :
         * - déchiffrer un numéro de dossier
         * - construire un message à retourner
         ----------*/

        if (nomClient == null || nomClient.isBlank()) {
            throw new IllegalArgumentException("Le nom du client est obligatoire");
        }

        String numeroDossierEnClair = chiffrementParSubstitution.dechiffrer(numeroDossierChiffre, cle);

        return "Client : " + nomClient + " - Dossier en clair : " + numeroDossierEnClair;
    }
}