import java.util.Random;
import java.awt.EventQueue;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Main extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public static int LENGTH = 800;
    public static int startPosition = 30; // the start position of 3x3 4x4 button etc.
    public static int boundDistance = 115; // the distance between 3x3 4x4 button etc.

    public static boolean playFlag = false; // If you are playing.
    public static boolean endGame = false; // If you complete the puzzle.
    public static boolean isStart = false; // When you move first number it will start to time.

    public static int nx, ny, distance, size;
    // nx: blank position X
    // ny: blank position Y
    // distance: the distance between button.
    // size: the side length of button.

    public static int step = 0;
    public static long startTime, endTime, time;

    public static int randMin = 450;
    public static int randMax = 600;

    public static int originalFontSize = 75;

    JButton[] setButton = new JButton[11];
    JButton[][] btnNewButton = new JButton[101][101];


    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Main frame = new Main();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    // Is game completed?
    public boolean completeGame(JButton[][] result)
    {
        boolean flag = true;
        for (int i = 1; i <= size; i++)
        {
            for (int j = 1; j <= size; j++)
            {
                if(playFlag)
                {
                    if (i == size && j == size && Integer.valueOf(result[i][j].getText()) != 0)
                    {
                        flag = false;
                    }
                    else if ((i != size || j != size) && Integer.valueOf(result[i][j].getText()) != (i - 1) * size + j)
                    {
                        flag = false;
                    }
                }
            }
        }
        endTime = System.currentTimeMillis() / 1000;
        time = endTime - startTime;
        if (flag)
        {
            playFlag = false;
            endGame = true;
            result[size][size].show();
            result[size][size].setText("重");
            result[size][size].setFont(new Font("宋体", Font.BOLD, (int)(originalFontSize - (size - 3) * 5)));
            JOptionPane.showMessageDialog(contentPane, "已完成！ 所用步数：" + step + "步，耗时：" + time + "s");
        }
        return flag;
    }

    // Move button
    public void changePos(int x, int y, JButton[][] button, boolean play)
    {
        Rectangle rectangle = button[y][x].getBounds();
        if (x != nx && y != ny)
        {
            return;
        }
        if (playFlag)
        {
            if (x == nx)
            {
                int boxDistance = ny - y;
                if (play)
                {
                    if (!isStart)
                    {
                        isStart = true;
                        startTime = System.currentTimeMillis() / 1000;
                    }
                    step++;
                }

                for (int i = 0; i <= Math.abs(boxDistance); i++)
                {
                    if (boxDistance > 0)
                    {
                        if (i == Math.abs(boxDistance))
                        {
                            button[ny - i][x].setText("0");
                            button[ny - i][x].hide();
                        }
                        else
                        {
                            button[ny - i][x].setText(button[ny - i - 1][x].getText());
                            button[ny - i][x].show();
                        }
                    }
                    else if (boxDistance < 0)
                    {
                        if (i == Math.abs(boxDistance))
                        {
                            button[ny + i][x].setText("0");
                            button[ny + i][x].hide();
                        }
                        else
                        {
                            button[ny + i][x].setText(button[ny + i + 1][x].getText());
                            button[ny + i][x].show();
                        }
                    }
                }
                ny = y;
                if (play)
                {
                    time = System.currentTimeMillis() / 1000 - startTime;
                    setTitle("数字华容道  用时："+ time + "s  步数：" + step + "步");
                    completeGame(button);
                }
            }
            else if (y == ny)
            {
                int boxDistance = nx - x;
                if (play)
                {
                    if (!isStart)
                    {
                        isStart = true;
                        startTime = System.currentTimeMillis() / 1000;
                    }
                    step++;
                }

                for (int i = 0; i <= Math.abs(boxDistance); i++)
                {
                    if (boxDistance > 0)
                    {
                        if (i == Math.abs(boxDistance))
                        {
                            button[y][nx - i].setText("0");
                            button[y][nx - i].hide();
                        }
                        else
                        {
                            button[y][nx - i].setText(button[y][nx - i - 1].getText());
                            button[y][nx - i].show();
                        }
                    }
                    else if (boxDistance < 0)
                    {
                        if (i == Math.abs(boxDistance))
                        {
                            button[y][nx + i].setText("0");
                            button[y][nx + i].hide();
                        }
                        else
                        {
                            button[y][nx + i].setText(button[y][nx + i + 1].getText());
                            button[y][nx + i].show();
                        }
                    }
                }
                nx = x;
                if (play)
                {
                    time = System.currentTimeMillis() / 1000 - startTime;
                    setTitle("数字华容道  用时："+ time + "s  步数：" + step + "步");
                    completeGame(button);
                }
            }
        }
        contentPane.updateUI();
    }

    public void hideButton()
    {
        for(int i = 0; i < setButton.length; i++)
        {
            if (setButton[i] != null)
                setButton[i].hide();
        }
    }

    public void showButton()
    {
        for(int i = 0; i < setButton.length; i++)
        {
            if (setButton[i] != null)
                setButton[i].show();
        }
    }


    // generate button
    public void generateButton(int num)
    {
        nx = num;
        ny = num;
        size = num;
        distance = LENGTH / num;
        for (int i = 1; i <= num; i++)
        {
            for (int j = 1; j <= num; j++)
            {
                final int k = i, q = j;
                if(i * j == num * num)
                {
                    btnNewButton[i][j] = new JButton("开");
                    btnNewButton[i][j].setFont(new Font("宋体", Font.BOLD, (int)(originalFontSize - (size - 3) * 5)));
                    btnNewButton[i][j].addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            if (endGame && !playFlag)
                            {
                                showButton();
                                endGame = false;
                                playFlag = false;
                                startTime = System.currentTimeMillis() / 1000;
                                step = 0;
                                isStart = false;
                                for (int o = 1; o <= num; o++)
                                {
                                    for (int l = 1; l <= num; l++)
                                    {
                                        contentPane.remove(btnNewButton[o][l]);
                                    }
                                }
                            }
                            else if (playFlag)
                            {
                                changePos(q, k, btnNewButton, true);
                            }
                            else {
                                btnNewButton[k][q].hide();
                                btnNewButton[k][q].setText("0");
                                btnNewButton[k][q].setFont(new Font("宋体", Font.BOLD, (int)(originalFontSize - (size - 3) * 5)));
                                startTime = System.currentTimeMillis() / 1000;
                                step = 0;
                                playFlag = true;
                                Random rand = new Random();
                                int randStep = rand.nextInt(randMin * size, randMax * size);
                                for (int i = 0; i < randStep; i++)
                                {
                                    int randX = rand.nextInt(1, size + 1);
                                    int randY = rand.nextInt(1, size + 1);
                                    changePos(randX, randY, btnNewButton, false);
                                }
                            }
                        }
                    });
                }
                else
                {
                    btnNewButton[i][j] = new JButton(String.valueOf((i - 1) * num + j));
                    btnNewButton[i][j].setFont(new Font("宋体", Font.BOLD, (int)(originalFontSize - (size - 3) * 5)));
                    btnNewButton[i][j].addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            if(!endGame)
                                changePos(q, k, btnNewButton, true);
                        }
                    });
                }
                btnNewButton[i][j].setBounds((j - 1) * distance, (i - 1) * distance, distance, distance);
                contentPane.add(btnNewButton[i][j]);
            }
        }
        //contentPane.update(getGraphics());
        contentPane.updateUI();
    }

    // Create the frame.
    public Main() {
        setTitle("数字华容道");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, LENGTH + 16, LENGTH + 39);
        contentPane = new JPanel();

        setContentPane(contentPane);

        // Initialization
        for (int i = 0; i < 7; i++)
        {
            final int k = i;
            if (i == 6) i = 7;
            final int t = i;
            setButton[i] = new JButton((i+3) + "×" + (i+3));
            setButton[i].setBounds(10, startPosition + boundDistance * k, LENGTH - 20, 46);
            setButton[i].setFont(new Font("宋体", Font.BOLD, 25));
            setButton[i].addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (k == 6)
                        generateButton(t + 3);
                    else
                        generateButton(k + 3);
                    hideButton();
                }
            });
            contentPane.add(setButton[i]);
        }

        contentPane.setLayout(null);
    }
}
