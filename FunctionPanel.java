import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class FunctionPanel extends JPanel implements ActionListener {
    // creates and adds components to a Panel called funtionPanel
    // handles buttons for tool selection as well as a label to display the current tool selected
    //holds enums for tool selection reference elswhere
    
    JButton circleButton, squareButton, triangleButton, lineButton, pencilButton;
    JLabel selectionLabel;

    enum Tool {CIRCLE, SQUARE, TRIANGLE, LINE, PENCIL}; //to use for tracking the current tool

    private Tool currentTool;//holds tool state

    public FunctionPanel() {
        
        //creates and shows the frame, panel and buttons
        setBackground(Color.GRAY);
        setLayout(new GridLayout(3, 2, 5, 5));

        Font panelFont = new Font(Font.SANS_SERIF, Font.PLAIN, 20);


        circleButton = new JButton("●");//we figured out that unicode was better than image icons
        circleButton.setVerticalAlignment(SwingConstants.CENTER);
        circleButton.setFont(panelFont);

        squareButton = new JButton("■");
        squareButton.setVerticalAlignment(SwingConstants.CENTER);
        squareButton.setFont(panelFont);

        triangleButton = new JButton("▲");
        triangleButton.setVerticalAlignment(SwingConstants.CENTER);
        triangleButton.setFont(panelFont);

        lineButton = new JButton("—");
        lineButton.setVerticalAlignment(SwingConstants.CENTER);
        lineButton.setFont(panelFont);
        
        pencilButton = new JButton("✎"); 
        pencilButton.setVerticalAlignment(SwingConstants.CENTER);
        pencilButton.setFont(panelFont);

        selectionLabel = new JLabel("Nothing Selected");
        selectionLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        selectionLabel.setFont(panelFont);

        this.add(circleButton);
        this.add(squareButton);
        this.add(triangleButton);
        this.add(lineButton);
        this.add(pencilButton);
        this.add(selectionLabel);


        circleButton.addActionListener(this);
        squareButton.addActionListener(this);
        triangleButton.addActionListener(this);
        lineButton.addActionListener(this);
        pencilButton.addActionListener(this);
        
    }
    
    public void actionPerformed(ActionEvent e) {
        
        //listeners for buttons 
        if (e.getSource() == circleButton) {

            currentTool = Tool.CIRCLE;
            selectionLabel.setText("Circle Selected");

        } else if (e.getSource() == squareButton) {

            currentTool = Tool.SQUARE;
            selectionLabel.setText("Square Selected");

        } else if (e.getSource() == triangleButton) {

            currentTool = Tool.TRIANGLE;
            selectionLabel.setText("Triangle Selected");

        } else if (e.getSource() == lineButton) {

            currentTool = Tool.LINE;
            selectionLabel.setText("Line Selected");

        } else if (e.getSource() == pencilButton) {

            currentTool = Tool.PENCIL;            
            selectionLabel.setText("Pencil Selected");
        }
        
    }
    public Tool getSelectedTool() {

        //return selected tool
        return currentTool;
    }
    

}
