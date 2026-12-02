package Observer;

public class Main {
    public static void main(String[] args){
        WeatherStation station = new WeatherStation();
        ConsoleDisplay Display = new ConsoleDisplay();
        FanController Fan = new FanController();

        station.subscribe(Display);
        station.subscribe(Fan);

        station.setTemperature(26);
        station.setTemperature(30);

        station.unsubscribe(Display);
        station.setTemperature(27);
    }
}
