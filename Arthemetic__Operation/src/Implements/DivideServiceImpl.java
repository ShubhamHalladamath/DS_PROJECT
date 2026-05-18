package Implements;

import Interfaces.DivideService;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class DivideServiceImpl extends UnicastRemoteObject
        implements DivideService {

    public DivideServiceImpl() throws RemoteException {
        super();
    }

    public double divide(int a, int b) {

        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return (double)a / b;
    }
}