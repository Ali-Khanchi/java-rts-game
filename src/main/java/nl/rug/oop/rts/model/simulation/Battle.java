package nl.rug.oop.rts.model.simulation;

import nl.rug.oop.rts.controller.ArmyHolder;
import nl.rug.oop.rts.model.military.Army;

import java.util.*;

/**
 * Class that handles the battle between armies.
 */
public class Battle {

    /**
     * Checks if a battle is needed.
     * @param armies list of armies.
     * @return true if battle is needed, false otherwise.
     */
    public boolean battleNeeded(ArrayList<Army> armies) {

        if (armies.size() > 1) {
            int team1 = armies.get(0).getTeamNo();
            for (Army army : armies) {
                if (army.getTeamNo() != team1) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Starts a battle between armies.
     * @param armyHolder armyHolder that holds the armies.
     * @return true if an army is defeated, false otherwise.
     */

    public boolean startBattle(ArmyHolder armyHolder) {
        ArrayList<Army> armies = armyHolder.getArmies();
        if (battleNeeded(armies)) {
            Map<Integer, Integer> powers = new HashMap<>();
            for (Army army : armies) {
                int power;
                power = powers.getOrDefault(army.getTeamNo(), 0);
                powers.put(army.getTeamNo(), power + army.armyPower());
            }

            Map.Entry<Integer, Integer> teamWinner = Collections.max(powers.entrySet(), Map.Entry.comparingByValue());
            int teamWinnerNo = teamWinner.getKey();
            double powerPercentage = teamWinner.getValue();
            powers.remove(teamWinnerNo);

            Map.Entry<Integer, Integer> runnerUp = Collections.max(powers.entrySet(),
                Map.Entry.comparingByValue());
            //gets fraction of power difference between winner and runner-up.
            powerPercentage = runnerUp.getValue()/powerPercentage;

            ArrayList<Army> remainingArmies = new ArrayList<>();
            for (Army army : armies) {
                if (army.getTeamNo() == teamWinnerNo) {
                    army.armyDamaged(powerPercentage);
                    remainingArmies.add(army);
                }
            }
            armyHolder.setArmies(remainingArmies);
            return true;
        }
        return false;
    }
}
