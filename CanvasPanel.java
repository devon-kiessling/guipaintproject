import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.geom.*;
import java.util.*;
import javax.swing.*;
import javax.swing.event.MouseInputAdapter;


public class CanvasPanel extends JPanel {
    private AdjustSavePanel saverAdjuster;
    private FunctionPanel functions;
    private ColorPanel colors;

    private int x, y, currentX, currentY;
    private boolean dragging = false;
    private String currentTool = null;
    private ArrayList<Point> currentStroke = new ArrayList<>();

    // List of all drawn elements
    private ArrayList<Drawable> drawables = new ArrayList<>();

    public CanvasPanel(FunctionPanel functions, AdjustSavePanel saverAdjuster, ColorPanel colors) {
        this.functions = functions;
        this.saverAdjuster = saverAdjuster;
        this.colors = colors;

        addMouseListener(new MouseInputAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                x = e.getX();
                y = e.getY();
                currentX = x;
                currentY = y;
                dragging = true;
                currentTool = functions.getSelectedTool().toString();
                if (currentTool.equals("PENCIL")) {
                    currentStroke.clear();
                    currentStroke.add(new Point(x, y));
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                dragging = false;
                int x2 = e.getX();
                int y2 = e.getY();
                addDrawable(x, y, x2, y2);
                repaint();
            }
        });

        addMouseMotionListener(new MouseInputAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                currentX = e.getX();
                currentY = e.getY();
                if (currentTool.equals("PENCIL")) {
                    currentStroke.add(new Point(currentX, currentY));
                }
                repaint();
            }
        });
    }
    public void setSavePanel(AdjustSavePanel saverAdjuster){
        this.saverAdjuster = saverAdjuster;
    }
    private void addDrawable(int x1, int y1, int x2, int y2) {
        Color color = colors.currentColor();
        int thickness = saverAdjuster.getThickness();

        switch (currentTool) {
            case "CIRCLE": {
                int startX = Math.min(x1, x2);
                int startY = Math.min(y1, y2);
                int width = Math.abs(x2 - x1);
                int height = Math.abs(y2 - y1);
                Shape shape = new Ellipse2D.Double(startX, startY, width, height);
                drawables.add(new Drawable(Drawable.Type.CIRCLE, shape, color, 0));
                break;
            }
            case "SQUARE": {
                int startX = Math.min(x1, x2);
                int startY = Math.min(y1, y2);
                int width = Math.abs(x2 - x1);
                int height = Math.abs(y2 - y1);
                Shape shape = new Rectangle(startX, startY, width, height);
                drawables.add(new Drawable(Drawable.Type.SQUARE, shape, color, 0));
                break;
            }
            case "LINE": {
                Shape shape = new Line2D.Double(x1, y1, x2, y2);
                drawables.add(new Drawable(Drawable.Type.LINE, shape, color, thickness));
                break;
            }
            case "TRIANGLE": {
                int[] xPoints = {x1, x2, (x1 + x2) / 2};
                int[] yPoints = {y1, y1, y2};
                Shape shape = new Polygon(xPoints, yPoints, 3);
                drawables.add(new Drawable(Drawable.Type.TRIANGLE, shape, color, 0));
                break;
            }
            case "PENCIL": {
                drawables.add(new Drawable(new ArrayList<>(currentStroke), color, thickness));
                break;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        for (Drawable d : drawables) {
            g2.setColor(d.color);
            g2.setStroke(new BasicStroke(d.thickness));
            switch (d.type) {
                case PENCIL:
                    for (int i = 1; i < d.pencilPoints.size(); i++) {
                        Point p1 = d.pencilPoints.get(i - 1);
                        Point p2 = d.pencilPoints.get(i);
                        g2.drawLine(p1.x, p1.y, p2.x, p2.y);
                    }
                    break;
                case LINE:
                    g2.draw(d.shape);
                    break;
                default:
                    g2.fill(d.shape);
                    break;
            }
        }

        if (dragging && currentTool != null) {
            g2.setColor(colors.currentColor());
            g2.setStroke(new BasicStroke(saverAdjuster.getThickness()));
            int xDrag = Math.min(x, currentX);
            int yDrag = Math.min(y, currentY);
            int width = Math.abs(currentX - x);
            int height = Math.abs(currentY - y);

            switch (currentTool) {
                case "CIRCLE":
                    g2.fill(new Ellipse2D.Double(xDrag, yDrag, width, height));
                    break;
                case "SQUARE":
                    g2.fill(new Rectangle(xDrag, yDrag, width, height));
                    break;
                case "LINE":
                    g2.drawLine(x, y, currentX, currentY);
                    break;
                case "TRIANGLE": {
                    int[] xPoints = {x, currentX, (x + currentX) / 2};
                    int[] yPoints = {y, y, currentY};
                    g2.fillPolygon(xPoints, yPoints, 3);
                    break;
                }
                case "PENCIL": {
                    for (int i = 1; i < currentStroke.size(); i++) {
                        Point p1 = currentStroke.get(i - 1);
                        Point p2 = currentStroke.get(i);
                        g2.drawLine(p1.x, p1.y, p2.x, p2.y);
                    }
                    break;
                }
            }
        }
    }

    // Inner class to represent any drawable object (shape or pencil)
    private static class Drawable {
        enum Type { CIRCLE, SQUARE, LINE, TRIANGLE, PENCIL }

        Type type;
        Shape shape;
        Color color;
        int thickness;
        ArrayList<Point> pencilPoints; // only for pencil

        Drawable(Type type, Shape shape, Color color, int thickness) {
            this.type = type;
            this.shape = shape;
            this.color = color;
            this.thickness = thickness;
        }

        Drawable(ArrayList<Point> pencilPoints, Color color, int thickness) {
            this.type = Type.PENCIL;
            this.pencilPoints = pencilPoints;
            this.color = color;
            this.thickness = thickness;
        }
    }
}