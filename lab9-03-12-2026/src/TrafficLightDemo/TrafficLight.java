package TrafficLightDemo;

public class TrafficLight {

    enum TrafficLightColor {
        RED,
        YELLOW,
        GREEN
    }

    static class TrafficLightSimulation {
        private TrafficLightColor currentColor;

        public TrafficLightSimulation(TrafficLightColor initialColor) {
            this.currentColor = initialColor;
        }

        public TrafficLightColor getCurrentColor() {
            return currentColor;
        }

        public void changeColor(TrafficLightColor color) {
            switch (color) {
                case RED:
                    currentColor = TrafficLightColor.GREEN;
                    break;
                case GREEN:
                    currentColor = TrafficLightColor.YELLOW;
                    break;
                case YELLOW:
                    currentColor = TrafficLightColor.RED;
                    break;
            }
        }

        @Override
        public String toString() {
            return "Current traffic light is: " + currentColor;
        }
    }
}
