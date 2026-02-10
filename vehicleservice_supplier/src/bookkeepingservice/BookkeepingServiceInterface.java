package bookkeepingservice;

import java.rmi.Remote;
import java.rmi.RemoteException;

import model.Receipt;

public interface BookkeepingServiceInterface extends Remote{

	void saveReceipt(Receipt receipt) throws RemoteException;
}
