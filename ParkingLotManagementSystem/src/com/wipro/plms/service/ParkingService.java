package com.wipro.plms.service;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.UUID;

import com.wipro.plms.entity.ParkingSlot;
import com.wipro.plms.entity.ParkingTicket;
import com.wipro.plms.entity.Vehicle;
import com.wipro.plms.util.InvalidVehicleException;
import com.wipro.plms.util.ParkingFullException;
import com.wipro.plms.util.SlotOperationException;
import com.wipro.plms.util.TicketNotFoundException;

public class ParkingService {

	private ArrayList<ParkingSlot> slots;
	private ArrayList<ParkingTicket> tickets;
	public ParkingService(ArrayList<ParkingSlot> slots, ArrayList<ParkingTicket> tickets) {
		
		this.slots = slots;
		this.tickets = tickets;
	}
	public ParkingTicket assignSlot(Vehicle v) throws ParkingFullException, SlotOperationException, InvalidVehicleException {
		if (v == null || v.getVehicleNumber() == null || v.getVehicleNumber().isEmpty()) {
            throw new InvalidVehicleException();
        }
		for (ParkingSlot s : slots) {
            if (s.isOccupied() && v.getVehicleNumber().equals(s.getVehicleNumber())) {
                throw new InvalidVehicleException();
            }
        }
		ParkingSlot freeSlot = null;
        for (ParkingSlot s : slots) {
            if (!s.isOccupied()) {
                freeSlot = s;
                break;
            }
        }
        if (freeSlot == null) {
            throw new ParkingFullException();
        }
        if (freeSlot.isOccupied()) {
            throw new SlotOperationException();
        }
        freeSlot.setOccupied(true);
        freeSlot.setVehicleNumber(v.getVehicleNumber());
        ParkingTicket t = new ParkingTicket();
        t.setTicketId(UUID.randomUUID().toString());
        t.setVehicleNumber(v.getVehicleNumber());
        t.setSlotId(freeSlot.getSlotId());
        t.setEntryTime(System.currentTimeMillis());
        

        tickets.add(t);
        return t;

	}
	public double exitVehicle(String tickId) throws TicketNotFoundException, SlotOperationException {

        ParkingTicket tickpos = null;
        for (ParkingTicket t : tickets) {
            if (t.getTicketId().equals(tickId)) {
            	tickpos = t;
                break;
            }
        }

        if (tickpos == null) {
            throw new TicketNotFoundException();
        }        
        long exitTime = System.currentTimeMillis();
        long durationMs = exitTime - tickpos.getEntryTime();
        long hours = (durationMs / (1000 * 60 * 60)) + 1;

        
        long ratePerHour = 20;
        long totalFee = hours * ratePerHour;

        
        tickpos.setExitTime(exitTime);
        tickpos.setTotalFee(totalFee);
        ParkingSlot slot = null;
        for (ParkingSlot s : slots) {
            if (s.getSlotId().equals(tickpos.getSlotId())) {
                slot = s;
                break;
            }
        }

        
        slot.setOccupied(false);
        slot.setVehicleNumber(null);

        return totalFee;
    }
	public void printOccupiedSlots() {
        for (ParkingSlot s : slots) {
            if (s.isOccupied()) {
                System.out.println("Slot: " + s.getSlotId() + " - Vehicle: " + s.getVehicleNumber());
            }
        }
    }
	public void printAvailableSlots() {
        for (ParkingSlot s : slots) {
            if (!s.isOccupied()) {
                System.out.println("Free Slot: " + s.getSlotId());
            }
        }
    }
	public void printTicketHistory() {
        for (ParkingTicket t : tickets) {
            System.out.println("TicketID: "
            		+ t.getTicketId()
            		+ ", Vehicle: " 
            		+ t.getVehicleNumber() 
            		+", Slot: " + t.getSlotId() 
            		+", Entry: " + t.getEntryTime() +", Exit: " 
            		+ t.getExitTime() 
            		+", Fee: Rs." 
            		+ t.getTotalFee());
        }
    }

	
}
