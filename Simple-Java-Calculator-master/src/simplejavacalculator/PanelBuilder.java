package simplejavacalculator;

import javax.swing.JButton;
import javax.swing.JPanel;

//Builder interface
interface PanelBuilderInterface {
    void createPannel();

    void addButtons();

}

// Concrete Builder
public class PanelBuilder implements PanelBuilderInterface {
    private CreatePanels panels;
    private addButtons buttons;

    PanelBuilder(JButton but, JPanel panel) {
        this.panels = panel;
        this.buttons = but;
    }

    void createPannel() {
        panels = new CreatePanels();
    }

    void addButtons() {
        buttons = new addButtons(panels, buttons);
    }
}
