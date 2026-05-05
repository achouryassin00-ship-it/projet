package com.jee.projet.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface PatientRemote extends Remote {

    void registerClient(NotificationCallback client) throws RemoteException;

    void sendNotification(String message) throws RemoteException;
}
