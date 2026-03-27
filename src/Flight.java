public class Flight {

    private String flightID;
    private String destination;
    private BoardingPass pass;


    public Flight(String flightID, String destination, String seatNumber, String gate){

        this.flightID = flightID;
        this.destination = destination;
        this.pass = new BoardingPass(seatNumber, gate);
    }

    @Override
    public String toString(){
        return "Flight: " + flightID +
                " -> " + destination +
                " | " + pass.toString();
    }


}
