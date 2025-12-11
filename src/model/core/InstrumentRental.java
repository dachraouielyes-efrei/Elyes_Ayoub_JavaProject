package model.core;

public class InstrumentRental extends Service {
    protected Instrument instrument;
    protected Person booker;
    protected TimeSlot slot;

    public InstrumentRental() {}

    public InstrumentRental(String description, double price, Instrument instrument, Person booker, TimeSlot slot) {
        super(description, price);
        this.instrument = instrument;
        this.booker = booker;
        this.slot = new TimeSlot(slot);
    }

    // Getters =========================================================
    public Instrument getInstrument() { return instrument; }

    public Person getBooker() { return booker; }

    public TimeSlot getSlot() { return slot; }

    // Setters =========================================================
    public void setInstrument(Instrument instrument) { this.instrument = instrument; }

    public void setBooker(Person booker) { this.booker = booker; }

    public void setSlot(TimeSlot slot) { this.slot = slot; }

    // =================================================================
}
