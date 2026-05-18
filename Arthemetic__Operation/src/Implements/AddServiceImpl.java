package Implements;

import Interfaces.AddService;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class AddServiceImpl extends UnicastRemoteObject
        implements AddService {

    public AddServiceImpl() throws RemoteException {
        super();
    }

    public int add(int a, int b) {
        return a + b;
    }
}