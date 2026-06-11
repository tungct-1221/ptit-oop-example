package com.ptit.gui;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import com.ptit.dao.SachDAO;
import com.ptit.dao.SachDAOImpl;
import com.ptit.model.Sach;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;
import java.util.List;

public class MainFrame extends JFrame {
    private final SachDAO sachDAO;

    private JTextField txtMaSach;
    private JTextField txtTenSach;
    private JTextField txtTheLoai;
    private JTextField txtGiaBan;
    
    private JTextField txtSearch;
    private JTable tblSach;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> tableSorter;

    private JButton btnHienThi;
    private JButton btnThem;
    private JButton btnCapNhat;
    private JButton btnXoa;
    private JButton btnReset;
    
    private JLabel lblStatus;

    private static final DecimalFormat CURRENCY_FORMAT = new DecimalFormat("#,##0");

    public MainFrame() {
        sachDAO = new SachDAOImpl();
        
        setTitle("Hệ thống Quản lý Sách Thư viện");
        setSize(950, 600);
        setMinimumSize(new Dimension(800, 480));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        try {
            FlatMacLightLaf.setup();
            UIManager.put("Button.arc", 6);
            UIManager.put("Component.arc", 6);
            UIManager.put("TextComponent.arc", 6);
        } catch (Exception e) {
            System.err.println("Không thể thiết lập FlatLaf: " + e.getMessage());
        }

        initComponents();
        setupEvents();
        
        hienThiDanhSach();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 15));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(245, 246, 250));

        JPanel headerPanel = new JPanel(new BorderLayout(5, 2));
        headerPanel.setOpaque(false);
        
        JLabel lblTitle = new JLabel("QUẢN LÝ THƯ VIỆN SÁCH", JLabel.LEFT);
        lblTitle.setFont(new Font("SF Pro Display", Font.BOLD, 22));
        lblTitle.setForeground(new Color(47, 54, 64));
        
        JLabel lblSubtitle = new JLabel("Hệ thống quản lý thông tin sách chuẩn OOP & JDBC", JLabel.LEFT);
        lblSubtitle.setFont(new Font("SF Pro Text", Font.PLAIN, 12));
        lblSubtitle.setForeground(new Color(127, 140, 141));
        
        headerPanel.add(lblTitle, BorderLayout.NORTH);
        headerPanel.add(lblSubtitle, BorderLayout.SOUTH);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel lblFormTitle = new JLabel("Thông tin chi tiết");
        lblFormTitle.setFont(new Font("SF Pro Text", Font.BOLD, 14));
        lblFormTitle.setForeground(new Color(47, 54, 64));
        lblFormTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(lblFormTitle);
        leftPanel.add(Box.createVerticalStrut(10));

        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setOpaque(false);
        fieldsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("SF Pro Text", Font.BOLD, 12);
        Color labelColor = new Color(116, 125, 140);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.35;
        JLabel lblMaSach = new JLabel("Mã Sách");
        lblMaSach.setFont(labelFont);
        lblMaSach.setForeground(labelColor);
        fieldsPanel.add(lblMaSach, gbc);

        gbc.gridx = 1; gbc.weightx = 0.65;
        txtMaSach = new JTextField();
        txtMaSach.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Ví dụ: MS001");
        txtMaSach.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
        fieldsPanel.add(txtMaSach, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.35;
        JLabel lblTenSach = new JLabel("Tên Sách");
        lblTenSach.setFont(labelFont);
        lblTenSach.setForeground(labelColor);
        fieldsPanel.add(lblTenSach, gbc);

        gbc.gridx = 1; gbc.weightx = 0.65;
        txtTenSach = new JTextField();
        txtTenSach.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Nhập tên sách...");
        txtTenSach.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
        fieldsPanel.add(txtTenSach, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.35;
        JLabel lblTheLoai = new JLabel("Thể Loại");
        lblTheLoai.setFont(labelFont);
        lblTheLoai.setForeground(labelColor);
        fieldsPanel.add(lblTheLoai, gbc);

        gbc.gridx = 1; gbc.weightx = 0.65;
        txtTheLoai = new JTextField();
        txtTheLoai.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Nhập thể loại...");
        txtTheLoai.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
        fieldsPanel.add(txtTheLoai, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.35;
        JLabel lblGiaBan = new JLabel("Giá Bán");
        lblGiaBan.setFont(labelFont);
        lblGiaBan.setForeground(labelColor);
        fieldsPanel.add(lblGiaBan, gbc);

        gbc.gridx = 1; gbc.weightx = 0.65;
        txtGiaBan = new JTextField();
        txtGiaBan.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Đơn vị: VNĐ");
        txtGiaBan.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
        fieldsPanel.add(txtGiaBan, gbc);

        leftPanel.add(fieldsPanel);
        leftPanel.add(Box.createVerticalStrut(15));

        JPanel actionsPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        actionsPanel.setOpaque(false);
        actionsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        Font btnFont = new Font("SF Pro Text", Font.BOLD, 12);
        
        btnHienThi = new JButton("Hiển Thị");
        btnHienThi.setFont(btnFont);
        btnHienThi.setToolTipText("Tải lại và hiển thị toàn bộ danh sách sách từ CSDL");

        btnThem = new JButton("Thêm Mới");
        btnThem.setFont(btnFont);
        btnThem.putClientProperty(FlatClientProperties.BUTTON_TYPE, "primary");

        btnCapNhat = new JButton("Cập Nhật");
        btnCapNhat.setFont(btnFont);

        btnXoa = new JButton("Xóa");
        btnXoa.setFont(btnFont);

        btnReset = new JButton("Reset");
        btnReset.setFont(btnFont);

        actionsPanel.add(btnHienThi);
        actionsPanel.add(btnThem);
        actionsPanel.add(btnCapNhat);
        actionsPanel.add(btnXoa);
        actionsPanel.add(btnReset);
        
        leftPanel.add(actionsPanel);
        leftPanel.add(Box.createVerticalGlue());

        JScrollPane leftScrollPane = new JScrollPane(leftPanel);
        leftScrollPane.setBorder(BorderFactory.createLineBorder(new Color(223, 228, 234), 1, true));
        leftScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        leftScrollPane.setMinimumSize(new Dimension(280, 350));
        leftScrollPane.setPreferredSize(new Dimension(320, 0));

        JPanel rightPanel = new JPanel(new BorderLayout(0, 10));
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(223, 228, 234), 1, true),
                new EmptyBorder(12, 12, 12, 12)
        ));
        rightPanel.setMinimumSize(new Dimension(450, 350));

        JPanel searchPanel = new JPanel(new BorderLayout(8, 0));
        searchPanel.setOpaque(false);
        
        JLabel lblSearch = new JLabel("Tìm kiếm:");
        lblSearch.setFont(labelFont);
        lblSearch.setForeground(labelColor);
        
        txtSearch = new JTextField();
        txtSearch.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Lọc nhanh theo tên sách hoặc thể loại...");
        txtSearch.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
        
        searchPanel.add(lblSearch, BorderLayout.WEST);
        searchPanel.add(txtSearch, BorderLayout.CENTER);
        rightPanel.add(searchPanel, BorderLayout.NORTH);

        String[] columnNames = {"Mã Sách", "Tên Sách", "Thể Loại", "Giá Bán"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 3) return Double.class;
                return String.class;
            }
        };

        tableSorter = new TableRowSorter<>(tableModel);
        
        tblSach = new JTable(tableModel);
        tblSach.setRowSorter(tableSorter);
        tblSach.setRowHeight(32);
        tblSach.setShowHorizontalLines(true);
        tblSach.setShowVerticalLines(false);
        tblSach.setGridColor(new Color(236, 240, 241));
        tblSach.setSelectionBackground(new Color(232, 244, 253));
        tblSach.setSelectionForeground(Color.BLACK);
        
        tblSach.getTableHeader().setFont(new Font("SF Pro Text", Font.BOLD, 12));
        tblSach.getTableHeader().setReorderingAllowed(false);
        tblSach.getTableHeader().setBackground(new Color(248, 249, 250));
        tblSach.getTableHeader().setForeground(new Color(47, 54, 64));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tblSach.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);

        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (value instanceof Double) {
                    setText(CURRENCY_FORMAT.format(value) + " đ");
                }
                setHorizontalAlignment(SwingConstants.RIGHT);
                return this;
            }
        };
        tblSach.getColumnModel().getColumn(3).setCellRenderer(rightRenderer);

        JScrollPane scrollPane = new JScrollPane(tblSach);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftScrollPane, rightPanel);
        splitPane.setDividerLocation(320);
        splitPane.setDividerSize(6);
        splitPane.setBorder(BorderFactory.createEmptyBorder());
        splitPane.setOpaque(false);
        
        mainPanel.add(splitPane, BorderLayout.CENTER);
        
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        statusPanel.setBackground(new Color(236, 240, 241));
        statusPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 221, 225)));
        
        lblStatus = new JLabel("Hệ thống đã sẵn sàng.");
        lblStatus.setFont(new Font("SF Pro Text", Font.PLAIN, 11));
        lblStatus.setForeground(new Color(116, 125, 140));
        statusPanel.add(lblStatus);
        
        mainPanel.add(statusPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void setupEvents() {
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { filterTable(); }
            @Override
            public void removeUpdate(DocumentEvent e) { filterTable(); }
            @Override
            public void changedUpdate(DocumentEvent e) { filterTable(); }
            
            private void filterTable() {
                String query = txtSearch.getText().trim();
                if (query.isEmpty()) {
                    tableSorter.setRowFilter(null);
                } else {
                    tableSorter.setRowFilter(RowFilter.regexFilter("(?i)" + query));
                }
            }
        });

        tblSach.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int viewRow = tblSach.getSelectedRow();
                if (viewRow >= 0) {
                    int modelRow = tblSach.convertRowIndexToModel(viewRow);
                    
                    String maSach = tableModel.getValueAt(modelRow, 0).toString();
                    String tenSach = tableModel.getValueAt(modelRow, 1).toString();
                    String theLoai = tableModel.getValueAt(modelRow, 2).toString();
                    Double giaBan = (Double) tableModel.getValueAt(modelRow, 3);

                    txtMaSach.setText(maSach);
                    txtTenSach.setText(tenSach);
                    txtTheLoai.setText(theLoai);
                    txtGiaBan.setText(String.format("%.0f", giaBan));
                    
                    txtMaSach.setEditable(false);
                    txtMaSach.setBackground(new Color(245, 246, 250));
                    
                    if (lblStatus != null) {
                        lblStatus.setText("Đã chọn sách: " + maSach + " - " + tenSach);
                    }
                }
            }
        });

        btnHienThi.addActionListener(e -> {
            txtSearch.setText("");
            hienThiDanhSach();
            if (lblStatus != null) {
                lblStatus.setText("Đã làm mới và hiển thị toàn bộ danh sách sách từ cơ sở dữ liệu SQLite.");
            }
        });
        btnThem.addActionListener(e -> themSachMoi());
        btnCapNhat.addActionListener(e -> capNhatThongTin());
        btnXoa.addActionListener(e -> xoaSach());
        btnReset.addActionListener(e -> {
            resetForm();
            if (lblStatus != null) {
                lblStatus.setText("Đã xóa trắng các ô nhập liệu trên Form.");
            }
        });
    }

    private void hienThiDanhSach() {
        if (tblSach != null) {
            tblSach.clearSelection();
        }
        tableModel.setRowCount(0);
        List<Sach> dsSach = sachDAO.findAll();
        for (Sach s : dsSach) {
            tableModel.addRow(new Object[]{
                    s.getMaSach(),
                    s.getTenSach(),
                    s.getTheLoai(),
                    s.getGiaBan()
            });
        }
        if (lblStatus != null && !dsSach.isEmpty()) {
            lblStatus.setText("Đã tải thành công " + dsSach.size() + " cuốn sách từ cơ sở dữ liệu.");
        }
    }

    private void themSachMoi() {
        try {
            String ma = txtMaSach.getText().trim();
            String ten = txtTenSach.getText().trim();
            String theLoai = txtTheLoai.getText().trim();
            String giaStr = txtGiaBan.getText().trim();

            if (ma.isEmpty() || ten.isEmpty() || theLoai.isEmpty() || giaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double gia;
            try {
                gia = Double.parseDouble(giaStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Giá bán phải là số hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Sach s = new Sach(ma, ten, theLoai, gia);

            boolean success = sachDAO.insert(s);
            if (success) {
                JOptionPane.showMessageDialog(this, "Thêm sách mới thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                if (lblStatus != null) {
                    lblStatus.setText("Đã thêm mới thành công sách: " + ma + " - " + ten);
                }
                resetForm();
                hienThiDanhSach();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm sách thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        } catch (com.ptit.exception.DuplicateIdException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Mã sách đã tồn tại", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void capNhatThongTin() {
        int selectedRow = tblSach.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một hàng để cập nhật!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String ma = txtMaSach.getText().trim();
            String ten = txtTenSach.getText().trim();
            String theLoai = txtTheLoai.getText().trim();
            String giaStr = txtGiaBan.getText().trim();

            if (ma.isEmpty() || ten.isEmpty() || theLoai.isEmpty() || giaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Không được bỏ trống trường dữ liệu!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double gia;
            try {
                gia = Double.parseDouble(giaStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Giá bán phải là số hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Sach s = new Sach(ma, ten, theLoai, gia);

            boolean success = sachDAO.update(s);
            if (success) {
                JOptionPane.showMessageDialog(this, "Cập nhật thông tin sách thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                if (lblStatus != null) {
                    lblStatus.setText("Đã cập nhật thành công thông tin sách: " + ma);
                }
                resetForm();
                hienThiDanhSach();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaSach() {
        int selectedRow = tblSach.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sách cần xóa khỏi bảng!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String ma = txtMaSach.getText().trim();
        if (ma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã sách không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this, 
                "Bạn có chắc chắn muốn xóa cuốn sách có mã: " + ma + " không?", 
                "Xác nhận xóa", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = sachDAO.delete(ma);
            if (success) {
                JOptionPane.showMessageDialog(this, "Xóa sách thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                if (lblStatus != null) {
                    lblStatus.setText("Đã xóa cuốn sách có mã '" + ma + "' ra khỏi cơ sở dữ liệu.");
                }
                resetForm();
                hienThiDanhSach();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa sách thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void resetForm() {
        txtMaSach.setText("");
        txtTenSach.setText("");
        txtTheLoai.setText("");
        txtGiaBan.setText("");
        
        txtMaSach.setEditable(true);
        txtMaSach.setBackground(Color.WHITE);
        
        tblSach.clearSelection();
    }
}
