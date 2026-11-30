package button;

public class ButtonDevice {

    private enum STATES {
        OFF,
        ON,
        ON_AUTO,
        OFF_AUTO
    }

    private int index = 0;

    public String getState() {
        return STATES.values()[index].toString();
    }

    public void press() {
        index = (index + 1) % STATES.values().length;
    }
}
