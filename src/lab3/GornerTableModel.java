package lab3;
import javax.swing.table.AbstractTableModel;

@SuppressWarnings("serial")
public class GornerTableModel extends AbstractTableModel {
    private Double[] coefficients;
    private Double from;
    private Double to;
    private Double step;

    public GornerTableModel(Double from, Double to, Double step, Double[] coefficients) {
        this.from = from;
        this.to = to;
        this.step = step;
        this.coefficients = coefficients;
    }

    public Double getFrom() {
        return from;
    }

    public Double getTo() {
        return to;
    }

    public Double getStep() {
        return step;
    }

    @Override
    public int getColumnCount() {
        return 3;
    }

    @Override
    public int getRowCount() {
        return (int) Math.ceil((to - from) / step) + 1;
    }

    private double calculateHorner(double x) {
        double result = 0.0;
        for (Double coeff : coefficients) {
            result = result * x + coeff;
        }
        return result;
    }

    @Override
    public Object getValueAt(int row, int col) {
        double x = from + step * row;
        switch (col) {
            case 0:
                return x;
            case 1:
                return calculateHorner(x);
            default:
                return calculateHorner(x) > 0;
        }
    }

    @Override
    public String getColumnName(int col) {
        switch (col) {
            case 0:
                return "Значение X";
            case 1:
                return "Значение многочлена";
            default:
                return "Значение больше нуля?";
        }
    }

    @Override
    public Class<?> getColumnClass(int col) {
        if (col == 2) {
            return Boolean.class;
        }
        return Double.class;
    }
}
