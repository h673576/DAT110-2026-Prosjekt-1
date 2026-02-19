package no.hvl.dat110.rpc;

import no.hvl.dat110.TODO;
import no.hvl.dat110.messaging.*;

import java.io.IOException;
import java.rmi.UnknownHostException;

public class RPCClient {

	// underlying messaging client used for RPC communication
	private MessagingClient msgclient;

	// underlying messaging connection used for RPC communication
	private MessageConnection connection;

	public RPCClient(String server, int port) {

		msgclient = new MessagingClient(server,port);
	}

	public void connect() {

		// TODO - START
		try {
			connection = msgclient.connect();
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// TODO - END
	}

	public void disconnect() {

		// TODO - START
		// disconnect by closing the underlying messaging connection
		if (connection != null) {
			connection.close();
		}
		// TODO - END
	}

		/*
		 Make a remote call om the method on the RPC server by sending an RPC request message and receive an RPC reply message

		 rpcid is the identifier on the server side of the method to be called
		 param is the marshalled parameter of the method to be called
		 */

	public byte[] call(byte rpcid, byte[] param) {

		byte[] returnval = null;

		// TODO - START

		byte[] request = RPCUtils.encapsulate(rpcid, param);

		connection.send(new Message(request));


		Message response = connection.receive();

		returnval = RPCUtils.decapsulate(response.getData());

			/*

			The rpcid and param must be encapsulated according to the RPC message format

			The return value from the RPC call must be decapsulated according to the RPC message format

			*/


		// TODO - END
		return returnval;

	}
}
