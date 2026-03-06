import javax.swing.*;

public class myFrame extends JFrame {

    myFrame() {
        this.add(new myPanel());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Snake VERSUS battlE");
        this.setResizable(false);
        this.setVisible(true);
        this.pack();
    }
}
