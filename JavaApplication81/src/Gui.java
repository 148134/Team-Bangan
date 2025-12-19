
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.Timer;


public class Gui extends JFrame implements ActionListener {

    Stack stack = new Stack(10);

    JTextField input;
    JLabel[] cells;
    JLabel topArrow, bg, glass, spoon, fork, pot, sir, hat;
    JComboBox<String> note;
    JButton push, pop, peek, exit, crud, size;
    JRadioButton duplicate;

    static final int CELL_X = 180;
    static final int BASE_Y = 570;
    static final int CELL_H = 40;
    static final int SPEED = 4;

    boolean animating = false;
    boolean crudRunning = false;

    ImageIcon resizeIcon(String path, int width, int height) {
        ImageIcon icon = new ImageIcon(getClass().getResource(path));
        Image img = icon.getImage().getScaledInstance(
                width, height, Image.SCALE_SMOOTH
        );
        return new ImageIcon(img);
    }
    ImageIcon plateNormal = resizeIcon("unbroken.png", 400, 55);
    ImageIcon plateBroken = resizeIcon("broken.png", 400, 55);
    ImageIcon table = resizeIcon("kitchen.jpg", 1050, 780);
    ImageIcon gl = resizeIcon("glass.png", 140, 200);
    ImageIcon sp = resizeIcon("spoon.png", 350, 170);
    ImageIcon fr = resizeIcon("fork.png", 350, 200);
    ImageIcon pt = resizeIcon("kaldero.png", 250, 250);
    ImageIcon sr = resizeIcon("sir.png", 800, 700);
    ImageIcon ht = resizeIcon("santa.png", 115, 105);

    short[] temp = new short[10];
    short[] duplicate_temp = new short[10];

    int inx = 0;
    int inx1 = 0;

    Gui() {
        setLayout(null);

        JLabel lbl = new JLabel("Enter Value:");
        lbl.setForeground(Color.white);
        lbl.setBounds(785, 30, 100, 20);
        add(lbl);

        input = new JTextField();
        input.setBounds(780, 55, 100, 25);
        add(input);

        String[] item = {"search", "update", "delete"};

        push = new JButton("PUSH");
        pop = new JButton("POP");
        peek = new JButton("PEEK");
        note = new JComboBox<>(item);
        crud = new JButton("Enter");
        exit = new JButton("EXIT");
        size = new JButton("SIZE");
        duplicate = new JRadioButton("No Duplicate");
        bg = new JLabel(table);
        JLabel kaon = new JLabel("'HAPAG ng, ");
        JLabel kaon2 = new JLabel("Team BANGAN'");
        glass = new JLabel(gl);
        spoon = new JLabel(sp);
        fork = new JLabel(fr);
        pot = new JLabel(pt);
        sir = new JLabel(sr);
        hat = new JLabel(ht);

        push.setBounds(780, 100, 100, 30);
        size.setBounds(890, 100, 100, 30);
        pop.setBounds(780, 140, 100, 30);
        peek.setBounds(780, 180, 100, 30);
        note.setBounds(780, 245, 100, 20);
        crud.setBounds(780, 265, 100, 30);
        exit.setBounds(780, 305, 100, 30);

        bg.setBounds(0, 0, 1050, 780);
        sir.setBounds(-30, -333, 1000, 1000);
        glass.setBounds(550, 400, 300, 200);
        spoon.setBounds(450, 525, 300, 200);
        fork.setBounds(10, 500, 300, 200);
        duplicate.setBounds(890, 58, 100, 20);
        pot.setBounds(30, 325, 250, 250);
        hat.setBounds(420, -97, 400, 300);
        kaon.setBounds(60, 20, 800, 200);
        kaon2.setBounds(150, 100, 800, 200);

        kaon.setFont(new Font("SansSerif", Font.BOLD, 40));
        kaon.setForeground(Color.darkGray);

        kaon2.setFont(new Font("Serif", Font.BOLD, 60));
        kaon2.setForeground(Color.DARK_GRAY);
        add(push);
        add(size);
        add(pop);
        add(peek);
        add(note);
        add(crud);
        add(exit);
        add((duplicate));

        add(glass);
        add(spoon);

        add(fork);

        push.addActionListener(this);
        pop.addActionListener(this);
        peek.addActionListener(this);
        crud.addActionListener(this);
        exit.addActionListener(this);
        size.addActionListener(this);

        ActionListener lockListener = e -> {
            duplicate.setEnabled(false);
        };
        duplicate.addActionListener(lockListener);
        cells = new JLabel[10];
        int y = BASE_Y;

        for (int i = 0; i < 10; i++) {
            cells[i] = new JLabel(plateNormal);
            cells[i].setBounds(CELL_X, y, 400, 60);
            cells[i].setHorizontalTextPosition(SwingConstants.CENTER);
            cells[i].setVerticalTextPosition(SwingConstants.CENTER);

            cells[i].setForeground(Color.RED);
            cells[i].setVisible(false);

            y -= CELL_H;
        }

        for (int i = 10 - 1; i >= 0; i--) {
            add(cells[i]);
        }
        add(kaon);
        add(kaon2);
        topArrow = new JLabel("← TOP");
        topArrow.setForeground(Color.magenta);
        topArrow.setVisible(false);
        add(topArrow);
        add(hat);
        add(sir);
        add(pot);
        add(bg);

    }

    void animateMove(JLabel field, int fromY, int toY, Runnable done) {

        Timer timer = new Timer(10, null);
        field.setLocation(CELL_X, fromY);
        animating = true;

        timer.addActionListener(e -> {
            int y = field.getY();

            if (y == toY) {
                timer.stop();
                animating = false;
                if (done != null) {
                    done.run();
                }
                return;
            }

            field.setLocation(CELL_X, y + (y < toY ? SPEED : -SPEED));
        });

        timer.start();
    }

    void animateMove1(JLabel field, int fromY, int toY, Runnable done) {

        Timer timer = new Timer(10, null);
        field.setLocation(CELL_X, 50);
        animating = true;

        timer.addActionListener(e -> {
            int y = field.getY();

            if (y == toY) {
                timer.stop();
                animating = false;
                if (done != null) {
                    done.run();
                }
                return;
            }

            field.setLocation(CELL_X, y + (y < toY ? SPEED : -SPEED));
        });

        timer.start();
    }

    void animatedPop(Runnable afterPop) {
        if (stack.empty()) {
            if (afterPop != null) {
                afterPop.run();
            }
            return;
        }

        JLabel cell = cells[stack.top];
        int fromY = cell.getY();
        int toY = BASE_Y + CELL_H;

        animateMove(cell, fromY, toY, () -> {
            temp[inx++] = stack.pop();
            cell.setText("");
            cell.setVisible(false);
            updateTopArrow();
            if (afterPop != null) {
                afterPop.run();
            }
        });
    }

    void updateTopArrow() {
        if (stack.empty()) {
            topArrow.setVisible(false);
            duplicate.setEnabled(true);
            return;
        }
        topArrow.setBounds(590, BASE_Y - (stack.top * CELL_H), 50, 30);
        topArrow.setVisible(true);
    }

    void animatedSearch(short key) {

        if (stack.empty()) {
            JOptionPane.showMessageDialog(this, key + " NOT FOUND");
            restore();
            return;
        }

        if (stack.peek() == key) {
            JOptionPane.showMessageDialog(this, key + " FOUND");
            restore();
            return;
        }

        animatedPop(() -> new Timer(300, e -> {
            ((Timer) e.getSource()).stop();
            animatedSearch(key);
        }).start());
    }

    void animatedUpdate(short key) {

        if (stack.empty()) {
            JOptionPane.showMessageDialog(this, key + " NOT FOUND");
            restore();
            return;
        }

        if (stack.peek() == key) {
            String inp = JOptionPane.showInputDialog(this, "Enter new value");
            
            if (inp == null) {
                restore();
                return;
            }

            try {
                short newVal = Short.parseShort(inp);
                if (duplicate.isSelected()) {
                    boolean dp = duplicate_search(newVal);
                    if (dp == true) {
                        JOptionPane.showMessageDialog(this, "Duplicate");
                        restore();
                        return;
                    }

                }
                JLabel cell = cells[stack.top];
                
                animateMove(cell, cell.getY(), BASE_Y + CELL_H, () -> {
                    cells[stack.top].setText("");

                    stack.pop();
                    stack.push(newVal);

                });

                animateMove(cell, BASE_Y + CELL_H, cell.getY(), () -> {
                    cell.setIcon(plateNormal);

                    cells[stack.top].setText("");
                    cells[stack.top].setText("   " + newVal);
                });
                JOptionPane.showMessageDialog(this, key + " UPDATED");
                updateTopArrow();

                restore();
            } catch (NumberFormatException ex) {
                restore();
            }
            return;
        }

        animatedPop(() -> new Timer(300, e -> {
            ((Timer) e.getSource()).stop();
            animatedUpdate(key);
        }).start());
    }

    void animatedDelete(short key) {

        if (stack.empty()) {
            JOptionPane.showMessageDialog(this, key + " NOT FOUND");
            restore();
            return;
        }

        if (stack.peek() == key) {
            JLabel cell = cells[stack.top];
            cells[stack.top].setIcon(plateBroken);
            animateMove(cell, cell.getY(), BASE_Y + CELL_H, () -> {
                cells[stack.top].setText("");

                stack.pop();

                cells[stack.top + 1].setVisible(false);

            });

            JOptionPane.showMessageDialog(this, key + " DELETED");
            cells[stack.top + 1].setIcon(plateNormal);
            restore();
            return;
        }

        animatedPop(() -> new Timer(300, e -> {
            ((Timer) e.getSource()).stop();
            animatedDelete(key);

        }).start());
    }

    public void actionPerformed(ActionEvent e) {

        if (animating || crudRunning) {
            return;
        }
        //PUSHHHHHHHH 
        if (e.getSource() == push) {
            duplicate.setEnabled(false);
            
            
            if (stack.full()) {
                JOptionPane.showMessageDialog(this, "Stack is Full");
                return;
            }
            
            
            
            if (input.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter a Value");
                return;
            }

            
            
            try {
                
                
                
                
                short v = Short.parseShort(input.getText());

                if (duplicate.isSelected()) {
                    boolean dp = duplicate_search(v);
                    if (dp == true) {
                        JOptionPane.showMessageDialog(this, "Duplicate");
                        return;
                    }
                }
                
                
                
                JLabel cell = cells[stack.top + 1];
                cell.setIcon(plateNormal);
                cell.setVisible(true);
                cell.setText("   " + v);

                int startY = BASE_Y + CELL_H;
                int endY = BASE_Y - ((stack.top + 1) * CELL_H);

                animateMove1(cell, startY, endY, () -> {
                    
                    //Mao ni si push
                    stack.push(v);
                    
                    
                    updateTopArrow();

                });
                
                
                
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input");
                crudRunning = false;
            }
            input.setText("");

        }//POOOOOOOOOOPPPPPP 
        
        
        
        else if (e.getSource() == pop) {

            if (!stack.empty()) {
                JLabel cell = cells[stack.top];
                cell.setIcon(plateBroken);
                animateMove(cell, cell.getY(), BASE_Y + CELL_H, () -> {

                    cell.setText("");
                    
                    
                    
                    //Mao ni ang pop
                    stack.pop();
                    
                    
                    
                    
                    updateTopArrow();
                    cell.setVisible(false);

                });

            } else {
                JOptionPane.showMessageDialog(this, "Stack is Empty");
                duplicate.setEnabled(true);

            }
            
            
            
            
            //PEEKKKKKK
        } else if (e.getSource() == peek) {
            if (!stack.empty()) {
                
                
                //mao ni ang peek
                JOptionPane.showMessageDialog(this, "TOP = " + stack.peek());
                
            } else {
                duplicate.setEnabled(true);
                JOptionPane.showMessageDialog(this, "Stack is Empty");
            }
            
            
            
            
        } else if (e.getSource() == crud) {

            if (stack.empty()) {
                JOptionPane.showMessageDialog(this, "Stack is Empty");
                duplicate.setEnabled(true);
                return;
            }
            if (input.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter a Value");
                return;
            }

            try {
                short key = Short.parseShort(input.getText());
                inx = 0;
                inx1 = 0;
                crudRunning = true;

                String action = note.getSelectedItem().toString();

                if (action.equals("search")) {
                    animatedSearch(key);
                } else if (action.equals("update")) {
                    animatedUpdate(key);
                } else if (action.equals("delete")) {
                    animatedDelete(key);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input");
                crudRunning = false;
            }
        } else if (e.getSource() == exit) {
            int choice = JOptionPane.showConfirmDialog(
                    this, "Ayaw mo na JO?", "exit", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        } else if (e.getSource() == size) {

            JOptionPane.showMessageDialog(this, stack.size() + " Plates");
        }
    }

    void restore() {

        if (inx == 0) {
            crudRunning = false;
            updateTopArrow();
            return;
        }

        short v = temp[--inx];

        JLabel cell = cells[stack.top + 1];
        cell.setVisible(true);
        int startY = BASE_Y + CELL_H;
        int endY = BASE_Y - ((stack.top + 1) * CELL_H);

        animateMove(cell, startY, endY, () -> {

            stack.push(v);
            cells[stack.top].setText("   " + v);

            updateTopArrow();

            new Timer(300, e -> {
                ((Timer) e.getSource()).stop();
                restore();
            }).start();
        });
    }

    boolean duplicate_search(short key) {
        if (stack.empty()) {
            return false;
        }

        inx1 = 0;
        boolean found = false;

        while (!stack.empty()) {
            short topVal = stack.pop();
            duplicate_temp[inx1++] = topVal;

            if (topVal == key) {
                found = true;
                break;
            }
        }
        while (inx1 > 0) {
            stack.push(duplicate_temp[--inx1]);
        }
        return found;
    }
}