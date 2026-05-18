package Interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface DivideService extends Remote {
    double divide(int a, int b) throws RemoteException;
}