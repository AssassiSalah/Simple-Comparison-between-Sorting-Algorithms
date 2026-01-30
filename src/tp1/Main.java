package tp1;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class Main {

    private static JLabel typeLabel = new JLabel("", SwingConstants.CENTER);
    private static JPanel rightPanel = new JPanel(); 
    private static JPanel legendPanel = new JPanel();

    private static void initialFrame(int width, int height) {
        JFrame frame = new JFrame("Graph Drawer");
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(width, height);
        frame.setLocationRelativeTo(null);

        // 1) Title in the NORTH
        JPanel northLabel = new JPanel();
        JLabel titleLabel = new JLabel("Comparison Between Sorting Algorithms", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        northLabel.add(titleLabel);

        // Type label to show current mode (Sorted, Random, or Reversed)
        typeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        northLabel.add(typeLabel);
        frame.add(northLabel, BorderLayout.NORTH);

        // 2) Setup the graph with initial data
        int[] xPoints = {10, 100, 1_000, 10_000};
        List<Table_Information> yList = sortWithType(xPoints, "Sorted");

        CurveDrawer graphPanel = new CurveDrawer(xPoints, yList, width - 100, height);
        frame.add(graphPanel, BorderLayout.CENTER);

        // 3) Create the right panel that will hold both the legend and the buttons
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        // Legend panel (with algorithm color boxes and names)
        legendPanel = getLegendPanel(yList);  // Use the method below
        rightPanel.add(legendPanel);

        // Add some vertical spacing between legend and buttons
        //rightPanel.add(Box.createVerticalStrut(1));

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        JButton sortedButton = new JButton("Sorted");
        JButton randomButton = new JButton("Random");
        JButton reversedButton = new JButton("Reversed");
        JButton selectionButton = new JButton("Selection Sort");
        JButton mergeButton = new JButton("Merge Sort");
        JButton quickButton = new JButton("Quick Sort");
        JButton heapButton = new JButton("Heap Sort");

        // Button ActionListeners
        sortedButton.addActionListener(e -> {
            List<Table_Information> data = sortWithType(xPoints, "Sorted");
            graphPanel.updateCurve(data);
            updateLegend(data);
              
            //for(Table_Information table : data)
            //    table.save_TimesAndMemory("Sorted " + table.getNameAlgo() + ".txt");
                 
        });

        randomButton.addActionListener(e -> {
            List<Table_Information> data = sortWithType(xPoints, "Random");
            graphPanel.updateCurve(data);
            updateLegend(data);
             
            //for(Table_Information table : data)
            //    table.save_TimesAndMemory("Random " + table.getNameAlgo() + ".txt");
                 
        });

        reversedButton.addActionListener(e -> {
            List<Table_Information> data = sortWithType(xPoints, "Reversed");
            graphPanel.updateCurve(data);
            updateLegend(data);
             
            //for(Table_Information table : data)
            //    table.save_TimesAndMemory("Reversed " + table.getNameAlgo() + ".txt");
                 
        });

        selectionButton.addActionListener(e -> {
            List<Table_Information> data = sortWithAlgoNames(xPoints, "Selection Sort");
            graphPanel.updateCurve(data);
            updateLegend(data);
             
            //for(Table_Information table : data)
            //    table.save_TimesAndMemory("Selection Sort " + table.getType() + ".txt");
                 
        });

        mergeButton.addActionListener(e -> {
            List<Table_Information> data = sortWithAlgoNames(xPoints, "Merge Sort");
            graphPanel.updateCurve(data);
            updateLegend(data);
             
            //for(Table_Information table : data)
            //    table.save_TimesAndMemory("Merge Sort " + table.getType() + ".txt");
                 
        });

        quickButton.addActionListener(e -> {
            List<Table_Information> data = sortWithAlgoNames(xPoints, "Quicksort");
            graphPanel.updateCurve(data);
            updateLegend(data);
             
            //for(Table_Information table : data)
            //    table.save_TimesAndMemory("Quicksort " + table.getType() + ".txt");
             
        });

        heapButton.addActionListener(e -> {
            List<Table_Information> data = sortWithAlgoNames(xPoints, "Heap Sort");
            graphPanel.updateCurve(data);
            updateLegend(data);
              
            //for(Table_Information table : data)
            //    table.save_TimesAndMemory("Heap Sort " + table.getType() + ".txt");
             
        });

        // Add buttons to the button panel with spacing
        buttonPanel.add(sortedButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(randomButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(reversedButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(selectionButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(mergeButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(quickButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(heapButton);

        // Add the button panel to the rightPanel
        rightPanel.add(buttonPanel);

        // Add the rightPanel to the frame on the EAST side
        frame.add(rightPanel, BorderLayout.EAST);

        frame.setVisible(true);
    }

     // Removes the old legendPanel and replaces it with a fresh one.  
    private static void updateLegend(List<Table_Information> yList) {
        // Remove old legend
        rightPanel.remove(legendPanel);

        // Create new legend panel
        legendPanel = getLegendPanel(yList);

        // Add it at index 0 so it stays at the top
        rightPanel.add(legendPanel, 0);

        // Refresh the UI
        rightPanel.revalidate();
        rightPanel.repaint();
    }

    private static ArrayList<Table_Information> sortWithType(int[] xPoints, String type) {
    typeLabel.setText("(" + type + ")");
    ArrayList<Table_Information> yList = new ArrayList<>();
    String[] nameAlgos = {"Selection Sort", "Merge Sort", "Quicksort", "Heap Sort"};
    Color[] colors = {Color.RED, Color.BLUE, Color.YELLOW, Color.GREEN};

    if ("Random".equalsIgnoreCase(type)) {
        // Pre-generate one random array per size.
        int[][] randomArrays = new int[xPoints.length][];
        for (int j = 0; j < xPoints.length; j++) 
            randomArrays[j] = SortingAlgorithms.generateData(xPoints[j], type);

        // For each algorithm, make a copy of the same random arrays to ensure fairness.
        for (int i = 0; i < nameAlgos.length; i++) {
            Map<Integer, long[]> results = SortingAlgorithms.startSorting(nameAlgos[i], randomArrays, xPoints.length);

            long[] times = results.values().stream().mapToLong(arr -> arr[0]).toArray(); // Extract times
            long[] memory = results.values().stream().mapToLong(arr -> arr[1]).toArray(); // Extract memory

            yList.add(new Table_Information(nameAlgos[i], type, times, memory, colors[i]));
        }
    } else {
        for (int i = 0; i < nameAlgos.length; i++) {
            Map<Integer, long[]> results = SortingAlgorithms.startSorting(nameAlgos[i], type, xPoints);

            long[] times = results.values().stream().mapToLong(arr -> arr[0]).toArray();
            long[] memory = results.values().stream().mapToLong(arr -> arr[1]).toArray();

            yList.add(new Table_Information(nameAlgos[i], type, times, memory, colors[i]));
        }
    }

    return yList;
}

private static ArrayList<Table_Information> sortWithAlgoNames(int[] sizes, String algoName) {
    typeLabel.setText("(" + algoName + ")");
    ArrayList<Table_Information> yList = new ArrayList<>();
    String[] types = {"Sorted", "Reversed", "Random"};
    Color[] colors = {Color.RED, Color.BLUE, Color.GREEN};

    for (int i = 0; i < types.length; i++) {
        Map<Integer, long[]> results = SortingAlgorithms.startSorting(algoName, types[i], sizes);

        long[] times = results.values().stream().mapToLong(arr -> arr[0]).toArray();
        long[] memory = results.values().stream().mapToLong(arr -> arr[1]).toArray();

        yList.add(new Table_Information(algoName, types[i], times, memory, colors[i]));
    }

    return yList;
}


    private static JPanel getLegendPanel(List<Table_Information> yList) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setAlignmentY(Component.TOP_ALIGNMENT);

        for (Table_Information table : yList) {
            JPanel legendItem = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
            legendItem.setAlignmentX(Component.LEFT_ALIGNMENT);

            // Colored square
            JPanel colorBox = new JPanel();
            colorBox.setPreferredSize(new Dimension(15, 15));
            colorBox.setBackground(table.getColor());

            // Algorithm name
            JLabel algoLabel = new JLabel(table.getNameAlgo() + " " + table.getType());

            legendItem.add(colorBox);
            legendItem.add(algoLabel);

            legendItem.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));

            panel.add(legendItem);
        }

        // Glue pushes the items up
        panel.add(Box.createVerticalGlue());
        return panel;
    }

    public static void main(String[] args) {
        int width = 1350;
        int height = 650;
        initialFrame(width, height);
    }
}
