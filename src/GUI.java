import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI {
    int rollresult6;
    int rollresult20;
    int rollresult12;
    int rollresult100;
    public GUI(){

        Dice dice = new Dice();

        JButton Dicebutton6 = new JButton("D6 Roll");
        JButton Dicebutton20 = new JButton("D20 Roll");
        JButton Dicebutton100 = new JButton("D100 Roll");
        JButton Dicebutton12 = new JButton("D12 Roll");
        JLabel sum12 = new JLabel("Result: ");
        JLabel sum6 = new JLabel("Result: ");
        JLabel sum20 = new JLabel("Result: ");
        JLabel sum100 = new JLabel("Result: ");
        JLabel desc = new JLabel();

        JPanel imagepanel = new JPanel();
        ImageIcon isaacthumb = new ImageIcon("C:/Users/Malac/IdeaProjects/Dice Gui/src/images/isaac thumb.png");;
        ImageIcon icon6 = new ImageIcon("C:/Users/Malac/IdeaProjects/Dice Gui/src/images/d6 dice.png");
        ImageIcon icon12 = new ImageIcon("C:/Users/Malac/IdeaProjects/Dice Gui/src/images/d12 dice.png");
        ImageIcon icon20 = new ImageIcon("C:/Users/Malac/IdeaProjects/Dice Gui/src/images/d20 dice.png");
        ImageIcon icon100 = new ImageIcon("C:/Users/Malac/IdeaProjects/Dice Gui/src/images/d100 dice.png");
        Image scaled6 = icon6.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        Image scaled12 = icon12.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        Image scaled20 = icon20.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        Image scaled100 = icon100.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        JLabel d6image = new JLabel(new ImageIcon(scaled6));
        d6image.setBorder(new EmptyBorder(0,0,0,300));
        JLabel d12image = new JLabel(new ImageIcon(scaled12));
        d12image.setBorder(new EmptyBorder(0,0,0,150));
        JLabel d20image = new JLabel(new ImageIcon(scaled20));
        d20image.setBorder(new EmptyBorder(0,150,0,0));
        JLabel d100image = new JLabel(new ImageIcon(scaled100));
        d100image.setBorder(new EmptyBorder(0,250,0,0));
        imagepanel.add(d6image);
        imagepanel.add(d12image);
        imagepanel.add(d20image);
        imagepanel.add(d100image);

        Dicebutton12.addActionListener(e ->{
                rollresult12 = dice.roll(12);
                sum12.setText("Result: " + rollresult12);
                });

        Dicebutton6.addActionListener(e -> {
                 rollresult6 = dice.roll(6);
                 sum6.setText("Result: " + rollresult6); // update the label here
        });

        Dicebutton20.addActionListener(e -> {
            rollresult20 = dice.roll(20);
            sum20.setText("Result: " + rollresult20); // update the label here
        });

        Dicebutton100.addActionListener(e -> {
            rollresult100 = dice.roll(100);
            sum100.setText("Result: " + rollresult100); // update the label here
        });

        JPanel ButtonPanel = new JPanel();
        ButtonPanel.setBorder(BorderFactory.createEmptyBorder(30,30,10,10));
        ButtonPanel.setLayout(new GridLayout());
        ButtonPanel.add(Dicebutton6);
        ButtonPanel.add(Dicebutton12);
        ButtonPanel.add(Dicebutton20);
        ButtonPanel.add(Dicebutton100);

        JPanel Toppanel = new JPanel();
        Toppanel.setBorder(BorderFactory.createEmptyBorder(30,30,10,10));
        Toppanel.setLayout(new GridLayout());
        Toppanel.add(sum6);
        Toppanel.add(sum12);
        Toppanel.add(sum20);
        Toppanel.add(sum100);

        JPanel Allpanel = new JPanel();
        Allpanel.setBorder(BorderFactory.createEmptyBorder(30,30,10,10));
        Allpanel.setLayout(new GridLayout(3, 1));
        Allpanel.add(Toppanel);
        Allpanel.add(imagepanel);
        Allpanel.add(ButtonPanel);

        JFrame frame = new JFrame();

        frame.add(Allpanel, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("Dnd Roller");
        frame.setIconImage(isaacthumb.getImage());
        frame.pack();
        frame.setVisible(true);
    }

        public static void main(String[] args){
            new GUI();
        }
}
