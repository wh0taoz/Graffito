package raf.graffito.dsw.controller;

import raf.graffito.dsw.view.AboutUsDialog;

import java.awt.event.ActionEvent;

public class AboutUsAction extends AbstractGraffAction{

    public AboutUsAction(){
        putValue(SMALL_ICON, loadIcon("/images/aboutus.png"));
        putValue(NAME, "About Us");
        putValue(SHORT_DESCRIPTION, "About Us");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        AboutUsDialog aboutUsDialog = new AboutUsDialog();
        aboutUsDialog.setVisible(true);
    }
}
