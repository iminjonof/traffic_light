enum TrafficLight {
    RED, YELLOW, GREEN
}

class TrafficLightSimulator {

    private TrafficLight currentLight;

    public TrafficLightSimulator(TrafficLight startLight) {
        this.currentLight = startLight;
    }

    public void changeColor() {
        switch (currentLight) {
            case RED -> currentLight = TrafficLight.GREEN;
            case GREEN -> currentLight = TrafficLight.YELLOW;
            case YELLOW -> currentLight = TrafficLight.RED;
        }
    }

    @Override
    public String toString() {
        return "Current traffic light: " + currentLight;
    }
}

public class Main {
    public static void main(String[] args) {

        TrafficLightSimulator simulator =
                new TrafficLightSimulator(TrafficLight.RED);

        for (int i = 0; i < 10; i++) {
            System.out.println(simulator);
            simulator.changeColor();
        }
    }
}