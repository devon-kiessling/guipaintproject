import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
//Color Panel - allows the user to change colors 

public class ColorPanel extends JPanel implements ActionListener {
    private JButton[] colorButtons = new JButton[8];
    private String[] colorLabels = {"", "", "", "", "", "", "", "Choose Color"}; //all the spaces are so that the colored-buttons don't have labels on them
    private Color currentColor = Color.BLACK; //default color for when the program starts

    public ColorPanel(){
        setLayout(new GridLayout(4, 2));
        for (int i = 0; i < colorLabels.length; i++) {
            colorButtons[i] = new JButton(colorLabels[i]); // gives the labels of each button to the respective button
            this.add(colorButtons[i]); //adds the buttons to the panel,
            colorButtons[i].addActionListener(this); //adds the action listener to each button
        }
        //tried to follow ROYGBV, but had no purple, so chose pink instead. didn't give the last button a color because it's the color chooser button
        colorButtons[0].setBackground(Color.RED);
        colorButtons[1].setBackground(Color.ORANGE);
        colorButtons[2].setBackground(Color.YELLOW);
        colorButtons[3].setBackground(Color.GREEN);
        colorButtons[4].setBackground(Color.BLUE);
        colorButtons[5].setBackground(Color.PINK);
        colorButtons[6].setBackground(Color.BLACK);
        
        
    }
    @Override
    public void actionPerformed(ActionEvent e){
        for(int i = 0; i < 8; i++){ 
            if(e.getSource() == colorButtons[7]){
                colorChanger();
                break; //prevents the window from constantly popping up after it is closed
                
            }
            else if(e.getSource() == colorButtons[i]){
                currentColor = colorButtons[i].getBackground(); //gets the color of the button
            }
                

        }
    }
    //allows the other classes to draw the shapes based on the color that is currently selected
    public Color currentColor(){
        return currentColor;
    }
    //provides a window for changing color (JColorChooser)
    private void colorChanger(){
        Color selectedColor;
        selectedColor = JColorChooser.showDialog(null, "Select Color", getBackground());
        currentColor = selectedColor;
    }
}
