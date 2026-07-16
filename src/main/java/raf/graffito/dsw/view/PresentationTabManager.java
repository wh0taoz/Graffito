package raf.graffito.dsw.view;

import com.sun.tools.javac.Main;
import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.*;
import raf.graffito.dsw.util.TreeObserver;
import raf.graffito.dsw.util.TreeUpdateType;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

@Getter
@Setter
public class PresentationTabManager implements TreeObserver {

    private JTabbedPane presentationTabs;
    private Map<Presentation, PresentationView> presentationViews;
    private Set<Color> usedTabColors;
    private Project currentProject;
    private GraffRepository repository;
    private List<Presentation> presentationsInTabs = new ArrayList<>();

    public PresentationTabManager() {
        this.presentationTabs = MainFrame.getInstance().getPresentationTabs();
        this.presentationViews = new HashMap<>();
        this.usedTabColors = new HashSet<>();
        this.currentProject = null;
        this.repository = ApplicationFramework.getInstance().getRepository();

        presentationTabs.addChangeListener(e -> onTabChanged());
    }

    private void onTabChanged() {
        int selectedIndex = presentationTabs.getSelectedIndex();
        if (selectedIndex >= 0 && currentProject != null) {
            if (selectedIndex < presentationsInTabs.size()) {
                Presentation presentation = presentationsInTabs.get(selectedIndex);
                if (presentation != null) {
                    showPresentationFirstSlide(presentation);
                }
            } else {
                // defensive: ispisi log ako indeks ne postoji
                System.err.println("Selected tab index out of range: " + selectedIndex);
            }/*
            List<GraffNode> presentations = currentProject.getChildren();
            GraffNode selected = presentations.get(selectedIndex);

            if (selected instanceof Presentation presentation) {
                showPresentationFirstSlide(presentation);
            }
            */
        }
    }

    public void openProject(Project project) {
        if (currentProject != null) {
            currentProject.removeObserver(this);
            cleanup();
        }

        this.currentProject = project;

        if (currentProject != null) {
            currentProject.addObserver(this);
            loadPresentationTabs();
        }
    }

    private void loadPresentationTabs() {
        if (currentProject == null) {
            return;
        }

        presentationTabs.removeAll();
        presentationsInTabs.clear();

        Color tabColor = repository.getNodeColor(currentProject);
        if (tabColor == null) {
            tabColor = JColorChooser.showDialog(
                    MainFrame.getInstance(),
                    "Choose color for: " + currentProject.getName(),
                    Color.WHITE
            );
            if (tabColor != null && usedTabColors.contains(tabColor)) {
                JOptionPane.showMessageDialog(
                        MainFrame.getInstance(),
                        "This color is already used!",
                        "Duplicate Color",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            if (tabColor != null) {
                repository.setNodeColor(currentProject, tabColor);  // ← SAVE PROJECT COLOR
            }
        }
        if (tabColor != null) {
            usedTabColors.add(tabColor);
        }
        List<GraffNode> presentations = currentProject.getChildren();

        for (GraffNode node : currentProject.getChildren()) {
            if (node instanceof Presentation presentation) {
                presentationsInTabs.add(presentation);
                repository.setNodeColor(presentation, tabColor);
                int index = presentationTabs.getTabCount();
                presentationTabs.addTab(presentation.getName(), null);
                if (tabColor != null) {
                    presentationTabs.setBackgroundAt(index, tabColor);
                }
            }
        }
/*
        for (GraffNode presentation : presentations) {
            if (presentation instanceof Presentation) {
                repository.setNodeColor(presentation, tabColor);
                int index = presentationTabs.getTabCount();
                presentationTabs.addTab(presentation.getName(), null);
                if (tabColor != null)
                    presentationTabs.setBackgroundAt(index, tabColor);
            }
        }
 */
        if (!presentationsInTabs.isEmpty()) {
            presentationTabs.setSelectedIndex(0);
            showPresentationFirstSlide(presentationsInTabs.getFirst());
        }
    }
    private void showPresentationFirstSlide(Presentation presentation) {

        if (!presentation.getChildren().isEmpty()) {
            GraffNode first = presentation.getChildren().getFirst();
            if (first instanceof Slide firstSlide) {
                MainFrame.getInstance().getSlideView().displaySlide(firstSlide);
                CardLayout cardLayout = (CardLayout) MainFrame.getInstance().getCenterPanel().getLayout();
                cardLayout.show(MainFrame.getInstance().getCenterPanel(), "slide");
            }
        }
        else MainFrame.getInstance().getPresentationView().displayPresentation(presentation);
    }

    @Override
    public void update(GraffNode changedNode, TreeUpdateType updateType) {
        if (changedNode != currentProject) {
            return;
        }

        SwingUtilities.invokeLater(this::loadPresentationTabs);

    }
    public void cleanup() {
        if (currentProject != null) {
            currentProject.removeObserver(this);
        }

        for (PresentationView view : presentationViews.values()) {
            view.cleanup();
        }
        presentationViews.clear();
        presentationTabs.removeAll();

        currentProject = null;
    }


}
