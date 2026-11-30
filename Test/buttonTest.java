import button.ButtonDevice;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class buttonTest {


    @Test
    public void testThatButtonstartsOff() {
        ButtonDevice device = new ButtonDevice();
        assertEquals("OFF", device.getState());
    }

    @Test
    public void testThatFirstPressStartAtOn(){
        ButtonDevice device = new ButtonDevice();
        device.press();
        assertEquals("ON", device.getState());

    }

    @Test
    public void testThatSecondPressGoesToAutoOn(){
        ButtonDevice device = new ButtonDevice();
        device.press();
        device.press();
        assertEquals("ON_AUTO", device.getState());

    }
    @Test
    public void testThatThirdPressGoesToAutoOff() {
        ButtonDevice device = new ButtonDevice();
        device.press();
        device.press();
        device.press();
        assertEquals("OFF_AUTO", device.getState());
    }

    @Test
    public void testThatFourthPressGoesBackToOff(){
        ButtonDevice device = new ButtonDevice();
        for(int index = 0; index < 4; index++) device.press();
        assertEquals("OFF",device.getState());
    }

    @Test
    public void testThatFifthPressGoesBackToOn(){
        ButtonDevice device = new ButtonDevice();
        for(int index = 0; index < 5; index++) device.press();
        assertEquals("ON",device.getState());
    }

}