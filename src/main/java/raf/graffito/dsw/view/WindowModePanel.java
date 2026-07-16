package raf.graffito.dsw.view;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.mediator.WindowModeManager.WindowMode;
import raf.graffito.dsw.controller.mediator.WindowModeMediator;

import javax.swing.*;
import java.awt.*;

@Getter
@Setter
public class WindowModePanel extends JPanel {
    private ButtonGroup group;
    private JRadioButton normalButton;
    private JRadioButton fullscreenButton;
    private JRadioButton smallButton;

    public WindowModePanel(WindowModeMediator mediator) {
        setLayout(new FlowLayout());
        setBorder(BorderFactory.createTitledBorder("Window Mode"));

        group = new ButtonGroup();

        normalButton = new JRadioButton("Normal");
        normalButton.setSelected(true);
        normalButton.addActionListener(e ->
                mediator.changeMode(WindowMode.NORMAL)
        );

        fullscreenButton = new JRadioButton("Fullscreen");
        fullscreenButton.addActionListener(e ->
               mediator.changeMode(WindowMode.FULLSCREEN)
        );

        smallButton = new JRadioButton("Small");
        smallButton.addActionListener(e ->
               mediator.changeMode(WindowMode.SMALL)
        );

        group.add(normalButton);
        group.add(fullscreenButton);
        group.add(smallButton);

        add(normalButton);
        add(fullscreenButton);
        add(smallButton);
    }
}