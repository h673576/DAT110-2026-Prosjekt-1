package no.hvl.dat110.messaging;

import java.util.Arrays;

import no.hvl.dat110.TODO;

public class MessageUtils {

	public static final int SEGMENTSIZE = 128;

	public static int MESSAGINGPORT = 8080;
	public static String MESSAGINGHOST = "localhost";

	public static byte[] encapsulate(Message message) {

		byte[] segment = new byte[SEGMENTSIZE];
		byte[] data = message.getData();

		// TODO - START

		segment[0] = (byte) data.length;

		System.arraycopy(data, 0, segment, 1, data.length);

		// encapulate/encode the payload data of the message and form a segment
		// according to the segment format for the messaging layer


		// TODO - END
		return segment;

	}

	public static Message decapsulate(byte[] segment) {

		int payloadLength = segment[0] & 0xFF; // Convert byte to unsigned int (0–127)

		// Extract the payload from the segment
		byte[] data = Arrays.copyOfRange(segment, 1, 1 + payloadLength);

		// Create and return a new Message object
		return new Message(data);

	}
	
}
