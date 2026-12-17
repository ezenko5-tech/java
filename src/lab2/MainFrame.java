package lab2;//Зенько Егор Игоревич
//2 курс, 9 группа
//2 лабораторная
import java.awt.BorderLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class MainFrame extends JFrame {
    private static final int WIDTH = 480;
    private static final int HEIGHT = 340;

    private JTextField textFieldX;
    private JTextField textFieldY;
    private JTextField textFieldZ;
    private JTextField textFieldRes;
    private JTextField textFieldSum;

    private ButtonGroup radioButtons = new ButtonGroup();
    private Box hboxFormulaType = Box.createHorizontalBox();

    private int functionID = 1;
    private Double sum = 0.0;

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
        button.setMaximumSize(button.getPreferredSize());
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
        hboxFormulaType.add(Box.createHorizontalStrut(30));
        addRadioButton("<html>f<sub>2</sub>(x, y, z)</html>", 2);
        radioButtons.setSelected(
                radioButtons.getElements().nextElement().getModel(), true);
        hboxFormulaType.add(Box.createHorizontalGlue());

        // 2. Поля ввода x, y, z
        JLabel labelForX = new JLabel("x:");
        textFieldX = new JTextField("0", 8);
        textFieldX.setMaximumSize(textFieldX.getPreferredSize());

        JLabel labelForY = new JLabel("y:");
        textFieldY = new JTextField("0", 8);
        textFieldY.setMaximumSize(textFieldY.getPreferredSize());

        JLabel labelForZ = new JLabel("z:");
        textFieldZ = new JTextField("0", 8);
        textFieldZ.setMaximumSize(textFieldZ.getPreferredSize());

        Box hboxVariables = Box.createHorizontalBox();
        hboxVariables.add(Box.createHorizontalGlue());
        hboxVariables.add(labelForX);
        hboxVariables.add(Box.createHorizontalStrut(5));
        hboxVariables.add(textFieldX);
        hboxVariables.add(Box.createHorizontalStrut(20));
        hboxVariables.add(labelForY);
        hboxVariables.add(Box.createHorizontalStrut(5));
        hboxVariables.add(textFieldY);
        hboxVariables.add(Box.createHorizontalStrut(20));
        hboxVariables.add(labelForZ);
        hboxVariables.add(Box.createHorizontalStrut(5));
        hboxVariables.add(textFieldZ);
        hboxVariables.add(Box.createHorizontalGlue());

        // 3. Поле вывода результата (res)
        JLabel labelForResult = new JLabel("res:");
        textFieldRes = new JTextField("0", 18);
        textFieldRes.setEditable(false);
        textFieldRes.setMaximumSize(textFieldRes.getPreferredSize());

        Box hboxResult = Box.createHorizontalBox();
        hboxResult.add(Box.createHorizontalGlue());
        hboxResult.add(labelForResult);
        hboxResult.add(Box.createHorizontalStrut(10));
        hboxResult.add(textFieldRes);
        hboxResult.add(Box.createHorizontalGlue());

        // 4. Кнопки вычисления и сброса полей
        JButton buttonCalc = new JButton("Вычислить");
        buttonCalc.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                try {
                    Double x = Double.parseDouble(textFieldX.getText());
                    Double y = Double.parseDouble(textFieldY.getText());
                    Double z = Double.parseDouble(textFieldZ.getText());
                    Double result = (functionID == 1)
                            ? calculate1(x, y, z)
                            : calculate2(x, y, z);

                    if (result.isNaN() || result.isInfinite()) {
                        JOptionPane.showMessageDialog(MainFrame.this,
                                "Невозможно вычислить функцию при заданных значениях переменных",
                                "Ошибка вычислений", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    textFieldRes.setText(result.toString());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(MainFrame.this,
                            "Ошибка в формате записи числа с плавающей точкой",
                            "Ошибочный формат числа", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        JButton buttonReset = new JButton("Очистить поля");
        buttonReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                textFieldX.setText("0");
                textFieldY.setText("0");
                textFieldZ.setText("0");
                textFieldRes.setText("0");
            }
        });

        Box hboxCalcButtons = Box.createHorizontalBox();
        hboxCalcButtons.add(Box.createHorizontalGlue());
        hboxCalcButtons.add(buttonCalc);
        hboxCalcButtons.add(Box.createHorizontalStrut(20));
        hboxCalcButtons.add(buttonReset);
        hboxCalcButtons.add(Box.createHorizontalGlue());

        // 5. Кнопки памяти (MC и M+)
        JButton buttonMC = new JButton("MC");
        buttonMC.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                sum = 0.0;
                textFieldSum.setText("0");
            }
        });

        JButton buttonMPlus = new JButton("M+");
        buttonMPlus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                Double currentRes = Double.parseDouble(textFieldRes.getText());
                sum += currentRes;
                textFieldSum.setText(sum.toString());
            }
        });

        Box hboxMemoryButtons = Box.createHorizontalBox();
        hboxMemoryButtons.add(Box.createHorizontalGlue());
        hboxMemoryButtons.add(buttonMC);
        hboxMemoryButtons.add(Box.createHorizontalStrut(30));
        hboxMemoryButtons.add(buttonMPlus);
        hboxMemoryButtons.add(Box.createHorizontalGlue());

        // 6. Поле вывода накопленной суммы (sum)
        JLabel labelForSum = new JLabel("sum:");
        textFieldSum = new JTextField("0", 18);
        textFieldSum.setEditable(false);
        textFieldSum.setMaximumSize(textFieldSum.getPreferredSize());

        Box hboxSum = Box.createHorizontalBox();
        hboxSum.add(Box.createHorizontalGlue());
        hboxSum.add(labelForSum);
        hboxSum.add(Box.createHorizontalStrut(10));
        hboxSum.add(textFieldSum);
        hboxSum.add(Box.createHorizontalGlue());

        // Сборка вертикальной коробки
        Box contentBox = Box.createVerticalBox();
        contentBox.add(Box.createVerticalGlue());
        contentBox.add(hboxFormulaType);
        contentBox.add(Box.createVerticalStrut(15));
        contentBox.add(hboxVariables);
        contentBox.add(Box.createVerticalStrut(15));
        contentBox.add(hboxResult);
        contentBox.add(Box.createVerticalStrut(15));
        contentBox.add(hboxCalcButtons);
        contentBox.add(Box.createVerticalStrut(15));
        contentBox.add(hboxMemoryButtons);
        contentBox.add(Box.createVerticalStrut(15));
        contentBox.add(hboxSum);
        contentBox.add(Box.createVerticalGlue());

        getContentPane().add(contentBox, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        MainFrame frame = new MainFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}