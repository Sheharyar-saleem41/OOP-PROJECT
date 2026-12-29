/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

import java.util.ArrayList;

// BOUNDED GENERICS: only Number types
public class StatisticsCalculator<T extends Number> {

    public double total(ArrayList<T> values) {
        double sum = 0;
        for (T value : values) {
            sum += value.doubleValue();
        }
        return sum;
    }

    public double average(ArrayList<T> values) {
        return values.isEmpty() ? 0 : total(values) / values.size();
    }

    public Pair<String, Double> highest(ArrayList<Pair<String, T>> data) {
        Pair<String, Double> best = null;
        for (Pair<String, T> item : data) {
            double value = item.getValue().doubleValue();
            if (best == null || value > best.getValue()) {
                best = new Pair<>(item.getKey(), value);
            }
        }
        return best;
    }
}
