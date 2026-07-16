package raf.graffito.dsw.core;

import lombok.Getter;
import raf.graffito.dsw.controller.ActionManager;
import raf.graffito.dsw.controller.CommandHistory;
import raf.graffito.dsw.controller.mediator.WindowModeMediator;
import raf.graffito.dsw.util.logger.Logger;
import raf.graffito.dsw.util.logger.LoggerFactory;
import raf.graffito.dsw.util.logger.LoggerTypes;
import raf.graffito.dsw.model.GraffRepository;
import raf.graffito.dsw.model.GraffRepositoryImplementation;
import raf.graffito.dsw.model.Workspace;
import raf.graffito.dsw.model.message.MessageGenerator;
import raf.graffito.dsw.view.GraffTreeImplementation;
import raf.graffito.dsw.view.MainFrame;

@Getter
public class ApplicationFramework {
    // Buduća polja za model celog projekta
    private GraffRepository repository = new GraffRepositoryImplementation(new Workspace("Workspace"));

    private LoggerFactory loggerFactory;
    private Logger consoleLogger;
    private Logger fileLogger;
    private ActionManager actionManager = new ActionManager();
    private MessageGenerator messageGenerator;
    private GraffTreeImplementation graffTree;
    private CommandHistory commandHistory;
    private WindowModeMediator windowModeMediator;

    private static ApplicationFramework instance = null;

    private ApplicationFramework() {
        // initialize();
    }

    public static ApplicationFramework getInstance() {
        if (instance == null) instance = new ApplicationFramework();
        return instance;
    }

    public void initialize() {

        //ne menjati redosled inicijalizacije za vecinu jer ce bacati NullPointerException!!
        loggerFactory = new LoggerFactory();
        graffTree = new GraffTreeImplementation();
        //warning za null pointer ex
        consoleLogger = loggerFactory.createLogger(String.valueOf(LoggerTypes.CONSOLE));
        fileLogger = loggerFactory.createLogger(String.valueOf(LoggerTypes.FILE));

        messageGenerator = new MessageGenerator();
        messageGenerator.addListener(consoleLogger);
        messageGenerator.addListener(fileLogger);

        this.commandHistory = new CommandHistory();

        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.initialize();
        mainFrame.setVisible(true);
        messageGenerator.addListener(mainFrame);


        System.out.println("Application Framework initialized.");
    }
}