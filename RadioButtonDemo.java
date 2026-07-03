package radiobuttondemo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    JLabel imageLabel;
    ButtonGroup group;

    public RadioButtonDemo() {

        setTitle("RadioButtonDemo");
        setSize(700,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        group = new ButtonGroup();

        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(5,1));

        leftPanel.add(bird);
        leftPanel.add(cat);
        leftPanel.add(dog);
        leftPanel.add(rabbit);
        leftPanel.add(pig);

        imageLabel = new JLabel();

        add(leftPanel);
        add(imageLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(bird.isSelected()){
            imageLabel.setIcon(new ImageIcon("images/bird.jpg"));
            JOptionPane.showMessageDialog(this,"You selected Bird");
        }

        if(cat.isSelected()){
            imageLabel.setIcon(new ImageIcon("images/cat.jpg"));
            JOptionPane.showMessageDialog(this,"You selected Cat");
        }

        if(dog.isSelected()){
            imageLabel.setIcon(new ImageIcon("images/dog.jpg"));
            JOptionPane.showMessageDialog(this,"You selected Dog");
        }

        if(rabbit.isSelected()){
            imageLabel.setIcon(new ImageIcon("images/rabbit.jpg"));
            JOptionPane.showMessageDialog(this,"You selected Rabbit");
        }

        if(pig.isSelected()){
            imageLabel.setIcon(new ImageIcon("images/pig.jpg"));
            JOptionPane.showMessageDialog(this,"You selected Pig");
        }
    }

    public static void main(String[] args) {
        RadioButtonDemo radioButtonDemo = new RadioButtonDemo();
    }
}