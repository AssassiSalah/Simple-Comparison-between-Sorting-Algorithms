package tp1;

import javax.swing.JPanel;
import javax.swing.plaf.FontUIResource;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SuppressWarnings("serial")
public class CurveDrawer extends JPanel {
	//private final int BORDER_UP = 50; // the limit of the drawing graph
	//private final int BORDER_DOWN = 50; // the limit of the drawing graph
	//private final int BORDER_RIGHT = 50; // the limit of the drawing graph
	private final int BORDER_LEFT = 100; // the limit of the drawing graph
	private final int BORDER = 50; // the limit of the drawing graph
	private final int STEP = 50;
	private final int FONT_SIZE = 16;

    private int[] x;
    private List<Table_Information> y;
    private final int width;
    private final int height;
    
    // Ideal number of steps
	private int nb_Divisions_X;
	private int nb_Divisions_Y;
	
	private int step_X;
	private int step_Y;
	
    public CurveDrawer(int[] x, List<Table_Information> y, int width, int height) {
        this.x = x;
        this.y = new ArrayList<Table_Information>(y);
        
        this.width = width - BORDER * 2;
        this.height = height - BORDER;
        System.out.println(width + " " + this.width);
        this.nb_Divisions_X = this.width / STEP - 1;
        this.nb_Divisions_Y = (height - BORDER * 2) / STEP - 1;
        
        System.out.println("parts of X : " + nb_Divisions_X);
        System.out.println("parts of Y : " + nb_Divisions_Y);
        
        this.step_X = determineStepSize(x, nb_Divisions_X);
        this.step_Y = determineStepSize(y, nb_Divisions_Y);
        
        System.out.println(step_X);
        System.out.println(step_Y);
    }
    
    public int determineStepSize(int[] x, int idealSteps) {
        if (x.length < 2) 
        	return 1; // Default step if not enough data

        int minY = Arrays.stream(x).min().orElse(0);
        int maxY = Arrays.stream(x).max().orElse(100);
        int range = maxY - minY;

        if (range == 0) 
        	return 1; // Avoid division by zero

        // Compute raw step size
        double rawStep = (double) range / idealSteps;

        // Round to a "nice" value (1, 2, 5, 10, 20, 50, etc.)
        int magnitude = (int) Math.pow(10, (int) Math.log10(rawStep));
        int[] niceValues = {1, 2, 5, 10};

        int bestStep = magnitude;
        for (int n : niceValues) {
            int candidate = n * magnitude;
            if (candidate >= rawStep) {
                bestStep = candidate;
                break;
            }
        }

        return bestStep;
    }

    public int determineStepSize(List<Table_Information> tables, int idealSteps) {
        if (tables == null || tables.isEmpty()) {
            return 1; // Default step if no table data
        }

        long globalMin = Long.MAX_VALUE;
        long globalMax = Long.MIN_VALUE;
        boolean hasData = false;

        // Compute global min and max efficiently
        for (Table_Information table : tables) {
            long[] values = table.getTimes();
            if (values != null && values.length > 0) {
                hasData = true;
                for (long value : values) {
                    globalMin = Math.min(globalMin, value);
                    globalMax = Math.max(globalMax, value);
                }
            }
        }

        if (!hasData || globalMax == globalMin) {
            return 1; // Not enough data or no variation
        }

        long range = globalMax - globalMin;
        double rawStep = (double) range / idealSteps;

        // Ensure rawStep is at least 1
        rawStep = Math.max(rawStep, 1);

        // Determine magnitude of rawStep
        double magnitudePower = Math.floor(Math.log10(rawStep));
        int magnitude = (int) Math.max(1, Math.pow(10, magnitudePower)); // Ensure at least 1

        // "Nice" rounding values
        int[] niceValues = {1, 2, 3, 4, 5, 10};
        int bestStep = magnitude;
        
        /*
        double minDiff = Double.MAX_VALUE;
        for (int nb : niceValues) {
            int candidate = nb * magnitude;
            double diff = Math.abs(candidate - rawStep);
            if (diff < minDiff) {
                minDiff = diff;
                bestStep = candidate;
            }
        }
        */

        for (int nb : niceValues) {
            int selected = nb * magnitude;
            if (selected >= rawStep) {
                bestStep = selected;
                break;
            }
        }

        return bestStep; // Step size is at least 1
    }


    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 1) Draw a light-gray grid with 10-pixel squares
        drawGrid(g2);

     	// 2) Write label Names
        // Use a mono_spaced font so each character has the same size
        g2.setFont(new FontUIResource("Monospaced", Font.PLAIN, FONT_SIZE));
        g2.setColor(Color.BLACK);
        g2.drawString("Size", width - BORDER / 2, height - BORDER + 5);
        g2.drawString("    nano seconds", BORDER / 2, BORDER / 2);

        // 3) Add numbers to axes
        g2.drawString("0", BORDER / 2, height - BORDER / 2); // Write 0
        drawXAxe(g2, BORDER, width - BORDER);
        drawYAxe(g2, BORDER, height - BORDER);
        
        // 4) Draw the curve, flipping Y to match mathematical orientation
        drawCurve(g2, Color.RED, 2);  
    }

	private void drawGrid(Graphics2D g2) {
        g2.setStroke(new BasicStroke(1));
        
		int spacing = STEP / 5;
		
        // vertical Y
        int i = 0;
        for (int gridX = BORDER_LEFT; gridX <= width - BORDER; gridX += spacing) {
        	g2.setColor(i++ % (spacing / 2) == 0 ? Color.BLACK : Color.LIGHT_GRAY);
            g2.drawLine(gridX, BORDER, gridX, height - BORDER);
        }
        
        //Horizontal X
        i = 0;
        for (int gridY = BORDER; gridY <= height - BORDER; gridY += spacing) {
        	g2.setColor(i++ % (spacing / 2) == 0 ? Color.BLACK : Color.LIGHT_GRAY);
            g2.drawLine(BORDER_LEFT, gridY, width - BORDER, gridY);
        }

	}

	private void drawXAxe(Graphics2D g2, int start, int end) {
        // X-axis
       // g2.drawLine(BORDER, height - BORDER, width - BORDER, height - BORDER);
		for (int i = 1; i <= nb_Divisions_X - 2; i++)
            g2.drawString(String.format("%4d", i * step_X), i * STEP + BORDER_LEFT - 30, height - (BORDER / 2));
	}
	
	private void drawYAxe(Graphics2D g2, int start, int end) {
        // Y-axis
       // g2.drawLine(BORDER, BORDER, BORDER, height - BORDER);
		for (int i = 1; i <= nb_Divisions_Y; i++) {
            g2.drawString(String.format("%5d", i * step_Y), 0, height - STEP * i - BORDER + 3);
        	//g2.drawLine(-10, END_DRAWING_Y - i - START_DRAWING_Y - 10, 10, END_DRAWING_Y - i - START_DRAWING_Y + 10);
		}
	}
	
	private void drawCurve(Graphics2D g2, Color color, int size) {
		for(Table_Information t : y) {
	        if (x.length > 0) {
	        	//System.out.println(" " + t.getNameAlgo());
	            Path2D path = new Path2D.Double();
	            path.moveTo(BORDER_LEFT, height - BORDER);
	            for (int i = 0; i < x.length; i++)
	            	path.lineTo(BORDER_LEFT + (((float)x[i] / step_X) * STEP) 
	            			, height - BORDER - (((float)t.getTimes()[i] / step_Y) * STEP));
	            
	            g2.setColor(t.getColor());
	            g2.setStroke(new BasicStroke(size));
	            g2.draw(path);
	        }
	        //t.display_Y();
		}
		//System.out.println();
	}
	
	// Method to update the curve's data
    public void updateCurve(List<Table_Information> y) {
        this.y = new ArrayList<Table_Information>(y);
        this.step_Y = determineStepSize(y, nb_Divisions_Y);

        repaint(); // Request a redraw of the panel
    }

	public void add_Y(Table_Information table_Information) {
		y.add(table_Information);
        repaint(); // Request a redraw of the panel
	}
}
