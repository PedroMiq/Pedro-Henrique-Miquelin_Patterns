package Observer;
import java.util.ArrayList;
import java.util.List;

public class WeatherStation {
    private List<TemperatureObserver> observers = new ArrayList<>();
    public void subscribe(TemperatureObserver o){
        observers.add(o);
    }
    public void unsubscribe(TemperatureObserver o){
        observers.remove(o);
    }
    private double temperature;

    public void setTemperature(double temp){
        this.temperature = temp;
        notifyObservers();
    }
    private void notifyObservers(){
        for (TemperatureObserver o : observers){
            o.onTemperatureChanged(temperature);
        }
    }
}
