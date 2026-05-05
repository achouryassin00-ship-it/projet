package com.jee.projet.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.logging.Logger;

public final class RmiNotificationService {
    private static final Logger logger = Logger.getLogger(RmiNotificationService.class.getName());
    private static final String HOST = "localhost";
    private static final int PORT = 1099;
    private static final String SERVICE_NAME = "PatientService";

    private RmiNotificationService() {
    }

    public static void notifyClients(String message) {
        try {
            Registry registry = LocateRegistry.getRegistry(HOST, PORT);
            PatientRemote service = (PatientRemote) registry.lookup(SERVICE_NAME);
            service.sendNotification(message);
        } catch (Exception e) {
            logger.warning("Notification RMI non envoyee: " + e.getMessage());
        }
    }
}
