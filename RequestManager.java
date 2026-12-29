/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

import java.util.ArrayList;

public class RequestManager {
    // POLYMORPHISM: parent type array holds all request types
    private FacultyRequest[] requests;
    private int count;

    public RequestManager() {
        requests = new FacultyRequest[100];
        count = 0;
    }

    public void addRequest(FacultyRequest request) {
        if (count < requests.length) {
            requests[count] = request;
            count++;
            System.out.println("Request submitted successfully.");
        } else {
            System.out.println("Request storage is full.");
        }
    }

    public void displayAllRequests() {
        if (count == 0) {
            System.out.println("No requests available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            requests[i].displayRequest();
            System.out.println("----------------");
        }
    }

    public void processRequest(int index, boolean approved) {
        if (index >= 0 && index < count) {
            // POLYMORPHIC CALL: the child version runs
            requests[index].processRequest(approved);
            System.out.println("Request status updated.");
        } else {
            System.out.println("Invalid request number.");
        }
    }

    public FacultyRequest getRequest(int index) {
        return requests[index];
    }

    public boolean isFull() {
        return count >= requests.length;
    }

    // ARRAYLIST with generics
    public ArrayList<FacultyRequest> toList() {
        ArrayList<FacultyRequest> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(requests[i]);
        }
        return list;
    }

    public void load(ArrayList<FacultyRequest> list) {
        count = 0;
        for (FacultyRequest r : list) {
            if (!isFull()) {
                requests[count++] = r;
            }
        }
    }

    public int getCount() {
        return count;
    }
}