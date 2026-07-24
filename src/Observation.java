public class Observation {
    private String plateNumber;
    private String date;
    private CarType carType;
    private int speed;
    private SeatbeltStatus seatbeltStatus;

    public Observation(String plateNumber, String date, CarType carType, int speed, SeatbeltStatus seatbeltStatus) {
        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = carType;
        this.speed = speed;
        this.seatbeltStatus = seatbeltStatus;
    }

    public String getPlateNumber() { return plateNumber; }
    public String getDate() { return date; }
    public CarType getCarType() { return carType; }
    public int getSpeed() { return speed; }
    public SeatbeltStatus getSeatbeltStatus() { return seatbeltStatus; }
}