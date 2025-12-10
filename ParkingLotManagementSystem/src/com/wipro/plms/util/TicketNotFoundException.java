package com.wipro.plms.util;

public class TicketNotFoundException extends Exception {

	@Override
	public String toString() {
		return "TicketNotFoundException: Ticket not found.";
	}

	

}
