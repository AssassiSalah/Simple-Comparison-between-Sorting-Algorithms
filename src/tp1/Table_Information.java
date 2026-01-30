package tp1;

import java.awt.Color;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class Table_Information {

    private String nameAlgo;
    private String type;
    private long[] times;
    private long[] memoryTaken;
    private Color color;

    public Table_Information(String nameAlgo, String type, long[] times, long[] memoryTaken, Color color) {
        this.nameAlgo = nameAlgo;
        this.type = type;
        this.times = times;
        this.memoryTaken = memoryTaken;
        this.color = color;
    }

    // Getters and Setters
    public long[] getTimes() { return times; }
    public void setTimes(long[] times) { this.times = times; }
    
    public long[] getMemoryTaken() { return memoryTaken; }
    public void setMemoryTaken(long[] memoryTaken) { this.memoryTaken = memoryTaken; }
    
    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }

    public String getNameAlgo() { return nameAlgo; }
    public void setNameAlgo(String nameAlgo) { this.nameAlgo = nameAlgo; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    // ✅ Display Times and Memory
    public void display_Times() {
        if (times == null || times.length == 0) {
            System.out.println("Times array is empty.");
            return;
        }
        System.out.println(nameAlgo + " " + type + " (Times in ns): " + Arrays.toString(times));
    }

    public void display_Memory() {
        if (memoryTaken == null || memoryTaken.length == 0) {
            System.out.println("Memory array is empty.");
            return;
        }
        System.out.println(nameAlgo + " " + type + " (Memory in bytes): " + Arrays.toString(memoryTaken));
    }

    // ✅ Save Times and Memory to a File
    public void save_TimesAndMemory(String filename) {
        if (times == null || times.length == 0 || memoryTaken == null || memoryTaken.length == 0) {
            System.out.println("Times or Memory array is empty. No data to save.");
            return;
        }

        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(nameAlgo + " " + type + "\n");
            writer.write("Times (ns): " + Arrays.toString(times) + "\n");
            writer.write("Memory (bytes): " + Arrays.toString(memoryTaken) + "\n");

            System.out.println("Data saved successfully to " + filename);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}
