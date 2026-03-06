import javax.swing.*;
import java.awt.event.*;

public class PetSelector {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Pet Selector");
        frame.setSize(400,300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Image label
        JLabel image = new JLabel();
        image.setBounds(150,40,200,200);

        // Radio buttons
        JRadioButton bird = new JRadioButton("Bird");
        JRadioButton cat = new JRadioButton("Cat");
        JRadioButton dog = new JRadioButton("Dog");
        JRadioButton rabbit = new JRadioButton("Rabbit");
        JRadioButton pig = new JRadioButton("Pig");

        // Position
        bird.setBounds(30,30,100,20);
        cat.setBounds(30,60,100,20);
        dog.setBounds(30,90,100,20);
        rabbit.setBounds(30,120,100,20);
        pig.setBounds(30,150,100,20);

        // Group them
        ButtonGroup pets = new ButtonGroup();
        pets.add(bird);
        pets.add(cat);
        pets.add(dog);
        pets.add(rabbit);
        pets.add(pig);

        // One ActionListener for all buttons
        ActionListener action = new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String pet = e.getActionCommand();  // gets button text

                image.setIcon(new ImageIcon(pet.toLowerCase() + ".png"));
                JOptionPane.showMessageDialog(frame, pet + " Selected");
            }
        };

        // Add listener
        bird.addActionListener(action);
        cat.addActionListener(action);
        dog.addActionListener(action);
        rabbit.addActionListener(action);
        pig.addActionListener(action);

        // Add components
        frame.add(bird);
        frame.add(cat);
        frame.add(dog);
        frame.add(rabbit);
        frame.add(pig);
        frame.add(image);

        frame.setVisible(true);
    }
}