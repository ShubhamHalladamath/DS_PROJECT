package Implements;

import Interfaces.MultiplyService;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class MultiplyServiceImpl extends UnicastRemoteObject
        implements MultiplyService {

    public MultiplyServiceImpl() throws RemoteException {
        super();
    }

    public int multiply(int a, int b) {
        return a * b;
    }
}