package bloomandpetal;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.*;
import java.util.List;

public class MainFrame extends JFrame {
    private static final Color PINK = new Color(190, 105, 137);
    private static final Color PALE = new Color(250, 235, 240);
    private static final Color CREAM = new Color(255, 250, 244);
    private static final Color INK = new Color(75, 58, 64);

    private final List<Flower> flowers = new ArrayList<>();
    private final List<FlowerOrder> orders = new ArrayList<>();
    private DefaultTableModel flowerModel, orderModel;
    private JTable flowerTable, orderTable;
    private JLabel productCount, orderCount, stockCount, salesCount;
    private JTabbedPane tabs;
    private final NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    private static final String FLOWER_FILE = "data/flowers.csv";
    private static final String ORDER_FILE = "data/orders.csv";

    public MainFrame() {
        setTitle("Bloom & Petal | Flower Shop Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 720);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        getContentPane().setBackground(CREAM);

        loadData();
        buildInterface();
        refreshTables();
    }

    private void loadData() {
        try {
            for (String[] r : CSVManager.read(FLOWER_FILE)) {
                if (r.length >= 5 && !r[0].equalsIgnoreCase("id"))
                    flowers.add(new Flower(r[0], r[1], r[2], Double.parseDouble(r[3]), Integer.parseInt(r[4])));
            }
            for (String[] r : CSVManager.read(ORDER_FILE)) {
                if (r.length >= 7 && !r[0].equalsIgnoreCase("id"))
                    orders.add(new FlowerOrder(r[0], r[1], r[2], r[5], r[4], Integer.parseInt(r[3]), Double.parseDouble(r[6])));
            }
        } catch (IOException | NumberFormatException ex) {
            showError("Data CSV tidak dapat dibaca: " + ex.getMessage());
        }

        if (flowers.isEmpty()) {
            flowers.add(new Flower("FL001", "Rose", "Romantic", 15000, 50));
            flowers.add(new Flower("FL002", "Tulip", "Elegant", 25000, 30));
            flowers.add(new Flower("FL003", "Sunflower", "Cheerful", 12000, 40));
            flowers.add(new Flower("FL004", "Baby's Breath", "Minimalist", 18000, 25));
            flowers.add(new Flower("FL005", "Lily", "Elegant", 30000, 20));
            saveFlowers();
        }
    }

    private void buildInterface() {
        setLayout(new BorderLayout());
        add(createSidebar(), BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout(0, 18));
        main.setBackground(CREAM);
        main.setBorder(new EmptyBorder(26, 30, 26, 30));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        JLabel title = new JLabel("Bloom & Petal");
        title.setFont(new Font("Serif", Font.BOLD, 30));
        title.setForeground(INK);
        JLabel subtitle = new JLabel("A little bloom in every moment.  ✿");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(145, 116, 125));
        JPanel titles = new JPanel(new GridLayout(2, 1, 0, 4));
        titles.setOpaque(false); titles.add(title); titles.add(subtitle);
        top.add(titles, BorderLayout.WEST);
        main.add(top, BorderLayout.NORTH);

        tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabs.setBackground(CREAM);
        tabs.addTab("  Overview  ", createDashboard());
        tabs.addTab("  Flower Inventory  ", createFlowerPanel());
        tabs.addTab("  Customer Orders  ", createOrderPanel());
        main.add(tabs, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel side = new JPanel();
        side.setPreferredSize(new Dimension(205, 0));
        side.setBackground(PALE);
        side.setBorder(new EmptyBorder(28, 18, 22, 18));
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("❀");
        logo.setFont(new Font("Serif", Font.PLAIN, 42));
        logo.setForeground(PINK);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel brand = new JLabel("bloom & petal");
        brand.setFont(new Font("Serif", Font.BOLD, 21));
        brand.setForeground(INK);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel small = new JLabel("FLOWER SHOP");
        small.setFont(new Font("SansSerif", Font.BOLD, 10));
        small.setForeground(PINK);
        small.setAlignmentX(Component.LEFT_ALIGNMENT);
        side.add(logo); side.add(Box.createVerticalStrut(2)); side.add(brand);
        side.add(Box.createVerticalStrut(4)); side.add(small);
        side.add(Box.createVerticalStrut(42));
        JLabel menu = new JLabel("WORKSPACE");
        menu.setFont(new Font("SansSerif", Font.BOLD, 10));
        menu.setForeground(new Color(164, 130, 142));
        menu.setAlignmentX(Component.LEFT_ALIGNMENT);
        side.add(menu); side.add(Box.createVerticalStrut(14));
        String[] menuItems = {
            "▦  Dashboard",
            "❀  Flower Inventory",
            "♡  Customer Orders"
        };

        for (int i = 0; i < menuItems.length; i++) {
            final int index = i;

            JButton button = new JButton(menuItems[i]);
            button.setFont(new Font("SansSerif", Font.PLAIN, 13));
            button.setForeground(INK);
            button.setBackground(PALE);
            button.setBorder(new EmptyBorder(10, 4, 10, 4));
            button.setFocusPainted(false);
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            button.addActionListener(e -> tabs.setSelectedIndex(index));

            side.add(button);
        }
        side.add(Box.createVerticalGlue());
        JLabel quote = new JLabel("<html><i>“Where flowers bloom,<br>so does hope.”</i></html>");
        quote.setFont(new Font("Serif", Font.PLAIN, 13));
        quote.setForeground(new Color(145, 116, 125));
        quote.setAlignmentX(Component.LEFT_ALIGNMENT);
        side.add(quote);
        return side;
    }

    private JPanel createDashboard() {
        JPanel panel = new JPanel(new BorderLayout(0, 18));
        panel.setBackground(CREAM);
        panel.setBorder(new EmptyBorder(22, 8, 8, 8));

        JPanel welcome = new JPanel(new BorderLayout());
        welcome.setBackground(PALE);
        welcome.setBorder(new EmptyBorder(18, 22, 18, 22));
        JLabel hello = new JLabel("<html><div style='font-size:18px'><b>Good day, flower lover! 🌷</b></div>"
                + "<div style='font-size:12px;color:#947984'>Here is a little overview of your shop today.</div></html>");
        hello.setForeground(INK);
        welcome.add(hello, BorderLayout.CENTER);
        panel.add(welcome, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(2, 2, 14, 14));
        cards.setOpaque(false);
        productCount = cardValue(cards, "✿  Total Flower Types");
        orderCount = cardValue(cards, "♡  Total Orders");
        stockCount = cardValue(cards, "▤  Total Stock");
        salesCount = cardValue(cards, "₨  Total Sales");
        panel.add(cards, BorderLayout.CENTER);

        JLabel note = new JLabel("  Tip: Keep your flower stock fresh and your customers smiling.");
        note.setForeground(new Color(145, 116, 125));
        note.setFont(new Font("SansSerif", Font.ITALIC, 12));
        panel.add(note, BorderLayout.SOUTH);
        return panel;
    }

    private JLabel cardValue(JPanel parent, String heading) {
        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(new Color(241, 218, 226)), new EmptyBorder(20, 20, 20, 20)));
        JLabel h = new JLabel(heading);
        h.setForeground(new Color(145, 116, 125));
        h.setFont(new Font("SansSerif", Font.BOLD, 13));
        JLabel value = new JLabel("0");
        value.setForeground(INK);
        value.setFont(new Font("Serif", Font.BOLD, 30));
        card.add(h, BorderLayout.NORTH); card.add(value, BorderLayout.CENTER);
        parent.add(card);
        return value;
    }

    private JPanel createFlowerPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(CREAM);
        panel.setBorder(new EmptyBorder(18, 8, 8, 8));
        flowerModel = new DefaultTableModel(new String[]{"ID", "Flower Name", "Category", "Price (Rp)", "Stock"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        flowerTable = new JTable(flowerModel);
        styleTable(flowerTable);
        panel.add(new JScrollPane(flowerTable), BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        actions.setOpaque(false);
        actions.add(button("＋ Add Flower", this::addFlower));
        actions.add(button("✎ Edit", this::editFlower));
        actions.add(button("✕ Delete", this::deleteFlower));
        actions.add(button("⇧ Import CSV", this::importFlowers));
        actions.add(button("⇩ Export CSV", this::exportFlowers));
        panel.add(actions, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createOrderPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(CREAM);
        panel.setBorder(new EmptyBorder(18, 8, 8, 8));
        orderModel = new DefaultTableModel(new String[]{"Order ID", "Customer", "Flower", "Qty", "Order Date", "Status", "Total (Rp)"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        orderTable = new JTable(orderModel);
        styleTable(orderTable);
        panel.add(new JScrollPane(orderTable), BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        actions.setOpaque(false);
        actions.add(button("＋ Add Order", this::addOrder));
        actions.add(button("✎ Edit", this::editOrder));
        actions.add(button("✕ Delete", this::deleteOrder));
        actions.add(button("⇧ Import CSV", this::importOrders));
        actions.add(button("⇩ Export CSV", this::exportOrders));
        panel.add(actions, BorderLayout.SOUTH);
        return panel;
    }

    private void styleTable(JTable table) {
        table.setRowHeight(32);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.setForeground(INK);
        table.setGridColor(new Color(242, 229, 233));
        table.setSelectionBackground(new Color(249, 220, 230));
        table.setSelectionForeground(INK);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        table.getTableHeader().setBackground(PALE);
        table.getTableHeader().setForeground(INK);
        table.setFillsViewportHeight(true);
    }

    private JButton button(String text, Runnable action) {
        JButton b = new JButton(text);

        b.setFocusPainted(false);
        b.setBackground(PINK);
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);

        b.setFont(new Font("SansSerif", Font.BOLD, 11));
        b.setBorder(new EmptyBorder(9, 13, 9, 13));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        b.addActionListener(e -> action.run());

        return b;
    }

    private void refreshTables() {
        if (flowerModel != null) {
            flowerModel.setRowCount(0);
            for (Flower f : flowers)
                flowerModel.addRow(new Object[]{f.getId(), f.getName(), f.getCategory(), money(f.getPrice()), f.getStock()});
        }
        if (orderModel != null) {
            orderModel.setRowCount(0);
            for (FlowerOrder o : orders)
                orderModel.addRow(new Object[]{o.getId(), o.getCustomer(), o.getFlowerName(), o.getQuantity(),
                        o.getOrderDate(), o.getStatus(), money(o.getTotal())});
        }
        updateDashboard();
    }

    private void updateDashboard() {
        if (productCount == null) return;
        int stock = flowers.stream().mapToInt(Flower::getStock).sum();
        double sales = orders.stream().filter(o -> o.getStatus().equalsIgnoreCase("Completed")).mapToDouble(FlowerOrder::getTotal).sum();
        productCount.setText(String.valueOf(flowers.size()));
        orderCount.setText(String.valueOf(orders.size()));
        stockCount.setText(String.valueOf(stock));
        salesCount.setText(money(sales));
    }

    private String money(double value) { return rupiah.format(value); }
    private void saveFlowers() {
        try {
            List<String[]> rows = new ArrayList<>();
            for (Flower f : flowers) rows.add(new String[]{f.getId(), f.getName(), f.getCategory(),
                    String.valueOf(f.getPrice()), String.valueOf(f.getStock())});
            CSVManager.write(FLOWER_FILE, new String[]{"id","name","category","price","stock"}, rows);
        } catch (IOException ex) { showError("Gagal menyimpan bunga: " + ex.getMessage()); }
    }
    private void saveOrders() {
        try {
            List<String[]> rows = new ArrayList<>();
            for (FlowerOrder o : orders) rows.add(new String[]{o.getId(), o.getCustomer(), o.getFlowerName(),
                    String.valueOf(o.getQuantity()), o.getOrderDate(), o.getStatus(), String.valueOf(o.getTotal())});
            CSVManager.write(ORDER_FILE, new String[]{"id","customer","flower","quantity","date","status","total"}, rows);
        } catch (IOException ex) { showError("Gagal menyimpan pesanan: " + ex.getMessage()); }
    }

    private String nextId(String prefix, int size) { return prefix + String.format("%03d", size + 1); }

    private void addFlower() {
        JTextField name = new JTextField(), category = new JTextField(), price = new JTextField(), stock = new JTextField();
        if (!showForm("Add New Flower", new String[]{"Flower name", "Category", "Price (number)", "Stock (number)"},
                new JTextField[]{name, category, price, stock})) return;
        try {
            String n = name.getText().trim(), c = category.getText().trim();
            if (n.isEmpty() || c.isEmpty()) throw new IllegalArgumentException("Nama dan kategori tidak boleh kosong.");
            double p = Double.parseDouble(price.getText().trim());
            int s = Integer.parseInt(stock.getText().trim());
            if (p < 0 || s < 0) throw new IllegalArgumentException("Harga dan stok tidak boleh negatif.");
            flowers.add(new Flower(nextId("FL", flowers.size()), n, c, p, s));
            saveFlowers(); refreshTables();
        } catch (NumberFormatException ex) { showError("Harga harus angka desimal dan stok harus bilangan bulat."); }
          catch (IllegalArgumentException ex) { showError(ex.getMessage()); }
    }

    private void editFlower() {
        int row = flowerTable.getSelectedRow();
        if (row < 0) { showError("Pilih bunga yang ingin diedit."); return; }
        Flower f = flowers.get(flowerTable.convertRowIndexToModel(row));
        JTextField name = new JTextField(f.getName()), category = new JTextField(f.getCategory());
        JTextField price = new JTextField(String.valueOf(f.getPrice())), stock = new JTextField(String.valueOf(f.getStock()));
        if (!showForm("Edit Flower", new String[]{"Flower name", "Category", "Price (number)", "Stock (number)"},
                new JTextField[]{name, category, price, stock})) return;
        try {
            if (name.getText().trim().isEmpty() || category.getText().trim().isEmpty())
                throw new IllegalArgumentException("Nama dan kategori tidak boleh kosong.");
            double p = Double.parseDouble(price.getText().trim());
            int s = Integer.parseInt(stock.getText().trim());
            if (p < 0 || s < 0) throw new IllegalArgumentException("Harga dan stok tidak boleh negatif.");
            f.setName(name.getText().trim()); f.setCategory(category.getText().trim()); f.setPrice(p); f.setStock(s);
            saveFlowers(); refreshTables();
        } catch (NumberFormatException ex) { showError("Harga harus angka desimal dan stok harus bilangan bulat."); }
          catch (IllegalArgumentException ex) { showError(ex.getMessage()); }
    }

    private void deleteFlower() {
        int row = flowerTable.getSelectedRow();
        if (row < 0) { showError("Pilih bunga yang ingin dihapus."); return; }
        Flower f = flowers.get(flowerTable.convertRowIndexToModel(row));
        if (JOptionPane.showConfirmDialog(this, "Hapus " + f.getName() + "?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            flowers.remove(f); saveFlowers(); refreshTables();
        }
    }

    private void addOrder() {
        JTextField customer = new JTextField(), flower = new JTextField(), qty = new JTextField("1");
        JTextField date = new JTextField(java.time.LocalDate.now().toString());
        JComboBox<String> status = new JComboBox<>(new String[]{"Pending", "Processing", "Completed", "Cancelled"});
        JPanel p = formPanel(new String[]{"Customer name", "Flower name", "Quantity", "Order date (YYYY-MM-DD)", "Status"},
                new JComponent[]{customer, flower, qty, date, status});
        if (JOptionPane.showConfirmDialog(this, p, "Add Customer Order", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) return;
        try {
            String c = customer.getText().trim(), fn = flower.getText().trim();
            int q = Integer.parseInt(qty.getText().trim());
            String d = date.getText().trim();
            if (c.isEmpty() || fn.isEmpty() || d.isEmpty() || q <= 0) throw new IllegalArgumentException("Lengkapi data dan pastikan jumlah lebih dari 0.");
            Flower matched = flowers.stream().filter(f -> f.getName().equalsIgnoreCase(fn)).findFirst().orElse(null);
            if (matched == null) throw new IllegalArgumentException("Nama bunga tidak ditemukan di inventory.");
            if (matched.getStock() < q) throw new IllegalArgumentException("Stok bunga tidak mencukupi.");
            double total = matched.getPrice() * q;
            orders.add(new FlowerOrder(nextId("OR", orders.size()), c, matched.getName(), String.valueOf(status.getSelectedItem()), d, q, total));
            if (String.valueOf(status.getSelectedItem()).equals("Completed")) matched.setStock(matched.getStock() - q);
            saveOrders(); saveFlowers(); refreshTables();
        } catch (NumberFormatException ex) { showError("Quantity harus berupa bilangan bulat."); }
          catch (IllegalArgumentException ex) { showError(ex.getMessage()); }
    }

    private void editOrder() {
        int row = orderTable.getSelectedRow();
        if (row < 0) { showError("Pilih pesanan yang ingin diedit."); return; }
        FlowerOrder o = orders.get(orderTable.convertRowIndexToModel(row));
        JTextField customer = new JTextField(o.getCustomer()), flower = new JTextField(o.getFlowerName());
        JTextField qty = new JTextField(String.valueOf(o.getQuantity())), date = new JTextField(o.getOrderDate());
        JComboBox<String> status = new JComboBox<>(new String[]{"Pending", "Processing", "Completed", "Cancelled"});
        status.setSelectedItem(o.getStatus());
        JPanel p = formPanel(new String[]{"Customer name", "Flower name", "Quantity", "Order date (YYYY-MM-DD)", "Status"},
                new JComponent[]{customer, flower, qty, date, status});
        if (JOptionPane.showConfirmDialog(this, p, "Edit Customer Order", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) return;
        try {
            String c = customer.getText().trim(), fn = flower.getText().trim();
            int q = Integer.parseInt(qty.getText().trim());
            if (c.isEmpty() || fn.isEmpty() || date.getText().trim().isEmpty() || q <= 0)
                throw new IllegalArgumentException("Lengkapi data dan pastikan jumlah lebih dari 0.");
            Flower matched = flowers.stream().filter(f -> f.getName().equalsIgnoreCase(fn)).findFirst().orElse(null);
            if (matched == null) throw new IllegalArgumentException("Nama bunga tidak ditemukan di inventory.");
            o.setCustomer(c); o.setFlowerName(matched.getName()); o.setQuantity(q);
            o.setOrderDate(date.getText().trim()); o.setStatus(String.valueOf(status.getSelectedItem()));
            o.setTotal(matched.getPrice() * q);
            saveOrders(); refreshTables();
        } catch (NumberFormatException ex) { showError("Quantity harus berupa bilangan bulat."); }
          catch (IllegalArgumentException ex) { showError(ex.getMessage()); }
    }

    private void deleteOrder() {
        int row = orderTable.getSelectedRow();
        if (row < 0) { showError("Pilih pesanan yang ingin dihapus."); return; }
        FlowerOrder o = orders.get(orderTable.convertRowIndexToModel(row));
        if (JOptionPane.showConfirmDialog(this, "Hapus pesanan " + o.getId() + "?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            orders.remove(o); saveOrders(); refreshTables();
        }
    }

    private boolean showForm(String title, String[] labels, JTextField[] fields) {
        JComponent[] components = fields;
        JPanel p = formPanel(labels, components);
        return JOptionPane.showConfirmDialog(this, p, title, JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION;
    }

    private JPanel formPanel(String[] labels, JComponent[] fields) {
        JPanel p = new JPanel(new GridLayout(labels.length, 2, 10, 10));
        p.setBorder(new EmptyBorder(10, 10, 10, 10));
        p.setBackground(CREAM);
        for (int i = 0; i < labels.length; i++) {
            p.add(new JLabel(labels[i])); p.add(fields[i]);
        }
        return p;
    }

    private void importFlowers() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try {
            List<String[]> rows = CSVManager.read(chooser.getSelectedFile().getPath());
            List<Flower> imported = new ArrayList<>();
            for (String[] r : rows) if (r.length >= 5 && !r[0].equalsIgnoreCase("id"))
                imported.add(new Flower(r[0], r[1], r[2], Double.parseDouble(r[3]), Integer.parseInt(r[4])));
            flowers.clear(); flowers.addAll(imported); saveFlowers(); refreshTables();
            JOptionPane.showMessageDialog(this, "Import bunga berhasil: " + imported.size() + " data.");
        } catch (Exception ex) { showError("Import gagal. Periksa format CSV: " + ex.getMessage()); }
    }

    private void importOrders() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try {
            List<String[]> rows = CSVManager.read(chooser.getSelectedFile().getPath());
            List<FlowerOrder> imported = new ArrayList<>();
            for (String[] r : rows) if (r.length >= 7 && !r[0].equalsIgnoreCase("id"))
                imported.add(new FlowerOrder(r[0], r[1], r[2], r[5], r[4], Integer.parseInt(r[3]), Double.parseDouble(r[6])));
            orders.clear(); orders.addAll(imported); saveOrders(); refreshTables();
            JOptionPane.showMessageDialog(this, "Import pesanan berhasil: " + imported.size() + " data.");
        } catch (Exception ex) { showError("Import gagal. Periksa format CSV: " + ex.getMessage()); }
    }

    private void exportFlowers() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File("flowers_export.csv"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try {
            List<String[]> rows = new ArrayList<>();
            for (Flower f : flowers) rows.add(new String[]{f.getId(), f.getName(), f.getCategory(),
                    String.valueOf(f.getPrice()), String.valueOf(f.getStock())});
            CSVManager.write(chooser.getSelectedFile().getPath(), new String[]{"id","name","category","price","stock"}, rows);
            JOptionPane.showMessageDialog(this, "Data bunga berhasil diekspor.");
        } catch (IOException ex) { showError("Export gagal: " + ex.getMessage()); }
    }

    private void exportOrders() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File("orders_export.csv"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try {
            List<String[]> rows = new ArrayList<>();
            for (FlowerOrder o : orders) rows.add(new String[]{o.getId(), o.getCustomer(), o.getFlowerName(),
                    String.valueOf(o.getQuantity()), o.getOrderDate(), o.getStatus(), String.valueOf(o.getTotal())});
            CSVManager.write(chooser.getSelectedFile().getPath(), new String[]{"id","customer","flower","quantity","date","status","total"}, rows);
            JOptionPane.showMessageDialog(this, "Data pesanan berhasil diekspor.");
        } catch (IOException ex) { showError("Export gagal: " + ex.getMessage()); }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Bloom & Petal", JOptionPane.ERROR_MESSAGE);
    }
}