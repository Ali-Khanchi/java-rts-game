package nl.rug.oop.rts.controller;

import nl.rug.oop.rts.model.military.Army;

import java.util.ArrayList;

/**
 * Interface for classes that hold armies.
 */
public interface ArmyHolder {
    ArrayList<Army> getArmies();

    void setArmies(ArrayList<Army> armies);
}
