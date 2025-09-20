package view.panel;

import controller.product.ProductController;
import model.product.Food;
import model.product.Medicine;
import model.product.Product;
import model.product.Toy;
import util.ui.ButtonCellEditor;
import util.ui.ButtonCellRenderer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import view.dialog.ProductFormDialog;

public class ProductPanel extends JPanel {
    private JTable productTable;
    private DefaultTableModel model;
    private JTextField searchField;
    private JComboBox<String> categoryBox;
    private JComboBox<String> priceOrderBox;

    private List<Product> currentProducts;
    private final ProductController productController = new ProductController();

    public ProductPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(248, 249, 250));
        setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // === Header Panel ===
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));

        JLabel titleLabel = new JLabel("Product Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(44, 62, 80));

        JLabel subtitleLabel = new JLabel("Manage food, medicines, toys and accessories inventory");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(108, 117, 125));

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(subtitleLabel, BorderLayout.SOUTH);

        headerPanel.add(titlePanel, BorderLayout.WEST);

        // === Control Panel ===
        JPanel controlPanel = new JPanel(new BorderLayout());
        controlPanel.setBackground(getBackground());
        controlPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftPanel.setOpaque(false);

        JButton addBtn = createModernButton("+ Add Product", new Color(40, 167, 69), Color.WHITE);
        addBtn.setPreferredSize(new Dimension(150, 42));
        leftPanel.add(addBtn);

        controlPanel.add(leftPanel, BorderLayout.WEST);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        filterPanel.setOpaque(false);

        searchField = createModernTextField("Search by ID...", 200, 42);
        JButton searchBtn = createModernButton("Search", new Color(0, 123, 255), Color.WHITE);
        searchBtn.setPreferredSize(new Dimension(90, 42));

        categoryBox = new JComboBox<>(new String[]{"All Types", "🧸 Toys", "🍖 Food", "💊 Medicine"});
        priceOrderBox = new JComboBox<>(new String[]{"Default Order", "Price Low→High", "Price High→Low"});
        styleModernComboBox(categoryBox);
        styleModernComboBox(priceOrderBox);

        filterPanel.add(searchField);
        filterPanel.add(Box.createHorizontalStrut(8));
        filterPanel.add(searchBtn);
        filterPanel.add(Box.createHorizontalStrut(8));
        filterPanel.add(categoryBox);
        filterPanel.add(Box.createHorizontalStrut(8));
        filterPanel.add(priceOrderBox);

        controlPanel.add(filterPanel, BorderLayout.EAST);

        String[] columns = {"#", "Name", "Type", "Quantity", "Price", "Details", "Edit", "Delete"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return col == 6 || col == 7;
            }
        };

        productTable = new JTable(model);
        setupModernProductTable(productTable);

        JPanel tableContainer = new JPanel(new BorderLayout());
        tableContainer.setBackground(Color.WHITE);
        tableContainer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JScrollPane scrollPane = new JScrollPane(productTable);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(Color.WHITE);
        tableContainer.add(scrollPane, BorderLayout.CENTER);

        productTable.getColumn("Edit").setCellRenderer(new ButtonCellRenderer("✏️"));
        productTable.getColumn("Delete").setCellRenderer(new ButtonCellRenderer("🗑️"));

        productTable.getColumn("Edit").setCellEditor(new ButtonCellEditor<>(
                productTable,
                "update",
                this::mapRowToProduct,
                product -> {
                    ProductFormDialog dialog = new ProductFormDialog(this, product);
                    dialog.setVisible(true);
                    refreshTable();
                },
                null
        ));

        productTable.getColumn("Delete").setCellEditor(new ButtonCellEditor<>(
                productTable,
                "delete",
                this::mapRowToProduct,
                null,
                product -> {
                    int confirm = JOptionPane.showConfirmDialog(this,
                            "Are you sure you want to delete product ID " + product.getId() + "?",
                            "Confirm Delete", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        boolean success = productController.deleteProduct(product.getId());
                        if (success) {
                            JOptionPane.showMessageDialog(this, "Product deleted successfully.");
                            refreshTable();
                        } else {
                            JOptionPane.showMessageDialog(this, "Failed to delete product (may have related records).");
                        }
                    }
                }
        ));

        addBtn.addActionListener(e -> {
            ProductFormDialog dialog = new ProductFormDialog(this, null);
            dialog.setVisible(true);
            refreshTable();
        });

        searchBtn.addActionListener(e -> {
            String searchText = searchField.getText().trim();
            if (searchText.equals("Search by ID...") || searchText.isEmpty()) {
                loadAllProducts();
                return;
            }
            try {
                int id = Integer.parseInt(searchText);
                Product p = currentProducts.stream()
                        .filter(prod -> prod.getId() == id)
                        .findFirst().orElse(null);
                model.setRowCount(0);
                if (p != null) addProductToTable(p, 1);
                else JOptionPane.showMessageDialog(this, "No product found with ID " + id);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID format.");
            }
        });

        categoryBox.addActionListener(e -> applyFilters());
        priceOrderBox.addActionListener(e -> applyFilters());

        loadAllProducts();

        JPanel mainPanel = new JPanel(new BorderLayout(0, 15));
        mainPanel.setOpaque(false);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(controlPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.NORTH);
        add(tableContainer, BorderLayout.CENTER);
    }

    private void loadAllProducts() {
        model.setRowCount(0);
        currentProducts = productController.getAllProducts();
        int index = 1;
        for (Product p : currentProducts) {
            addProductToTable(p, index++);
        }
    }

    private void applyFilters() {
        String category = categoryBox.getSelectedItem().toString();
        switch (category) {
            case "All Types" -> category = null;
            case "🧸 Toys" -> category = "TOY";
            case "🍖 Food" -> category = "FOOD";
            case "💊 Medicine" -> category = "MEDICINE";
        }

        String priceOrder = priceOrderBox.getSelectedItem().toString();
        switch (priceOrder) {
            case "Default Order" -> priceOrder = null;
            case "Price Low→High" -> priceOrder = "ASC";
            case "Price High→Low" -> priceOrder = "DESC";
        }

        currentProducts = productController.getProductsByFilter(category, priceOrder);
        model.setRowCount(0);
        int index = 1;
        for (Product p : currentProducts) {
            addProductToTable(p, index++);
        }
    }

    private void addProductToTable(Product p, int index) {
        String details = "-";
        if (p instanceof Toy t) {
            details = "Material: " + t.getMaterial();
        } else if (p instanceof Food f) {
            details = "Exp: " + f.getExpirationDate() + ", Info: " + f.getNutritionalInfo();
        } else if (p instanceof Medicine m) {
            details = "Dose: " + m.getDosage() + ", Exp: " + m.getExpirationDate();
        }

        model.addRow(new Object[]{
                index,
                p.getName(),
                p.getClass().getSimpleName().toUpperCase(),
                p.getStockQuantity(),
                p.getPrice(),
                details,
                "✏️",
                "🗑️"
        });
    }

    private Product mapRowToProduct(DefaultTableModel model, int row) {
        return currentProducts.get(row);
    }

    // ==== UI Helper Methods ====
    private JButton createModernButton(String text, Color bgColor, Color textColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(textColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JTextField createModernTextField(String placeholder, int width, int height) {
        JTextField field = new JTextField(placeholder);
        field.setPreferredSize(new Dimension(width, height));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(Color.GRAY);
        return field;
    }

    private void styleModernComboBox(JComboBox<String> box) {
        box.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        box.setPreferredSize(new Dimension(150, 42));
    }

    private void setupModernProductTable(JTable table) {
        table.setRowHeight(35);
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(240, 240, 240));
        header.setForeground(new Color(33, 37, 41));
    }

    public JTable getProductTable() {
        return productTable;
    }

    public void refreshTable() {
        loadAllProducts();
    }
}
