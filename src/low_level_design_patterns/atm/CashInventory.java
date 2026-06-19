package low_level_design_patterns.atm;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class CashInventory {

    private TreeMap<Integer, Integer> notes;

    public CashInventory() {
        notes = new TreeMap<>(
                Collections.reverseOrder());
        // Initial cash load
        notes.put(500, 10);  // ₹5000
        notes.put(200, 10);  // ₹2000
        notes.put(100, 10);  // ₹1000
    }

    public Map<Integer, Integer> dispense(double amount) {
        Map<Integer, Integer> dispensed = new LinkedHashMap<>();
        int remaining = (int) amount;

        for (Map.Entry<Integer, Integer> entry
                : notes.entrySet()) {

            int denom = entry.getKey();
            int count = entry.getValue();
            int use = Math.min(count, remaining/denom);

            if (use > 0) {
                dispensed.put(denom, use);
                notes.put(denom, count - use);
                remaining -= use * denom;
            }
            if (remaining == 0) break;
        }
        return dispensed;
    }

    public boolean canDispense(double amount) {
        int remaining = (int) amount;
        for (Map.Entry<Integer, Integer> entry
                : notes.entrySet()) {
            int use = Math.min(
                    entry.getValue(),
                    remaining / entry.getKey());
            remaining -= use * entry.getKey();
        }
        return remaining == 0;
    }

    public void addCash(int denomination,
                        int count) {
        notes.merge(denomination, count,
                Integer::sum);
    }

    public int getTotalCash() {
        return notes.entrySet().stream()
                .mapToInt(e -> e.getKey() * e.getValue())
                .sum();
    }

}
