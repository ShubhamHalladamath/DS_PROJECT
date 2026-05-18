package Interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface MultiplyService extends Remote {
    int multiply(int a, int b) throws RemoteException;
}