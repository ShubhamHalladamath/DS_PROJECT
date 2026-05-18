package Servers;

import Implements.MultiplyServiceImpl;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MultiplyServer {

    public static void main(String[] args) {

        try {

            MultiplyServiceImpl obj =
                    new MultiplyServiceImpl();

            Registry registry =
                    LocateRegistry.createRegistry(1100);

            registry.rebind("MultiplyService", obj);

            System.out.println("Multiplication Server Ready");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}