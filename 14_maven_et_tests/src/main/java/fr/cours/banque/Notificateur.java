package fr.cours.banque;

/**
 * Envoie un message à un client (email, SMS...).
 * C'est une interface : dans les tests, on la remplacera par un "mock".
 */
public interface Notificateur {

    void notifier(String destinataire, String message);
}
