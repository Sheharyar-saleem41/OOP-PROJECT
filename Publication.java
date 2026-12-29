/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

import java.io.Serializable;

// MULTIPLE INTERFACES
public class Publication
        implements Searchable, Comparable<Publication>, Serializable {

    private static final long serialVersionUID = 1L;

    private String title;
    private String author;
    private int year;

    public Publication(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String getReportLine() {
        return title + " | " + author + " | " + year;
    }

    @Override
    public boolean matches(String keyword) {
        return getReportLine().toLowerCase()
                .contains(keyword.toLowerCase());
    }

    // Newest publication comes first
    @Override
    public int compareTo(Publication other) {
        return Integer.compare(other.year, year);
    }

    // METHOD OVERRIDING
    @Override
    public boolean equals(Object other) {
        return other instanceof Publication
                && title.equalsIgnoreCase(((Publication) other).title);
    }

    @Override
    public int hashCode() {
        return title.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return getReportLine();
    }
}
