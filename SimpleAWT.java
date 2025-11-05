// File: SimpleAWT.java

import java.awt.*;
import java.awt.event.*;

public class SimpleAWT extends Frame implements ActionListener {
    TextField tf;

    SimpleAWT() {
        setLayout(new FlowLayout());
        Label label = new Label("Enter your name: ");
        tf = new TextField(20);
        Button btn = new Button("Click Me");
        btn.addActionListener(this);

        add(label);
        add(tf);
        add(btn);

        setSize(300,150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String name = tf.getText();
        System.out.println("Hello, " + name);
    }

    public static void main(String[] args) {
        new SimpleAWT();
    }
}
