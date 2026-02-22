import javax.swing.*;
import java.awt.*;
import java.util.*;

public class EcommerceSwing extends JFrame {

    private JTabbedPane mainTabs;

    private DefaultListModel<String> cartModel = new DefaultListModel<>();
    private DefaultListModel<String> wishModel = new DefaultListModel<>();

    private Map<String, Double> priceMap = new HashMap<>();
    private Map<String, Integer> cartQuantity = new HashMap<>();

    public EcommerceSwing() {

        setTitle("🛒 Mega E-Commerce Store");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        mainTabs = new JTabbedPane();
        mainTabs.setFont(new Font("Arial", Font.BOLD, 18));

        mainTabs.add("Electronics", createElectronics());
        mainTabs.add("Fashion", createFashion());
        mainTabs.add("Home & Kitchen", createHome());
        mainTabs.add("Beauty", createBeauty());
        mainTabs.add("Sports", createSports());
        mainTabs.add("Books", createBooks());
        mainTabs.add("Groceries", createGroceries());

        add(mainTabs, BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }

    // ===== ELECTRONICS =====
    private JTabbedPane createElectronics() {
        JTabbedPane tab = new JTabbedPane();
        tab.add("Mobiles", createProductPanel(getElectronicsMobiles()));
        tab.add("Televisions", createProductPanel(getElectronicsTV()));
        tab.add("Laptops", createProductPanel(getElectronicsLaptops()));
        tab.add("Accessories", createProductPanel(getElectronicsAccessories()));
        return tab;
    }

    private String[][] getElectronicsMobiles() {
        return new String[][]{
                {"Apple iPhone 15", "79999"},
                {"Samsung Galaxy S23", "74999"},
                {"OnePlus 12", "64999"},
                {"Google Pixel 8", "69999"},
                {"Realme GT Neo 5", "34999"},
                {"Motorola Edge 40", "29999"},
                {"Vivo X100", "58999"},
                {"Oppo Reno 10", "32999"},
                {"Nothing Phone 2", "44999"},
                {"Xiaomi 14 Pro", "59999"}
        };
    }

    private String[][] getElectronicsTV() {
        return new String[][]{
                {"Sony 55\" 4K TV", "65999"},
                {"LG 50\" Smart TV", "52999"},
                {"Samsung 43\" LED", "38999"},
                {"TCL UHD TV", "44999"},
                {"Mi 5X TV", "31999"},
                {"OnePlus 55\" TV", "49999"},
                {"Panasonic OLED", "89999"},
                {"Vu Premium", "27999"},
                {"Philips 4K", "46999"},
                {"Kodak Smart TV", "22999"}
        };
    }

    private String[][] getElectronicsLaptops() {
        return new String[][]{
                {"Dell Inspiron 15", "54999"},
                {"HP Pavilion 14", "62999"},
                {"Lenovo IdeaPad 3", "48999"},
                {"Asus VivoBook", "52999"},
                {"Acer Aspire 7", "59999"},
                {"MacBook Air M2", "99999"},
                {"MSI Gaming", "79999"},
                {"Samsung Galaxy Book", "64999"},
                {"LG Gram 16", "109999"},
                {"Razer Blade 15", "129999"}
        };
    }

    private String[][] getElectronicsAccessories() {
        return new String[][]{
                {"Boat Rockerz 450", "1999"},
                {"JBL Flip 5", "8999"},
                {"Sony WH-1000XM5", "24999"},
                {"Apple AirPods Pro", "24999"},
                {"Samsung Buds 2", "9999"},
                {"Canon EOS 1500D", "39999"},
                {"GoPro Hero 12", "45999"},
                {"Mi Power Bank", "1499"},
                {"Logitech Mouse", "899"},
                {"HP Keyboard", "1299"}
        };
    }

    // ===== FASHION =====
    private JTabbedPane createFashion() {
        JTabbedPane tab = new JTabbedPane();
        tab.add("Men's Wear", createProductPanel(new String[][]{
                {"Levi's Jeans", "2499"},
                {"Peter England Shirt", "1499"},
                {"Van Heusen Trouser", "2299"},
                {"Allen Solly Blazer", "4999"},
                {"UCB Polo", "1799"},
                {"Louis Philippe Shirt", "2799"},
                {"Zara Jacket", "3999"},
                {"Wrangler Denim", "2199"},
                {"H&M T-Shirt", "999"},
                {"Jack & Jones Shirt", "1999"}
        }));

        tab.add("Footwear", createProductPanel(new String[][]{
                {"Nike Air Max", "6999"},
                {"Adidas Ultraboost", "9999"},
                {"Puma Running", "3499"},
                {"Reebok Sneakers", "3999"},
                {"Woodland Boots", "4999"},
                {"Skechers Shoes", "5999"},
                {"Campus Sneakers", "1999"},
                {"Bata Formal", "2499"},
                {"Crocs Sandals", "2999"},
                {"RedTape Shoes", "3299"}
        }));

        tab.add("Accessories", createProductPanel(new String[][]{
                {"Titan Watch", "5999"},
                {"Fossil Watch", "8999"},
                {"RayBan Sunglasses", "7999"},
                {"Guess Handbag", "4999"},
                {"Tommy Wallet", "2999"},
                {"Casio G-Shock", "7999"},
                {"Armani Belt", "4999"},
                {"Police Sunglasses", "6999"},
                {"Michael Kors Watch", "12999"},
                {"Hidesign Wallet", "3499"}
        }));

        tab.add("Women's Wear", createProductPanel(new String[][]{
                {"Biba Kurti", "1799"},
                {"W Kurta Set", "2499"},
                {"Global Desi Dress", "2999"},
                {"Forever21 Top", "1299"},
                {"ONLY Dress", "2799"},
                {"FabIndia Saree", "4999"},
                {"Aurelia Kurta", "1599"},
                {"AND Dress", "3499"},
                {"H&M Women Jeans", "1999"},
                {"Zara Women Jacket", "4599"}
        }));
        return tab;
    }

    // ===== GENERIC SECTION CREATOR =====
    private JTabbedPane createGenericSection(String[][][] data, String[] names) {
        JTabbedPane tab = new JTabbedPane();
        for (int i = 0; i < data.length; i++) {
            tab.add(names[i], createProductPanel(data[i]));
        }
        return tab;
    }

    // ===== PRODUCT PANEL =====
    private JComponent createProductPanel(String[][] products) {

        JPanel panel = new JPanel(new GridLayout(products.length, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (String[] p : products) {

            String name = p[0];
            double price = Double.parseDouble(p[1]);
            priceMap.put(name, price);

            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));

            JLabel label = new JLabel(name + "  ₹" + price);
            label.setFont(new Font("Arial", Font.BOLD, 14));

            JSpinner qty = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));

            JButton cartBtn = new JButton("Add to Cart");
            JButton wishBtn = new JButton("Add to Wishlist");

            // BUTTON COLORS
            cartBtn.setBackground(new Color(30, 144, 255));
            cartBtn.setForeground(Color.WHITE);
            wishBtn.setBackground(new Color(255, 69, 0));
            wishBtn.setForeground(Color.WHITE);

            // ADD TO CART
            cartBtn.addActionListener(e -> {
                int q = (int) qty.getValue();
                String cartEntry = name + " x" + q;
                cartModel.addElement(cartEntry);
                cartQuantity.put(cartEntry, q);
            });

            // ADD TO WISHLIST
            wishBtn.addActionListener(e -> wishModel.addElement(name));

            row.add(label);
            row.add(qty);
            row.add(cartBtn);
            row.add(wishBtn);
            panel.add(row);
        }

        return new JScrollPane(panel);
    }

    // ===== BOTTOM PANEL =====
    private JPanel createBottomPanel() {

        JPanel bottom = new JPanel(new BorderLayout());

        JList<String> cartList = new JList<>(cartModel);
        JList<String> wishList = new JList<>(wishModel);

        JButton removeBtn = new JButton("Remove from Cart");
        removeBtn.setBackground(new Color(220, 20, 60));
        removeBtn.setForeground(Color.WHITE);

        removeBtn.addActionListener(e -> {
            int index = cartList.getSelectedIndex();
            if (index != -1) {
                String entry = cartModel.get(index);
                cartQuantity.remove(entry);
                cartModel.remove(index);
            }
        });

        JButton checkoutBtn = new JButton("Checkout");
        checkoutBtn.setBackground(new Color(34, 139, 34));
        checkoutBtn.setForeground(Color.WHITE);

        checkoutBtn.addActionListener(e -> generateInvoiceWithPayment());

        JPanel center = new JPanel(new GridLayout(1, 2));
        center.add(new JScrollPane(cartList));
        center.add(new JScrollPane(wishList));

        bottom.add(new JLabel("🛒 Cart (Left)   ❤️ Wishlist (Right)", SwingConstants.CENTER), BorderLayout.NORTH);
        bottom.add(center, BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        buttons.add(removeBtn);
        buttons.add(checkoutBtn);
        bottom.add(buttons, BorderLayout.SOUTH);

        return bottom;
    }

    // ===== INVOICE WITH PAYMENT =====
    private void generateInvoiceWithPayment() {
        if (cartModel.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty!");
            return;
        }

        String[] paymentModes = {"Credit Card", "Debit Card", "UPI", "Net Banking", "Cash on Delivery"};
        String payment = (String) JOptionPane.showInputDialog(this, "Select Payment Mode:",
                "Payment", JOptionPane.QUESTION_MESSAGE, null, paymentModes, paymentModes[0]);
        if (payment == null) return;

        double subtotal = 0;
        StringBuilder bill = new StringBuilder("INVOICE\n\nPayment Mode: " + payment + "\n\n");

        for (int i = 0; i < cartModel.size(); i++) {
            String entry = cartModel.get(i);
            int qty = cartQuantity.get(entry);
            String product = entry.split(" x")[0];
            double total = priceMap.get(product) * qty;
            subtotal += total;
            bill.append(product + " | Qty:" + qty + " | ₹" + total + "\n");
        }

        double gst = subtotal * 0.18;
        bill.append("\nSubtotal: ₹" + subtotal);
        bill.append("\nGST(18%): ₹" + gst);
        bill.append("\nGrand Total: ₹" + (subtotal + gst));

        JOptionPane.showMessageDialog(this, new JScrollPane(new JTextArea(bill.toString())));
    }

    // ===== OTHER SECTIONS =====
    private JComponent createHome() {
        return createGenericSection(new String[][][]{
                {{"Prestige Cooker","2999"},{"Pigeon Pan","999"},{"Butterfly Mixer","3499"},{"Milton Bottle","499"},{"Cello Dinner Set","2499"},{"Philips Iron","1999"},{"Bajaj Geyser","6999"},{"Havells Fan","2499"},{"LG Microwave","9999"},{"IFB Washing Machine","24999"}},
                {{"Wooden Sofa","15999"},{"Dining Table","12999"},{"Office Chair","4999"},{"Godrej Wardrobe","19999"},{"Bookshelf","3999"},{"TV Unit","5999"},{"Bed Cot","14999"},{"Bean Bag","1999"},{"Mattress","7999"},{"Side Table","2999"}},
                {{"Bedsheet Set","999"},{"Curtains","1499"},{"Carpet","2499"},{"Wall Clock","899"},{"Lamp","1299"},{"Cushion Covers","599"},{"Photo Frame","499"},{"Table Lamp","1199"},{"Flower Vase","699"},{"Wall Painting","1999"}},
                {{"Gas Stove","3499"},{"Pressure Pan","1199"},{"Knife Set","799"},{"Chopping Board","399"},{"Storage Containers","999"},{"Tiffin Box","699"},{"Water Filter","4999"},{"Dish Rack","1499"},{"Kitchen Towels","299"},{"NonStick Set","1999"}}
        }, new String[]{"Kitchen Appliances","Furniture","Home Decor","Kitchen Essentials"});
    }

    private JComponent createBeauty() {
        return createGenericSection(new String[][][]{
                {{"Lakme Foundation","499"},{"Maybelline Mascara","399"},{"Loreal Lipstick","699"},{"Swiss Beauty Kit","899"},{"MAC Compact","2499"},{"Faces Kajal","199"},{"Nykaa Blush","599"},{"Colorbar Nail Paint","299"},{"Huda Beauty Palette","3999"},{"Insight Primer","249"}},
                {{"Dove Shampoo","299"},{"Head & Shoulders","349"},{"Tresemme Conditioner","399"},{"Pantene Serum","249"},{"Clinic Plus","199"},{"Biotique Oil","299"},{"WOW Shampoo","499"},{"Mamaearth Oil","399"},{"Himalaya Shampoo","179"},{"Garnier Color","299"}},
                {{"Nivea Body Lotion","299"},{"Vaseline","199"},{"Plum Moisturizer","399"},{"Cetaphil Cleanser","499"},{"Minimalist Serum","699"},{"Lakme Sunscreen","299"},{"Neutrogena SPF","399"},{"Ponds Cream","199"},{"Biotique Face Wash","249"},{"Mamaearth Cream","349"}},
                {{"Beardo Kit","999"},{"Gillette Razor","399"},{"Park Avenue Deo","299"},{"Wild Stone Perfume","499"},{"Ustraa Gel","299"},{"Nivea Men Facewash","199"},{"Axe Body Spray","249"},{"Philips Trimmer","1499"},{"Engage Spray","199"},{"Denver Perfume","399"}}
        }, new String[]{"Makeup","Hair Care","Skin Care","Men Grooming"});
    }

    private JComponent createSports() {
        return createGenericSection(new String[][][]{
                {{"MRF Bat","2999"},{"SG Ball","499"},{"Kookaburra Gloves","1999"},{"Cricket Kit","7999"},{"Helmet","1499"},{"Pads","1999"},{"Cricket Shoes","2999"},{"Stumps","999"},{"Kit Bag","2499"},{"Arm Guard","699"}},
                {{"Yonex Racket","2499"},{"Shuttlecock","399"},{"Net","1499"},{"Badminton Shoes","2999"},{"Grip","199"},{"Kit Bag","1999"},{"Head Racket","3499"},{"Feather Shuttle","599"},{"Strings","499"},{"Wrist Band","299"}},
                {{"Adidas Football","1999"},{"Stud Shoes","3499"},{"Goalkeeper Gloves","999"},{"Football Net","2999"},{"Jersey","1299"},{"Shin Guard","699"},{"Nike Ball","2499"},{"Pump","399"},{"Socks","299"},{"Captain Band","199"}},
                {{"Treadmill","29999"},{"Dumbbells","1999"},{"Yoga Mat","799"},{"Exercise Cycle","19999"},{"Resistance Bands","499"},{"Protein Powder","2499"},{"Skipping Rope","299"},{"Gloves","399"},{"Gym Bag","1499"},{"Foam Roller","699"}}
        }, new String[]{"Cricket","Badminton","Football","Fitness"});
    }

    private JComponent createBooks() {
        return createGenericSection(new String[][][]{
                {{"Java Programming","599"},{"Python Basics","499"},{"Data Structures","699"},{"C++ Guide","399"},{"DBMS Concepts","599"},{"AI Basics","799"},{"Machine Learning","899"},{"Web Development","499"},{"Cyber Security","699"},{"Cloud Computing","799"}},
                {{"Wings of Fire","399"},{"Harry Potter","499"},{"Alchemist","299"},{"Rich Dad Poor Dad","399"},{"Think Grow Rich","349"},{"Atomic Habits","499"},{"Ikigai","299"},{"Power of Mind","399"},{"Secret","299"},{"Mindset","399"}},
                {{"Physics Vol1","699"},{"Chemistry Guide","599"},{"Biology Textbook","799"},{"Maths 12","699"},{"English Grammar","399"},{"Reasoning","299"},{"Aptitude","349"},{"SSC Guide","499"},{"UPSC Book","799"},{"Banking Exam","399"}},
                {{"Drawing Book","299"},{"Sketch Pens","199"},{"Water Colors","399"},{"Craft Kit","499"},{"DIY Kit","699"},{"Calligraphy Set","599"},{"Origami Book","199"},{"Paint Brushes","299"},{"Color Pencils","249"},{"Art File","149"}}
        }, new String[]{"Programming","Novels","Academic","Arts"});
    }

    private JComponent createGroceries() {
        return createGenericSection(new String[][][]{
                {{"Aashirvaad Atta","299"},{"Fortune Oil","149"},{"Tata Salt","25"},{"Toor Dal","129"},{"Rice 5kg","399"},{"Sugar 1kg","49"},{"Besan","79"},{"Rava","59"},{"Poha","49"},{"Maida","59"}},
                {{"Maggi Pack","99"},{"Bingo Chips","20"},{"Lays","20"},{"Kurkure","20"},{"Good Day","35"},{"Hide & Seek","40"},{"Oreo","30"},{"Namkeen","49"},{"Cornflakes","199"},{"Muesli","249"}},
                {{"Bru Coffee","275"},{"Tata Tea","599"},{"Red Label","499"},{"Horlicks","399"},{"Boost","349"},{"Bournvita","399"},{"Green Tea","299"},{"Milk Powder","349"},{"Cold Coffee","199"},{"Herbal Tea","249"}},
                {{"Colgate","120"},{"Surf Excel","199"},{"Harpic","99"},{"Lizol","149"},{"Vim Liquid","99"},{"Dettol","149"},{"Handwash","99"},{"Toilet Cleaner","129"},{"Room Freshener","199"},{"Phenyl","89"}}
        }, new String[]{"Staples","Snacks","Beverages","Household"});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EcommerceSwing::new);
    }
}
