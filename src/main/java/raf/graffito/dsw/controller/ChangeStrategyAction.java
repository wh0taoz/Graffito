package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.model.strategy.PixelMatrixStrategy;
import raf.graffito.dsw.model.strategy.SumAreaStrategy;
import raf.graffito.dsw.view.MainFrame;

import java.awt.event.ActionEvent;

public class ChangeStrategyAction extends AbstractGraffAction{

    public ChangeStrategyAction() {
        putValue(NAME, "Change space strategy");
        putValue(SHORT_DESCRIPTION, "Changes strategy ful calculation available space on the slide");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Slide currentSlide = MainFrame.getInstance().getSlideView().getSlide();
        if(currentSlide == null){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Slide is null!", MessageType.ERROR);
            return;
        }
        if(currentSlide.getStrategy() instanceof PixelMatrixStrategy){
            currentSlide.setStrategy(new SumAreaStrategy());
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Strategy changed to sum area", MessageType.INFO);
        }else{
            currentSlide.setStrategy(new PixelMatrixStrategy());
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Strategy changed to pixel matrix", MessageType.INFO);
        }
    }
}
