package com.novinitygames.tether.data;

import java.util.ArrayList;
import java.util.HashMap;

public class TetherDataConfig {
    public boolean hasBegun = false;
    public ArrayList<String> initializedPlayers = new ArrayList<>();
    public HashMap<String, String> tethers = new HashMap<>();

    public ArrayList<String> tetherIndicatorDisabled = new ArrayList<>();
    public ArrayList<String> hasSeenTetherPicker = new ArrayList<>();
}
