package datastructure;

import Interface.Device;

public class SmallDevice extends Device {

    private int state = 0;

    private String[] states = {"OFF", "ON"};
    private Object[] States;

    @Override
    public void pressButton() {

        state = 1 - state;

        System.out.println(states[state]);
    }

    public Object getState() {


        return States[state];

    }

}
