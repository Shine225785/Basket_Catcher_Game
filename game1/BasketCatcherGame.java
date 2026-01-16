package game1;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

public class BasketCatcherGame extends JFrame implements KeyListener{
    int containerWidth = 50;
    int containerHeight = 50;
    int boxPosx = 50;
    int boxPosy = 50;
    int frameWidth = 0;
    int frameHeight = 0;
    GamePanel panel;
    Timer timer;
    int score = 0;
    JLabel lblScore;
    JButton resetbtn;
    ArrayList<FallingObject> arr = new ArrayList<>();
    Color basketclr = Color.YELLOW;
    JLabel lbl;
    Image img;
    int lives = 5;
    BasketCatcherGame(){
        setSize(550,530);
        setLayout(new BorderLayout());
       
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Basket game");
        panel = new GamePanel();
        for(int i = 0;i<=5;i++){
            int k = ((int)(Math.random()*1000))+30;
            arr.add( new FallingObject(k));
        }
        timer = new Timer(15,((e) ->{
             update();
        }));
        Timer timer1 = new Timer(1500,(e)->{
            basketclr = GamePanel.clr[((int)(Math.random()*5))];
            panel.repaint();
        });
        timer1.start();
        panel.setBackground(new Color(0,0,90));
        panel.addKeyListener(this);
        panel.setFocusable(true);
        timer.start();
        panel.addMouseListener(new MouseAdapter(){
                public void mouseClicked(MouseEvent e){
                    timer.start();
                }
            });
        add(panel);
    
        
        frameWidth = this.getWidth();
        frameHeight = this.getHeight();
        boxPosx = frameWidth/2-30;
        boxPosy = frameHeight-containerHeight-50;
        setVisible(true);
    }
    public void update() {

        for (int i = arr.size() - 1; i >= 0; i--) {
            FallingObject obj = arr.get(i);
            obj.move();
            // collision detection
            if (obj.x + obj.size >= boxPosx &&
                obj.x <= boxPosx + containerWidth &&
                obj.y + obj.size >= boxPosy &&
                obj.y <= boxPosy + containerHeight) {

                // object collided
                if(basketclr.equals(obj.c)){
                    score++;
                    lblScore.setText("Score : " + score);
                }else{
                    lives--;
                    lbl.setText(""+lives);
                    if(lives==0){
                        timer.stop();
                        int x = JOptionPane.showConfirmDialog(this,
                                "Game over \n Your Score is "+score+"\n Do u want to play again ?",
                                "Confirm",
                                JOptionPane.YES_NO_OPTION,
                                JOptionPane.QUESTION_MESSAGE
                                );
                        if(x==JOptionPane.YES_OPTION){
                                restartGame();
                        }else if(x==JOptionPane.NO_OPTION){
                            System.exit(0);
                        }
                    }
                } 

                arr.remove(i); 
                arr.add(new FallingObject((int)(Math.random() * (frameWidth - obj.size)))); // spawn new
            }
            // if object reaches bottom (missed)
            else if (obj.y > frameHeight) {
                arr.remove(i);
                arr.add(new FallingObject((int)(Math.random() * (frameWidth - obj.size))));
            }
        }
        panel.repaint();
    }
    public void restartGame(){
        score = 0;
        lives = 5;
        lbl.setText(""+lives);
        lblScore.setText("Score : 0");
        arr.clear();
         boxPosy = frameHeight-containerHeight-50;
         boxPosx = frameWidth/2-30;
         panel.setFocusable(true);
         panel.requestFocusInWindow();
        for (int i = 0; i <= 5; i++) {
            int k = (int) (Math.random() * (frameWidth - 30)) + 30;
             arr.add(new FallingObject(k));
        }
        panel.repaint();
        timer.start();   
    }
    class GamePanel extends JPanel{
        static Color clr[]={Color.PINK,Color.YELLOW,Color.GREEN,Color.ORANGE,Color.red};
        GamePanel(){
            setLayout(null);
            lblScore = new JLabel("Score : 0 ");
            lblScore.setBounds(150,-10,100,100);
            lblScore.setForeground(Color.PINK);
            lblScore.setFont(new Font("Arial",Font.BOLD,20));
            add(lblScore);
            
            
            img = new ImageIcon(
                         getClass().getResource("heart.png")
            ).getImage();
            lbl = new JLabel(""+lives);
            lbl.setFont(new Font("Arial",Font.BOLD,20));
            lbl.setBounds(500,0,70,80);
            lbl.setForeground(Color.WHITE);
            add(lbl);
            
            resetbtn = new JButton("Reset");
            resetbtn.setBounds(20, 20,100,50);
            resetbtn.setFont(new Font("arial",Font.BOLD,20));
            resetbtn.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                   int x = JOptionPane.showConfirmDialog(null,"Are u sure u want to restart ? ","Confirm",JOptionPane.WARNING_MESSAGE,JOptionPane.YES_NO_CANCEL_OPTION);
                   timer.stop();
                   if(x == JOptionPane.YES_OPTION){
                       restartGame();
//                       score = 0;
//                       lblScore.setText("Score : 0");
//                       arr.clear();
//                        boxPosy = frameHeight-containerHeight-50;
//                        boxPosx = frameWidth/2-30;
//                        panel.setFocusable(true);
//                        panel.requestFocusInWindow();
//                       for (int i = 0; i <= 5; i++) {
//                           int k = (int) (Math.random() * (frameWidth - 30)) + 30;
//                            arr.add(new FallingObject(k));
//                       }
//                       panel.repaint();
//                       timer.start();   
                   }else{
                        panel.setFocusable(true);
                        panel.requestFocusInWindow();
                       for (int i = 0; i <= 5; i++) {
                           int k = (int) (Math.random() * (frameWidth - 30)) + 30;
                            arr.add(new FallingObject(k));
                       }
                       panel.repaint();
                       timer.start();  
                   }
                }
            });
            add(resetbtn);
        }
        
        @Override
        public void paintComponent(Graphics g){
            super.paintComponent(g);
            g.drawImage(img,470,30,20,20,this);
             g.setColor(basketclr);
             g.fillRect(boxPosx,boxPosy,containerWidth,containerHeight);
             for (FallingObject obj : arr) {
                 g.setColor(obj.c);
                 g.fillOval(obj.x, obj.y, obj.size, obj.size);
             }
        }
    }
    class FallingObject {
        int x,y = 20;
        int size = 30;
        Color c;
        FallingObject(int x){
            this.x = x;
            this.c = GamePanel.clr[(int)(Math.random()*4)];
        }
        public void move(){
            y += 4;
        }
    }
    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if(KeyEvent.VK_LEFT == keyCode){
            if(boxPosx>10){
               boxPosx-=10;
            }
        }
        if(KeyEvent.VK_RIGHT == keyCode){
            if(boxPosx<frameWidth-containerWidth-25){
               boxPosx+=10;
            }
        }
    }
    public static void main(String[] args) {
        new BasketCatcherGame();
    }
}
