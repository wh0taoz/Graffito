package raf.graffito.dsw.view;
import javax.swing.*;
import java.awt.*;

public class AboutUsDialog extends JDialog {
    public AboutUsDialog(){
        this.setTitle("About Us");
        this.setVisible(false);
        this.setSize(300, 400);
        this.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(new JLabel("Nora Boskovic RN 79/2025"));
        ImageIcon icon1 = new ImageIcon("src/main/resources/images/cat1.png");
        Image img1 = icon1.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        panel.add(new JLabel(new ImageIcon(img1)));

        panel.add(Box.createVerticalStrut(10));

        panel.add(new JLabel("Simona Mecava RN 20/2024"));
        ImageIcon icon2 = new ImageIcon("src/main/resources/images/cat2.png");
        Image img2 = icon2.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        panel.add(new JLabel(new ImageIcon(img2)));

        this.add(panel);
    }
}
