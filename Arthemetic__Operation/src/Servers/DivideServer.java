package Servers;

import Implements.DivideServiceImpl;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class DivideServer {

    public static void main(String[] args) {

        try {

            DivideServiceImpl obj =
                    new DivideServiceImpl();

            Registry registry =
                    LocateRegistry.createRegistry(1101);

            registry.rebind("DivideService", obj);

            System.out.println("Division Server Ready");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
