package Servers;

import Implements.AddServiceImpl;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class AddServer {

    public static void main(String[] args) {

        try {

            AddServiceImpl obj = new AddServiceImpl();

            Registry registry =
                    LocateRegistry.createRegistry(1099);

            registry.rebind("AddService", obj);

            System.out.println("Addition Server Ready");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}