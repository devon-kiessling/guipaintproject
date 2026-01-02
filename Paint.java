//Devon Kiessling, Kaleb Hutchins, Alec Shoemaker, Josiah Bowers 4/5/2025
//GUI Project (Paint) 
//We did not copy code from other people or sources other than our CIS-172 textbook. We did not use any AI software to help write code.”

import java.awt.*;
import javax.swing.*;




public class Paint extends JFrame{
    public static void main(String[] args){
        new Paint();
    }    

    private JPanel modificationPanel;
    private ColorPanel colors;
    private AdjustSavePanel saverAdjuster;
    private FunctionPanel functions;
    private CanvasPanel canvasPanel;
    
//constructor
    public Paint(){
        super("Paint");
        buildFrame();
        setLayout(new BorderLayout());
        final int WINDOW_HEIGHT = 900;
        final int WINDOW_WIDTH = 1600;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setLayout(new BorderLayout());
        add(canvasPanel, BorderLayout.CENTER);
        add(modificationPanel, BorderLayout.NORTH);
        setVisible(true);

    }
    //builds the layout of the frame
    public void buildFrame(){
        modificationPanel = new JPanel();
        functions = new FunctionPanel();
        colors = new ColorPanel();
        saverAdjuster = new AdjustSavePanel();
        canvasPanel = new CanvasPanel(functions, saverAdjuster, colors);
        saverAdjuster = new AdjustSavePanel(canvasPanel);  //had to instanstiate this twice in order for the save function to work.
        canvasPanel.setSavePanel(saverAdjuster);
        modificationPanel.setLayout(new GridLayout(0,3));
        modificationPanel.add(functions);
        modificationPanel.add(saverAdjuster);
        modificationPanel.add(colors);
        
    }
    
    
}
