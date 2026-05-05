package com.jee.projet.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.logging.Logger;

public class ClientMain {
    private static final Logger logger = Logger.getLogger(ClientMain.class.getName());

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            PatientRemote service = (PatientRemote) registry.lookup("PatientService");

            NotificationCallback callback = new NotificationCallback() {
                @Override
                public void notifyEvent(String message) {
                    logger.info("Notification recue: " + message);
                }
            };

            NotificationCallback stub =
                    (NotificationCallback) UnicastRemoteObject.exportObject(callback, 0);

            service.registerClient(stub);
            logger.info("Client RMI pret et enregistre.");
        } catch (Exception e) {
            logger.severe("Erreur client RMI: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
