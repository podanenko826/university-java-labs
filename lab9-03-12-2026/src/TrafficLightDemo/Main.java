package TrafficLightDemo;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        TrafficLight.TrafficLightSimulation simulator = new TrafficLight.TrafficLightSimulation(TrafficLight.TrafficLightColor.RED);

        while (true) {
            TrafficLight.TrafficLightColor current = simulator.getCurrentColor();
            System.out.println(current);

            Thread.sleep(500);
            simulator.changeColor(current);
        }
    }
}
