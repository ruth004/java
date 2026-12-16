package Interface;

public class Device {
    public void pressButton() {
        class SmallDevice {

            private int state = 0;
            private String[] states = {"OFF", "ON"};

            public void pressButton() {
                state = 1 - state;
                System.out.println(states[state]);
            }
        }
    }
}
