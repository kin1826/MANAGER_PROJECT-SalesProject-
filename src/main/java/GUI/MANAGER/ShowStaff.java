package GUI.MANAGER;

import FUNCTION.ActionClick;
import FUNCTION.ShowItemControl;
import Hibernate.Bill;
import Hibernate.Staff;
import com.toedter.calendar.JDateChooser;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.axis.DateAxis;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.time.Day;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ShowStaff extends JPanel {
    JButton btnAddStaff = new JButton("Thêm nhân viên mới");
    JLabel lbSumStaff = new JLabel();

    ActionClick actionClick;

    public ShowStaff(JFrame frame, ActionClick actionClick) {
        this.actionClick = actionClick;
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }

    public void loadStaff() {
        removeAll();

        List<Staff> staffList = ShowItemControl.getAllStaff();

        JPanel panelStaffs = new JPanel();
        panelStaffs.setLayout(new BoxLayout(panelStaffs, BoxLayout.Y_AXIS));
        JScrollPane scrollPaneStaffs = new JScrollPane(panelStaffs);

        for (Staff staff : staffList) {
            JPanel panelStaff = new JPanel();
            panelStaff.setLayout(new BorderLayout(5, 5));
            panelStaff.setPreferredSize(new Dimension(0, 70));
            panelStaff.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
//            panelStaff.setMinimumSize(new Dimension(Integer.MAX_VALUE, 50));
            panelStaff.setOpaque(true);
            panelStaff.setBackground(Color.LIGHT_GRAY);
            panelStaff.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 20));

            JLabel staffName = new JLabel(staff.getName() + " (" +staff.getPosition() +")");
            staffName.setForeground(Color.BLACK);
            staffName.setFont(new Font("Arial", Font.BOLD, 20));
            JLabel staffSex = new JLabel(staff.getSex());
            staffSex.setForeground(Color.BLACK);
            staffSex.setFont(new Font("Arial", Font.BOLD, 14));

            panelStaff.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    if (actionClick != null) {
                        actionClick.getStaffClick(staff);
                    }
                }
            });

            panelStaff.add(staffName, BorderLayout.CENTER);
            panelStaff.add(staffSex, BorderLayout.SOUTH);

            panelStaffs.add(panelStaff);
            panelStaffs.add(Box.createVerticalStrut(10));
        }

        lbSumStaff.setText("Tổng số nhân viên: " + staffList.size());

        add(btnAddStaff, BorderLayout.NORTH);
        add(scrollPaneStaffs, BorderLayout.CENTER);
        add(lbSumStaff, BorderLayout.SOUTH);
    }

    public void loadIncome() {
        removeAll();

        JPanel panelTop = new JPanel();
        panelTop.setLayout(new GridLayout(1, 3, 20, 20));
        panelTop.setPreferredSize(new Dimension(0, 130));
        panelTop.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        //left
        JPanel panelSumBillDay = new JPanel();
        panelSumBillDay.setLayout(new BorderLayout(10, 10));
        panelSumBillDay.setOpaque(true);
        panelSumBillDay.setBackground(Color.LIGHT_GRAY);
        panelSumBillDay.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDate(new Date()); // Mặc định là hôm nay

        JLabel lbCountBillDay = new JLabel();
        lbCountBillDay.setForeground(Color.BLACK);
        lbCountBillDay.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel lbSumBillDay = new JLabel();
        lbSumBillDay.setForeground(Color.BLACK);
        lbSumBillDay.setFont(new Font("Arial", Font.BOLD, 12));

        Runnable updateBillInfoDay = () -> {
            LocalDate localDate = dateChooser.getDate().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
            int[] result = ShowItemControl.getSumOfBillByDay(localDate);
            lbCountBillDay.setText("Tổng số bill trong ngày " + localDate + ": " + result[0]);
            lbSumBillDay.setText("Giá trị: " + result[1]);

            repaint();
            revalidate();
        };

        updateBillInfoDay.run();

        dateChooser.addPropertyChangeListener("date", evt -> updateBillInfoDay.run());

        panelSumBillDay.add(dateChooser, BorderLayout.NORTH);
        panelSumBillDay.add(lbCountBillDay, BorderLayout.CENTER);
        panelSumBillDay.add(lbSumBillDay, BorderLayout.SOUTH);

        //right
        JPanel panelSumBillMonth = new JPanel();
        panelSumBillMonth.setLayout(new BorderLayout(10, 10));
        panelSumBillMonth.setOpaque(true);
        panelSumBillMonth.setBackground(Color.LIGHT_GRAY);
        panelSumBillMonth.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));


        JDateChooser dateChooserMonth = new JDateChooser();
        dateChooserMonth.setDate(new Date()); // Mặc định là hôm nay

        JLabel lbCountBillMonth = new JLabel();
        lbCountBillMonth.setForeground(Color.BLACK);
        lbCountBillMonth.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel lbSumBillMonth = new JLabel();
        lbSumBillMonth.setForeground(Color.BLACK);
        lbSumBillMonth.setFont(new Font("Arial", Font.BOLD, 12));

// Hàm cập nhật thống kê theo tháng
        Runnable updateBillInfoMonth = () -> {
            LocalDate localDate = dateChooserMonth.getDate().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
            String monthStr = localDate.getYear() + "-" + String.format("%02d", localDate.getMonthValue());

            int[] result = ShowItemControl.getSumOfBillByMonth(monthStr);
            lbCountBillMonth.setText("Tổng số bill trong tháng " + monthStr + ": " + result[0]);
            lbSumBillMonth.setText("Giá trị: " + result[1]);

            repaint();
            revalidate();
        };

        updateBillInfoMonth.run();

        dateChooserMonth.addPropertyChangeListener("date", evt -> updateBillInfoMonth.run());

        panelSumBillMonth.add(dateChooserMonth, BorderLayout.NORTH);
        panelSumBillMonth.add(lbCountBillMonth, BorderLayout.CENTER);
        panelSumBillMonth.add(lbSumBillMonth, BorderLayout.SOUTH);


        panelTop.add(panelSumBillDay);
        panelTop.add(panelSumBillMonth);

        //center
        JPanel panelCenter = new JPanel();
        panelCenter.setLayout(new BorderLayout(10, 10));
        panelCenter.setPreferredSize(new Dimension(0, 200));
        panelCenter.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        String[] columnNames = {"STT", "Nhân viên", "Khách hàng", "Bàn", "Thời gian", "Tổng tiền"};

        List<Bill> billList = ShowItemControl.getBillDone();
        Object[][] data = new Object[billList.size()][6];

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        for (int i = 0; i < billList.size(); i++) {
            Bill bill = billList.get(i);
            data[i][0] = i + 1;
            data[i][1] = bill.getId_staff();
            data[i][2] = bill.getId_cus();
            data[i][3] = bill.getId_table();
            String formattedDate = bill.getDate().format(formatter);
            data[i][4] = formattedDate;
            data[i][5] = bill.getSum();
        }

// Tạo bảng
        JTable table = new JTable(data, columnNames);
        resizeColumnWidth(table);
        JScrollPane scrollPane = new JScrollPane(table);
        JButton btnExport = new JButton("Xuất file Excel");
        btnExport.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Chọn nơi lưu file Excel");
            fileChooser.setSelectedFile(new java.io.File("doanhthu.xlsx"));
            int userSelection = fileChooser.showSaveDialog(null);

            if (userSelection == JFileChooser.APPROVE_OPTION) {
                String path = fileChooser.getSelectedFile().getAbsolutePath();
                if (!path.toLowerCase().endsWith(".xlsx")) {
                    path += ".xlsx";
                }
                exportTableToExcel(table, path);
            }
        });

        panelCenter.add(scrollPane, BorderLayout.CENTER);
        panelCenter.add(btnExport, BorderLayout.SOUTH);

        //bottom
        JPanel panelBottom = new JPanel();
        panelBottom.setLayout(new BorderLayout(10, 10));

        ChartPanel chartPanel = createRevenueChartPanel(billList, 400, 300);
        panelBottom.add(chartPanel, BorderLayout.CENTER);

        add(panelTop, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);

        repaint();
        revalidate();
    }

    public static void resizeColumnWidth(JTable table) {
        final TableColumnModel columnModel = table.getColumnModel();
        for (int column = 0; column < table.getColumnCount(); column++) {
            int width = 50; // Minimum width
            for (int row = 0; row < table.getRowCount(); row++) {
                TableCellRenderer renderer = table.getCellRenderer(row, column);
                Component comp = table.prepareRenderer(renderer, row, column);
                width = Math.max(comp.getPreferredSize().width + 10, width);
            }
            if (width > 300) width = 300; // max width to prevent too wide columns
            columnModel.getColumn(column).setPreferredWidth(width);
        }
    }

    public static Map<LocalDate, Integer> aggregateRevenuePerDay(List<Bill> bills) {
        Map<LocalDate, Integer> revenueMap = new TreeMap<>();

        for (Bill bill : bills) {
            LocalDate localDate = bill.getDate().toLocalDate();

            revenueMap.put(localDate, revenueMap.getOrDefault(localDate, 0) + bill.getSum());
        }

        return revenueMap;
    }

    public static ChartPanel createRevenueChartPanel(List<Bill> bills, int width, int height) {
        Map<LocalDate, Integer> data = aggregateRevenuePerDay(bills);

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        for (Map.Entry<LocalDate, Integer> entry : data.entrySet()) {
            String dateStr = entry.getKey().format(formatter);
            Integer revenue = entry.getValue();

            dataset.addValue(revenue, "Doanh thu", dateStr);
        }

        JFreeChart barChart = ChartFactory.createBarChart(
                "Doanh thu theo ngày",
                "Ngày",
                "Doanh thu (VNĐ)",
                dataset,
                PlotOrientation.VERTICAL,
                false, true, false);

        // Xoay nhãn trục X nếu cần để dễ đọc
        CategoryAxis domainAxis = barChart.getCategoryPlot().getDomainAxis();
        domainAxis.setCategoryLabelPositions(CategoryLabelPositions.UP_45);

        CategoryPlot plot = barChart.getCategoryPlot();
        BarRenderer renderer = (BarRenderer) plot.getRenderer();

        renderer.setMaximumBarWidth(0.1);

        ChartPanel chartPanel = new ChartPanel(barChart);
        chartPanel.setPreferredSize(new java.awt.Dimension(width, height));

        return chartPanel;
    }

    public static void exportTableToExcel(JTable table, String filePath) {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Dữ liệu bảng");

            TableModel model = table.getModel();

            // Tạo dòng header
            Row headerRow = sheet.createRow(0);
            for (int col = 0; col < model.getColumnCount(); col++) {
                Cell cell = headerRow.createCell(col);
                cell.setCellValue(model.getColumnName(col));
            }

            // Tạo các dòng dữ liệu
            for (int row = 0; row < model.getRowCount(); row++) {
                Row excelRow = sheet.createRow(row + 1);
                for (int col = 0; col < model.getColumnCount(); col++) {
                    Cell cell = excelRow.createCell(col);

                    Object value = model.getValueAt(row, col);
                    if (value instanceof Number) {
                        cell.setCellValue(((Number) value).doubleValue());
                    } else if (value != null) {
                        cell.setCellValue(value.toString());
                    }
                }
            }

            // Tự động chỉnh kích thước cột theo nội dung
            for (int col = 0; col < model.getColumnCount(); col++) {
                sheet.autoSizeColumn(col);
            }

            // Ghi file ra ổ đĩa
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }

            JOptionPane.showMessageDialog(null, "Xuất file Excel thành công: " + filePath);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Lỗi khi xuất file Excel: " + e.getMessage());
        }
    }
}
