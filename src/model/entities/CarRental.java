package model.entities;

import java.util.Date;

public class CarRental {
    private Date start;
    private Date finish;
    private Vehicle vehicle;
    private Invoice invoice;

    public CarRental(Date finish, Date start, Vehicle vehicle) {
        this.finish = finish;
        this.start = start;
        this.vehicle = vehicle;
    }

    public Date getFinish() {
        return finish;
    }

    public void setFinish(Date finish) {
        this.finish = finish;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public Date getStart() {
        return start;
    }

    public void setStart(Date start) {
        this.start = start;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}
