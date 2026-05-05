package com.jee.projet.rmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

public class PatientRemoteImpl extends UnicastRemoteObject implements PatientRemote {
    private static final Logger logger = Logger.getLogger(PatientRemoteImpl.class.getName());
    private final List<NotificationCallback> clients = new ArrayList<>();

    public PatientRemoteImpl() throws RemoteException {
        super();
    }

    @Override
    public synchronized void registerClient(NotificationCallback client) throws RemoteException {
        clients.add(client);
        logger.info("Client RMI connecte. Total clients: " + clients.size());
    }

    @Override
    public synchronized void sendNotification(String message) throws RemoteException {
        logger.info("Envoi notification RMI: " + message);

        Iterator<NotificationCallback> iterator = clients.iterator();
        while (iterator.hasNext()) {
            NotificationCallback client = iterator.next();
            try {
                client.notifyEvent(message);
            } catch (RemoteException e) {
                logger.warning("Client RMI indisponible, suppression du callback: " + e.getMessage());
                iterator.remove();
            }
        }
    }
}
