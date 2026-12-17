//Зенько Егор Игоревич
//2 курс, 9 группа
//2 лабораторная

// Импортируются классы, используемые в приложении
// Импортируются классы, используемые в приложении
import java.awt.BorderLayout;
import java.awt.Toolkit;
import javax.swing.Box;
import javax.swing.JFrame;

@SuppressWarnings("serial")
public class MainFrame extends JFrame {
    private static final int WIDTH = 480;
    private static final int HEIGHT = 340;

    public MainFrame() {
        super("Вычисление функций");
        setSize(WIDTH, HEIGHT);
        Toolkit kit = Toolkit.getDefaultToolkit();
        setLocation((kit.getScreenSize().width - WIDTH) / 2,
                (kit.getScreenSize().height - HEIGHT) / 2);

        Box contentBox = Box.createVerticalBox();
        getContentPane().add(contentBox, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        MainFrame frame = new MainFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}