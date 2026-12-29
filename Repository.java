/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

import java.util.ArrayList;

// GENERIC CLASS with a bounded type
public class Repository<T extends Searchable> {
    // ARRAYLIST
    private ArrayList<T> items = new ArrayList<>();

    public boolean add(T item) {
        if (items.contains(item)) {
            return false;
        }
        items.add(item);
        return true;
    }

    public boolean remove(T item) {
        return items.remove(item);
    }

    public ArrayList<T> search(String keyword) {
        ArrayList<T> found = new ArrayList<>();
        for (T item : items) {
            if (item.matches(keyword)) {
                found.add(item);
            }
        }
        return found;
    }

    public ArrayList<T> getAll() {
        return new ArrayList<>(items);
    }

    public void setAll(ArrayList<T> newItems) {
        items = new ArrayList<>(newItems);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
