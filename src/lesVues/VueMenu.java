package lesVues;

import javax.swing.*;
import java.awt.*;

public class VueMenu extends JFrame {



    public VueMenu() {

        this.setTitle("Site Fripouille");

        this.setSize(400, 350);

        this.setLocationRelativeTo(null);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

    }

}