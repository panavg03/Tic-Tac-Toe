import java.awt.Color;
import java.awt.Graphics;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.PointerInfo;
import java.awt.Rectangle;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.BreakIterator;

public class Tic_Tac_Toe extends JPanel implements MouseListener, ActionListener {
        private static final long serialVersionUID = 1L;
        static boolean b1 = false, b2 = false, b3 = false, b4 = false, b5 = false, b6 = false, b7 = false, b8 = false,
                        b9 = false, b1c = false, b2c, b3c, b4c, b5c, b6c, b7c, b8c, b9c, mousec = false, iscircle,
                        iscross, b1f,
                        b2f, b3f, b4f, b5f, b6f, b7f, b8f, b9f, b1fc, b2fc, b3fc, b4fc, b5fc, b6fc, b7fc, b8fc, b9fc,
                        f1, f2, f3, f4, f5, f6, f7, f8, f9;
        static int width = 1365, height = 705, x = 482, y = 100, box_width = 100, box_height = 100, arc_width = 15,
                        arc_height = 15, circle_x, circle_y, circle_width = 100, circle_height = 125, cross_width = 100,
                        cross_height = 100, nturn = 1, mousex, mousey;
        static Rectangle box1, box2, box3, box4, box5, box6, box7, box8, box9;
        static java.awt.Image Circle;
        static java.awt.Image Cross;
        static Toolkit tk = Toolkit.getDefaultToolkit();

        public void turn() {
                if (nturn % 2 == 0) {
                        iscircle = true;
                        iscross = false;
                        System.out.println("Circle");
                        nturn++;

                        // System.out.println(nturn);
                } else if (nturn % 2 != 0) {
                        iscross = true;
                        iscircle = false;
                        System.out.println("Cross");
                        nturn++;

                        // System.out.println(nturn);

                }
        }

        @Override
        public void paint(Graphics g) {
                super.paint(g);
                g.setFont(new Font("Gabriola", Font.PLAIN, 30));
                Circle = tk.getImage(
                                "D:\\Panav\\Programming\\Java\\Tic Tac Toe\\lib\\Circle-removebg-preview-cropped.png");
                Cross = tk.getImage(
                                "D:\\Panav\\Programming\\Java\\Tic Tac Toe\\lib\\Cross-removebg-preview cropped.png");
                if (iscircle && mousex >= 482 && mousex <= 792 && mousey >= 100 && mousey <= 410) {
                        g.setColor(Color.CYAN);
                } else if (iscross && mousex >= 482 && mousex <= 792 && mousey >= 100 &&
                                mousey <= 410) {
                        g.setColor(Color.RED);
                } else {
                        g.setColor(Color.white);
                }
                g.setColor(Color.WHITE);
                g.fillRect(x, y, 310, 310);

                Color c = new Color(65, 65, 65);
                g.setColor(c);
                box1 = new Rectangle(x, y, box_width, box_height);
                box2 = new Rectangle(x + 105, y, box_width, box_height);
                box3 = new Rectangle(x + 210, y, box_width, box_height);
                box4 = new Rectangle(x, y + 105, box_width, box_height);
                box5 = new Rectangle(x + 105, y + 105, box_width, box_height);
                box6 = new Rectangle(x + 210, y + 105, box_width, box_height);
                box7 = new Rectangle(x, y + 210, box_width, box_height);
                box8 = new Rectangle(x + 105, y + 210, box_width, box_height);
                box9 = new Rectangle(x + 210, y + 210, box_width, box_height);

                g.fillRoundRect((int) box1.getX(), (int) box1.getY(), (int) box1.getWidth(), (int) box1.getHeight(),
                                arc_width, arc_height);
                g.fillRoundRect((int) box2.getX(), (int) box2.getY(), (int) box2.getWidth(), (int) box2.getHeight(),
                                arc_width, arc_height);
                g.fillRoundRect((int) box3.getX(), (int) box3.getY(), (int) box3.getWidth(), (int) box3.getHeight(),
                                arc_width, arc_height);
                g.fillRoundRect((int) box4.getX(), (int) box4.getY(), (int) box4.getWidth(), (int) box4.getHeight(),
                                arc_width, arc_height);
                g.fillRoundRect((int) box5.getX(), (int) box5.getY(), (int) box5.getWidth(), (int) box5.getHeight(),
                                arc_width, arc_height);
                g.fillRoundRect((int) box6.getX(), (int) box6.getY(), (int) box6.getWidth(), (int) box6.getHeight(),
                                arc_width, arc_height);
                g.fillRoundRect((int) box7.getX(), (int) box7.getY(), (int) box7.getWidth(), (int) box7.getHeight(),
                                arc_width, arc_height);
                g.fillRoundRect((int) box8.getX(), (int) box8.getY(), (int) box8.getWidth(), (int) box8.getHeight(),
                                arc_width, arc_height);
                g.fillRoundRect((int) box9.getX(), (int) box9.getY(), (int) box9.getWidth(), (int) box9.getHeight(),
                                arc_width, arc_height);
                while (b1 == false) {

                        if (b1c) {
                                g.drawImage(Circle, (int) box1.getX() - 2, (int) box1.getY() - 2,
                                                circle_width,
                                                circle_height, this);
                                b1 = true;
                                System.out.println("Circle");
                        } else if (b1fc) {
                                g.drawImage(Cross, (int) box1.getX() - 2, (int) box1.getY(), cross_width,
                                                cross_height,
                                                this);
                                System.out.println("Cross");
                                b1 = true;
                        }
                        // b1 = true;
                        // b1c = true;
                        // f1 = true;

                }

                // if (b1f == false && b1fc == true && f1 == false) {
                // g.drawImage(Circle, (int) box1.getX() - 2, (int) box1.getY(), circle_width,
                // circle_height,
                // this);

                // } else if (b1fc == true && b1fc == false && f1 == false) {
                // g.drawImage(Cross, (int) box1.getX() - 2, (int) box1.getY(), cross_width,
                // cross_height, this);

                // }

        }

        @Override
        public void mouseClicked(MouseEvent e) {
                mousec = true;
                mousex = MouseInfo.getPointerInfo().getLocation().x;
                mousey = MouseInfo.getPointerInfo().getLocation().y;
                System.out.println(mousex + "," + mousey + "," + nturn);
                if (((Rectangle) box1).contains(mousex, mousey)) {
                        b1 = false;
                        if (iscircle) {
                                System.out.println("Circle");
                                b1c = true;
                        } else if (iscross) {
                                System.out.println("yo");
                                b1fc = false;
                                // b1fc = false;

                        }

                }
                if (((Rectangle) box2).contains(mousex, mousey)) {
                        b2c = true;

                }
                if (((Rectangle) box3).contains(mousex, mousey)) {
                        b3 = true;
                        System.out.println(b3);
                }
                if (((Rectangle) box4).contains(mousex, mousey)) {
                        b4 = true;
                        System.out.println(b4);
                }
                if (((Rectangle) box5).contains(mousex, mousey)) {
                        b5 = true;
                        System.out.println(b5);
                }
                if (((Rectangle) box6).contains(mousex, mousey)) {
                        b6 = true;
                        System.out.println(b6);
                }
                if (((Rectangle) box7).contains(mousex, mousey)) {
                        b7 = true;
                        System.out.println(b7);
                }
                if (((Rectangle) box8).contains(mousex, mousey)) {
                        b8 = true;
                        System.out.println(b8);
                }
                if (((Rectangle) box9).contains(mousex, mousey)) {
                        b9 = true;
                        System.out.println(b9);
                }
                turn();

                repaint();

        }

        @Override
        public void mousePressed(MouseEvent e) {
                // TODO Auto-generated method stub

        }

        @Override
        public void mouseReleased(MouseEvent e) {
                // TODO Auto-generated method stub

        }

        @Override
        public void mouseEntered(MouseEvent e) {
                // TODO Auto-generated method stub

        }

        @Override
        public void mouseExited(MouseEvent e) {
                // TODO Auto-generated method stub

        }

        @Override
        public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub

        }

        public static void main(String[] args) throws Exception {
                Tic_Tac_Toe t = new Tic_Tac_Toe();
                JFrame f = new JFrame();

                f.add(t);
                f.addMouseListener(t);

                f.setTitle("Tic Tac Toe ");
                f.setBackground(Color.WHITE);

                f.setSize(width, height);
                // if (iscircle && mousex >= 482 && mousex <= 792 && mousey >= 100 && mousey <=
                // 410) {
                // // g.setColor(Color.CYAN);
                // f.getContentPane().setBackground(Color.CYAN);

                // } else if (iscross && mousex >= 482 && mousex <= 792 && mousey >= 100 &&
                // mousey <= 410) {
                // // g.setColor(Color.RED);
                // f.getContentPane().setBackground(Color.RED);

                // } else {
                // // g.setColor(Color.white);

                // }
                f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                f.setVisible(true);

        }

}
