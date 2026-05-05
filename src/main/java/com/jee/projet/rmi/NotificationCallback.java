package com.jee.projet.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface NotificationCallback extends Remote {
    void notifyEvent(String message) throws RemoteException;
}
