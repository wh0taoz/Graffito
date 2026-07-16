package raf.graffito.dsw.view;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.mediator.WindowModeController;
import raf.graffito.dsw.controller.mediator.WindowModeManager;
import raf.graffito.dsw.controller.mediator.WindowModeMediator;
import raf.graffito.dsw.controller.states.StateManager;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Presentation;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.message.Message;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.util.logger.MessageListener;
import raf.graffito.dsw.view.tree.GraffTreeItem;

import javax.swing.*;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

@Getter
@Setter
public class MainFrame extends JFrame implements MessageListener {

    private GraffTree graffTree = ApplicationFramework.getInstance().getGraffTree();

    private JTabbedPane presentationTabs;
    private PresentationTabManager tabManager;

    private SlideView slideView;
    private PresentationView presentationView;
    private ProjectView projectView;

    private JPanel centerPanel;
    private WindowModeManager windowModeManager;
    private WindowModeMediator windowModeMediator;
    private WindowModePanel windowModePanel;

    private static MainFrame instance = null;

    private MainFrame() {
    }

    public static MainFrame getInstance() {
        if (instance == null) instance = new MainFrame();
        return instance;
    }

    public void initialize() {
        System.out.println("Initializing Main Frame...");
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        Dimension normalSize = new Dimension(screenWidth / 2, screenHeight / 2);

        setSize(normalSize);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Graffito");

        // Create WindowModeManager
        windowModeManager = new WindowModeManager(this, normalSize);
        windowModeMediator = new WindowModeController(windowModeManager);

        MyMenuBar menu = new MyMenuBar();
        setJMenuBar(menu);

        MyToolBar toolBar = new MyToolBar();
        EastToolBar eastToolBar = new EastToolBar();

        slideView = new SlideView();
        projectView = new ProjectView();
        presentationView = new PresentationView();

        centerPanel = new JPanel(new CardLayout());
        centerPanel.add(projectView, "project");
        centerPanel.add(presentationView, "presentation");
        centerPanel.add(slideView, "slide");

        JTree workspace = graffTree.generateTree(ApplicationFramework.getInstance().getRepository().getWorkspace());
        JScrollPane treeScrollPane = new JScrollPane(workspace);

        presentationTabs = new JTabbedPane();
        tabManager = new PresentationTabManager();

        // Create center region with tabs above centerPanel
        JPanel centerRegion = new JPanel(new BorderLayout());
        centerRegion.add(presentationTabs, BorderLayout.NORTH);
        centerRegion.add(centerPanel, BorderLayout.CENTER);

        // Create main split: tree on left, centerRegion in middle
        JSplitPane mainSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                treeScrollPane, centerRegion);

        mainSplit.setOneTouchExpandable(true);

        // Create thumbnail panel
        ThumbnailListPanel thumbnailPanel = new ThumbnailListPanel();
        StateManager stateManager = slideView.getStateManager();
        stateManager.getAddImageState().setThumbnailListPanel(thumbnailPanel);

        // Create east panel with toolbar and thumbnail list
        JPanel eastPanel = new JPanel(new BorderLayout());
        eastPanel.add(eastToolBar, BorderLayout.NORTH);
        eastPanel.add(thumbnailPanel, BorderLayout.CENTER);

        // Create final split: mainSplit on left, eastPanel on right
        JSplitPane finalSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                mainSplit, eastPanel);

        finalSplit.setOneTouchExpandable(true);

        // Create top panel with toolbar
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(toolBar, BorderLayout.WEST);

        workspace.addTreeSelectionListener(new TreeSelectionListener() {
            @Override
            public void valueChanged(TreeSelectionEvent e) {
                TreePath path = e.getPath();
                onTreeNodeSelected(path);
            }
        });

        workspace.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    TreePath path = workspace.getPathForLocation(e.getX(), e.getY());
                    if (path != null) {
                        onTreeNodeDoubleClick(path);
                    }
                }
            }
        });

        add(topPanel, BorderLayout.NORTH);
        add(finalSplit, BorderLayout.CENTER);

        mainSplit.setResizeWeight(0.2);
        finalSplit.setResizeWeight(0.7);
        finalSplit.setDividerLocation(0.7);

        setVisible(true);
    }

    @Override
    public void update(Message message) {
        if (message.getType() == MessageType.ERROR || message.getType() == MessageType.WARNING) {
            JOptionPane.showMessageDialog(this, message.toString());
        }
    }

    private void onTreeNodeSelected(TreePath path) {
        if (path == null) return;

        GraffTreeItem selectedNode = (GraffTreeItem) path.getLastPathComponent();

        if (selectedNode == null) return;

        GraffNode userObject = selectedNode.getGraffNode();
        CardLayout cardLayout = (CardLayout) centerPanel.getLayout();

        if (userObject instanceof Slide slide) {
            slideView.displaySlide(slide);
            cardLayout.show(centerPanel, "slide");
        } else if (userObject instanceof Presentation presentation) {
            Slide firstSlide = findFirstSlideInPresentation(presentation);
            if (firstSlide != null) {
                slideView.displaySlide(firstSlide);
                cardLayout.show(centerPanel, "slide");
            } else {
                presentationView.displayPresentation(presentation);
                cardLayout.show(centerPanel, "presentation");
            }
        } else if (userObject instanceof Project project) {
            Slide firstSlide = findFirstSlideInProject(project);
            if (firstSlide != null) {
                slideView.displaySlide(firstSlide);
                cardLayout.show(centerPanel, "slide");
            } else {
                projectView.displayProject(project);
                cardLayout.show(centerPanel, "project");
            }
        }
    }

    private void onTreeNodeDoubleClick(TreePath path) {
        if (path == null) return;

        GraffTreeItem selectedNode = (GraffTreeItem) path.getLastPathComponent();

        if (selectedNode == null) return;

        GraffNode userObject = selectedNode.getGraffNode();
        CardLayout cardLayout = (CardLayout) centerPanel.getLayout();

        if (userObject instanceof Project project) {
            slideView.cleanup();
            presentationView.cleanup();
            projectView.cleanup();
            tabManager.cleanup();

            tabManager.openProject(project);
            project.addObserver(tabManager);
            projectView.displayProject(project);
            cardLayout.show(centerPanel, "project");
        } else if (userObject instanceof Slide slide) {
            slideView.displaySlide(slide);
            cardLayout.show(centerPanel, "slide");
        } else if (userObject instanceof Presentation presentation) {
            presentationView.displayPresentation(presentation);
            cardLayout.show(centerPanel, "presentation");
        }
    }

    private Slide findFirstSlideInPresentation(Presentation presentation) {
        for (GraffNode child : presentation.getChildren()) {
            if (child instanceof Slide slide) {
                return slide;
            }
        }
        return null;
    }

    private Slide findFirstSlideInProject(Project project) {
        for (GraffNode child : project.getChildren()) {
            if (child instanceof Slide slide) {
                return slide;
            } else if (child instanceof Presentation presentation) {
                Slide slide = findFirstSlideInPresentation(presentation);
                if (slide != null) {
                    return slide;
                }
            }
        }
        return null;
    }
}