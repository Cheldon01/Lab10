package Lib;
import java.awt.*;
import javax.swing.*;
public class  From1 extends JFrame {
    Container cp ;
    public From1(){
        super("Checkers");
        Initial();
        SetComponent();
        Finally();
    }
    public void Initial(){
        cp = this.getContentPane();
        cp.setLayout(new BorderLayout());
    }
    public void SetComponent(){
        JPanel table = CreateTable();
        JPanel gameJPanel = CreateGamePanel();
        cp.add(table,BorderLayout.CENTER);
        cp.add(gameJPanel,BorderLayout.EAST);
    }
    public void Finally(){
        ImageIcon img = new ImageIcon("./BTC.jpg");
        this.setIconImage(img.getImage());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.pack();
        this.setVisible(true);
    }
    public JPanel CreateTable(){
        JPanel p = new JPanel();
        p.setLayout(new GridLayout(8,8));
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                JButton b = new JButton();
                b.setPreferredSize(new Dimension(30,30));
                if( (i +j) % 2 ==0 )
                    b.setBackground(Color.BLACK);
                else
                    b.setBackground(Color.white);
                p.add(b);  
            }
        }
        return p ;
    }
    public JPanel CreateGamePanel(){
        JPanel p = new JPanel();
        p.setLayout(new FlowLayout());
        JLabel  l1 = new JLabel("Game Panel");
        JLabel l2 =  new JLabel("Time Passed : 00.00");
        JButton b = new JButton("START") ;
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        l1.setAlignmentX(Component.CENTER_ALIGNMENT);
        l2.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        l2.setPreferredSize(new Dimension(150,30));
        l1.setFont(new Font("",Font.PLAIN,20));
        p.add(Box.createVerticalStrut(80));
        p.add(l1);
        p.add(Box.createVerticalStrut(10));
        p.add(l2);
        p.add(Box.createVerticalStrut(10));
        p.add(b);
        return p ;
    }
}
