package com.java.razzie.util;

/** dev util, silly */
public class DevUtil {
    /**
     * Used for getting the number of ticks you want without having to do the math on the fly while programming.
     * @param sec Number of seconds to be converted, as a double, allowing for finer declarations of time.
     * @return The value of seconds in Minecraft game-ticks.
     */
    public static double secondsToTicks(double sec) {
        return sec * 20; //20 game-ticks per second
    }


}
