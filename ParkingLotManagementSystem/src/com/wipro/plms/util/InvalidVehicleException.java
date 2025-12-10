package com.wipro.plms.util;

public class InvalidVehicleException extends Exception{

	@Override
	public String toString() {
		return "InvalidVehicleException: Invalid or duplicate vehicle.";
	}
}
