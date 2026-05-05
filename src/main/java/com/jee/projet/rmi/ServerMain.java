package com.jee.projet.rmi;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Arrays;

public final class ServerMain {

    public static final int PORT = 1099;
    public static final String BIND_NAME = "PatientRemote";
    public static final String SERVER_HOST = "192.168.219.90";

    private ServerMain() {
    }

    public static void startServer() throws Exception {
        System.setProperty("java.rmi.server.hostname", SERVER_HOST);

        try {
            LocateRegistry.createRegistry(PORT);
            System.out.println("Registry RMI cree sur le port " + PORT);
        } catch (Exception ex) {
            LocateRegistry.getRegistry(PORT);
            System.out.println("Registry RMI deja existant sur le port " + PORT);
        }
        Naming.rebind("rmi://" + SERVER_HOST + ":" + PORT + "/" + BIND_NAME, new PatientRemoteImpl());
    }

    public static void stopServer() throws Exception {
        Naming.unbind("rmi://" + SERVER_HOST + ":" + PORT + "/" + BIND_NAME);
    }

    public static void main(String[] args) {
        try {
            System.out.println("Demarrage du serveur RMI...");
            System.out.println("IP serveur : " + SERVER_HOST);
            System.out.println("Port : " + PORT);
            System.out.println("Nom distant : " + BIND_NAME);

            startServer();

            Registry registry = LocateRegistry.getRegistry(SERVER_HOST, PORT);
            System.out.println("Services publies : " + Arrays.toString(registry.list()));
            System.out.println("Serveur RMI demarre sur rmi://" + SERVER_HOST + ":" + PORT + "/" + BIND_NAME);
        } catch (Exception e) {
            System.out.println("Erreur au demarrage du serveur RMI.");
            e.printStackTrace();
        }
    }}
