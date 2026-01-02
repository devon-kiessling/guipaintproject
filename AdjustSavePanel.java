import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import java.io.*;
import javax.swing.*;

public class AdjustSavePanel extends JPanel implements ActionListener {
    
    private JSlider slider;
    private JButton saveButton;
    private JTextField fileName;
    private JLabel message;
    private JComboBox<String> dropdown;
    private CanvasPanel canvas;
    
    private final String[] options = {"BMP", "JPG", "PNG"};

    //creates constructor with the canvas (allows the slide tool to work)
    public AdjustSavePanel(CanvasPanel canvas){
        this.canvas = canvas;
        buildPanel();
    }
    //constructor without canvas (allows the thickness)
    public AdjustSavePanel(){
        buildPanel();
    }
    

    private void buildPanel() {
        // Set panel layout and background
        // gets the properties of the canvas user is drawing on.
        setBackground(Color.LIGHT_GRAY);
        setLayout(new GridLayout(2, 1, 5, 5));

        // Create components
        slider = new JSlider(1, 100, 10);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        
        JLabel sliderValueLabel = new JLabel("Thickness: " + slider.getValue());
        slider.addChangeListener(e -> sliderValueLabel.setText("Thickness: " + slider.getValue()));

        fileName = new JTextField("Name of the file", 15);
        fileName.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (fileName.getText().equals("Name of the file")) {
                    fileName.setText(""); 
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (fileName.getText().trim().isEmpty()) {
                    fileName.setText("Name of the file"); 
                }
            }
        });

        saveButton = new JButton("Save File");
        saveButton.addActionListener(this);
        
        dropdown = new JComboBox<>(options);
        message = new JLabel();
        message.setHorizontalAlignment(SwingConstants.CENTER);

        // Create subpanels for organization
        JPanel sliderPanel = new JPanel();
        sliderPanel.add(slider);
        sliderPanel.add(sliderValueLabel);

        JPanel savePanel = new JPanel();
        savePanel.add(fileName);
        savePanel.add(dropdown);
        savePanel.add(saveButton);
        savePanel.add(message);

        // Add components to main panel
        add(sliderPanel);
        add(savePanel);

    }

    //returns the value of the slider to be used by other classes
    public int getThickness(){
        return slider.getValue();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == saveButton) {
            try {
                String name = fileName.getText().trim();
                String format = (String) dropdown.getSelectedItem();

                if (name.isEmpty() || name.equals("Name of the file")) {
                    message.setText("Error: Enter a valid filename.");
                    Timer timer = new Timer(4000, evt -> message.setText(""));
                    timer.setRepeats(false);
                    timer.start();
                    return;
                    
                }

                // Save right outside of src folder
                String documentsPath = System.getProperty("user.src"); //allows the file to be saved outside of the source file
                File file = new File(documentsPath, name + "." + format.toLowerCase());

                //allows an image of the canvas to be created
                BufferedImage image = new BufferedImage(canvas.getWidth(), canvas.getHeight(), BufferedImage.TYPE_INT_RGB);
                Graphics2D g2 = image.createGraphics();
                canvas.paint(g2);
                g2.dispose();

                boolean success = javax.imageio.ImageIO.write(image, format.toLowerCase(), file);

                if (success) {
                    message.setText("File saved!");
                }
                else{
                    message.setText("Failed to save file");
                }
            } 
            catch (Exception ex) {
                message.setText("Error: " + ex.getMessage());
            }

            //allows the text or error message to display for 4 seconds, then dissappears.
            Timer timer = new Timer(4000, evt -> message.setText(""));
            timer.setRepeats(false);
            timer.start();
        }
    }
}
