//Зенько Егор Игоревич
//2 курс, 9 группа
//2 лабораторная

// Импортируются классы, используемые в приложении
// Импортируются классы, используемые в приложении
import java.awt.BorderLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JRadioButton;

@SuppressWarnings("serial")
public class MainFrame extends JFrame {
    private static final int WIDTH = 480;
    private static final int HEIGHT = 340;

    private ButtonGroup radioButtons = new ButtonGroup();
    private Box hboxFormulaType = Box.createHorizontalBox();

    private int functionID = 1;

    // Формула №1 (Вариант А, №2)
    public Double calculate1(Double x, Double y, Double z) {
        double numerator = 1.0 / Math.sqrt(x)
                + Math.cos(Math.exp(y))
                + Math.cos(Math.pow(z, 2));
        double denominator = Math.cbrt(
                Math.log(Math.pow(1.0 + z, 2))
                        + Math.sqrt(Math.exp(Math.cos(y)) + Math.pow(Math.sin(Math.PI * x), 2))
        );
        return numerator / denominator;
    }

    // Формула №2 (Вариант А, №2)
    public Double calculate2(Double x, Double y, Double z) {
        return Math.pow(y + Math.pow(x, 3), 1.0 / z) / Math.log(z);
    }

    private void addRadioButton(String buttonName, final int functionID) {
        JRadioButton button = new JRadioButton(buttonName);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                MainFrame.this.functionID = functionID;
            }
        });
        radioButtons.add(button);
        hboxFormulaType.add(button);
    }

    public MainFrame() {
        super("Вычисление функций");
        setSize(WIDTH, HEIGHT);
        Toolkit kit = Toolkit.getDefaultToolkit();
        setLocation((kit.getScreenSize().width - WIDTH) / 2,
                (kit.getScreenSize().height - HEIGHT) / 2);

        // 1. Выбор формулы
        hboxFormulaType.add(Box.createHorizontalGlue());
        addRadioButton("<html>f<sub>1</sub>(x, y, z)</html>", 1);
        hboxFormulaType.add(Box.createHorizontalStrut(20));
        addRadioButton("<html>f<sub>2</sub>(x, y, z)</html>", 2);
        radioButtons.setSelected(
                radioButtons.getElements().nextElement().getModel(), true);
        hboxFormulaType.add(Box.createHorizontalGlue());

        Box contentBox = Box.createVerticalBox();
        contentBox.add(Box.createVerticalGlue());
        contentBox.add(hboxFormulaType);
        contentBox.add(Box.createVerticalGlue());

        getContentPane().add(contentBox, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        MainFrame frame = new MainFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}