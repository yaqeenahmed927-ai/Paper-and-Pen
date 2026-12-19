
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.*;

public class StationeryStore extends JFrame {

    final Color GREEN = new Color(23,78,72);
    final Color GOLD = new Color(232,198,138);
    final Color BG = new Color(245,247,246);

    final String[] names = {
            "Classic Notebook",
            "Sketchbook",
            "Ballpoint Pen",
            "Highlighter Set",
            "Pencil Set",
            "Geometry Kit",
            "Document Folder",
            "School Essentials Package",
            "Colored Pencils",
            "Watercolor Set",
            "Paint Brushes",
            "Drawing Pencil Set",
            "Oil Pastels",
            "Drawing Paper",
            "Markers Set"
    };

    final String[] categories = {
            "Notebooks", "Notebooks",
            "Writing", "Writing", "Writing",
            "School supplies", "School supplies",
            "School supplies",
            "Drawing Supplies", "Drawing Supplies",
            "Drawing Supplies", "Drawing Supplies",
            "Drawing Supplies", "Drawing Supplies",
            "Drawing Supplies"
    };

    final int[] prices = {
            2000,4500,500,3500,1500,
            4000,1500,35000,5000,7500,
            3500,4000,6000,3000,8000
    };

    final String[] descriptions = {
            "A lined notebook for daily lectures and notes.",
            "A sketchbook for drawing and creative ideas.",
            "A smooth blue ballpoint pen.",
            "A set of colorful highlighters for important notes.",
            "Graphite pencils for writing and schoolwork.",
            "Ruler, compass, protractor and set squares.",
            "A folder for organizing documents.",
            "A complete school package with essential supplies.",
            "A set of 12 colored pencils.",
            "A palette of 12 watercolor colors.",
            "Five brushes in different sizes.",
            "Six graphite drawing pencils in different grades.",
            "A set of 12 oil pastel colors.",
            "A pad of 20 drawing sheets.",
            "A set of 12 colored markers."
    };

    final String[] packageContents = {
            "1 School Backpack",
            "4 Notebooks",
            "3 Blue Pens",
            "2 Pencils",
            "1 Eraser",
            "1 Sharpener",
            "1 Ruler",
            "1 Geometry Kit",
            "1 Pencil Case"
    };

    final int[] cart = new int[names.length];

    final JPanel root = new JPanel(new BorderLayout());
    final JPanel body = new JPanel(new BorderLayout(16,16));

    final JLabel count = new JLabel();
    final JLabel notice = new JLabel("Ready to shop");

    final JTextField search = new JTextField(18);
    final JTextField customer = new JTextField(24);
    final JTextField phone = new JTextField(24);
    final JTextField address = new JTextField(24);

    final JComboBox<String> category = new JComboBox<>(
            new String[]{
                    "All categories",
                    "Notebooks",
                    "Writing",
                    "School supplies",
                    "Drawing Supplies"
            }
    );

    String payment = "Cash on delivery";
    int order = 1000;

    public StationeryStore() {

        super("Paper & Pen | Stationery Store");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1050,720);
        setMinimumSize(new Dimension(850,600));
        setLocationRelativeTo(null);

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(GREEN);
        header.setBorder(new EmptyBorder(14,22,14,22));

        JLabel brand = label("Paper & Pen",26);
        brand.setForeground(Color.WHITE);

        header.add(brand,BorderLayout.WEST);

        JPanel nav = new JPanel(
                new FlowLayout(FlowLayout.RIGHT,12,0)
        );

        nav.setOpaque(false);

        nav.add(btn("Home",()->home()));
        nav.add(btn("Products",()->products()));
        nav.add(btn("Cart",()->cartPage()));

        count.setForeground(Color.WHITE);
        nav.add(count);

        header.add(nav,BorderLayout.EAST);
        root.add(header,BorderLayout.NORTH);

        body.setBackground(BG);
        body.setBorder(new EmptyBorder(20,24,20,24));

        root.add(body,BorderLayout.CENTER);

        notice.setBorder(new EmptyBorder(10,24,10,24));

        root.add(notice,BorderLayout.SOUTH);

        setContentPane(root);

        updateCount();
        home();
    }

    // Common Interface Components

    JLabel label(String s,int size) {

        JLabel l = new JLabel(s);

        l.setFont(new Font(
                "SansSerif",
                size >= 20 ? Font.BOLD : Font.PLAIN,
                size
        ));

        l.setForeground(GREEN);

        return l;
    }

    JButton btn(String s,Runnable action) {

        JButton b = new JButton(s);

        b.setFont(new Font("SansSerif",Font.BOLD,14));
        b.setBackground(GOLD);
        b.setForeground(GREEN);
        b.setFocusPainted(true);

        b.setCursor(Cursor.getPredefinedCursor(
                Cursor.HAND_CURSOR
        ));

        b.setBorder(new EmptyBorder(10,16,10,16));

        b.addActionListener(e->action.run());

        return b;
    }

    JPanel stack() {

        JPanel p = new JPanel();

        p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));
        p.setBackground(BG);

        return p;
    }

    JPanel row() {

        JPanel p = new JPanel(
                new FlowLayout(FlowLayout.LEFT,12,8)
        );

        p.setBackground(BG);

        return p;
    }

    JPanel top(JComponent content) {

        JPanel p = new JPanel(new BorderLayout());

        p.setBackground(BG);
        p.add(content,BorderLayout.NORTH);

        return p;
    }

    JPanel section(String title) {

        JPanel p = stack();

        p.setBackground(Color.WHITE);

        p.setBorder(new CompoundBorder(
                new LineBorder(new Color(215,225,220)),
                new EmptyBorder(12,18,12,18)
        ));

        p.add(label(title,20));
        p.add(Box.createVerticalStrut(8));

        return p;
    }

    void page(String title,String step,
              JComponent content,JComponent bottom) {

        body.removeAll();

        JPanel h = stack();

        h.add(label(step,14));
        h.add(label(title,30));

        body.add(h,BorderLayout.NORTH);
        body.add(content,BorderLayout.CENTER);

        if(bottom != null)
            body.add(bottom,BorderLayout.SOUTH);

        body.revalidate();
        body.repaint();
    }

    JScrollPane scroll(JComponent p) {

        JScrollPane s = new JScrollPane(p);

        s.setBorder(null);
        s.getVerticalScrollBar().setUnitIncrement(16);

        return s;
    }

    String money(int n) {

        return String.format("%,d IQD",n);
    }

    int subtotal() {

        int n = 0;

        for(int i=0;i<cart.length;i++)
            n += cart[i]*prices[i];

        return n;
    }

    int total() {

        return subtotal()==0 ? 0 : subtotal()+2000;
    }

    void updateCount() {

        count.setText("Items: "+Arrays.stream(cart).sum());
    }

    void feedback(String s) {

        notice.setText(s);
        updateCount();
    }

    // 1. Home Page

    void home() {

        JPanel p = stack();

        JPanel hero = new JPanel(
                new GridLayout(0,1,0,12)
        );

        hero.setBackground(GREEN);
        hero.setBorder(new EmptyBorder(30,30,30,30));

        JLabel a = label("Learn. Create. Succeed.",34);
        a.setForeground(Color.WHITE);

        hero.add(a);

        JLabel b = label(
                "Your everyday school and office essentials, all in one place.",
                17
        );

        b.setForeground(Color.WHITE);

        hero.add(b);

        hero.add(btn("Explore products",()->{

            category.setSelectedIndex(0);
            search.setText("");
            products();
        }));

        p.add(hero);
        p.add(Box.createVerticalStrut(24));

        p.add(label("Shop by category",23));

        JPanel r = row();

        for(int i=1;i<category.getItemCount();i++) {

            final int k = i;

            r.add(btn(category.getItemAt(i),()->{

                category.setSelectedIndex(k);
                search.setText("");
                products();
            }));
        }

        p.add(r);

        page("Welcome to Paper & Pen","HOME",p,null);
    }

    // 2. Improved Products Page

    void products() {

        JPanel p = new JPanel(new BorderLayout(10,10));

        p.setBackground(BG);

        JPanel filters = row();

        filters.add(label("Search",15));
        filters.add(search);
        filters.add(category);

        filters.add(btn("Search / Filter",()->products()));

        filters.add(btn("Clear",()->{

            search.setText("");
            category.setSelectedIndex(0);
            products();
        }));

        p.add(filters,BorderLayout.NORTH);

        JPanel grid = new JPanel(
                new GridLayout(0,3,14,14)
        );

        grid.setBackground(BG);

        String q = search.getText().trim()
                .toLowerCase(Locale.ROOT);

        int found = 0;

        for(int i=0;i<names.length;i++) {

            if(!names[i].toLowerCase(Locale.ROOT).contains(q)
                    || category.getSelectedIndex()!=0
                    && !categories[i].equals(category.getSelectedItem()))
                continue;

            found++;

            final int k = i;

            JPanel tile = new JPanel(
                    new BorderLayout(4,6)
            );

            JPanel info = new JPanel(
                    new GridLayout(0,1,2,3)
            );

            info.setOpaque(false);
            tile.setBackground(Color.WHITE);

            tile.setBorder(new CompoundBorder(
                    new LineBorder(new Color(215,225,220)),
                    new EmptyBorder(14,14,14,14)
            ));

            tile.add(new ProductArt(i),BorderLayout.NORTH);

            info.add(label(categories[i],13));

            info.add(label(
                    "<html>"+names[i]+"</html>",16
            ));

            info.add(label(money(prices[i]),20));

            info.add(btn("View details",()->details(k)));

            tile.add(info,BorderLayout.CENTER);

            grid.add(tile);
        }

        if(found==0)
            grid.add(label(
                    "No matching products. Try another search.",15
            ));

        JPanel holder = new JPanel(new BorderLayout());

        holder.setBackground(BG);
        holder.add(grid,BorderLayout.NORTH);

        p.add(scroll(holder),BorderLayout.CENTER);

        page("Discover our products","SHOP / PRODUCTS",p,null);
    }

    // Product Illustrations

    class ProductArt extends JPanel {

        final int i;

        ProductArt(int i) {

            this.i = i;

            setPreferredSize(new Dimension(100,90));
            setBackground(new Color(235,242,239));
        }

        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D a = (Graphics2D)g.create();

            a.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int x = getWidth()/2;
            int y = getHeight()/2;

            a.setColor(GREEN);

            if(i==8 || i==10 || i==11 || i==12 || i==14) {

                Color[] colors = {
                        new Color(190,75,65),
                        GOLD,
                        GREEN,
                        new Color(80,115,175),
                        new Color(135,90,160)
                };

                for(int j=0;j<5;j++) {

                    a.setColor(colors[j]);

                    a.fillRoundRect(
                            x-40+j*17,y-30,12,60,5,5
                    );
                }

            } else if(i==9) {

                a.setColor(Color.WHITE);

                a.fillRoundRect(
                        x-48,y-30,96,60,12,12
                );

                Color[] colors = {
                        Color.RED,Color.ORANGE,
                        Color.YELLOW,GREEN,
                        Color.BLUE,Color.MAGENTA
                };

                for(int j=0;j<6;j++) {

                    a.setColor(colors[j]);

                    a.fillOval(
                            x-39+(j%3)*28,
                            y-24+(j/3)*27,
                            20,20
                    );
                }

            } else if(i==13) {

                a.setColor(Color.WHITE);
                a.fillRect(x-32,y-34,64,68);

                a.setColor(GREEN);
                a.drawRect(x-32,y-34,64,68);

            } else if(i<2 || i==6) {

                a.fillRoundRect(
                        x-30,y-34,60,68,8,8
                );

                a.setColor(GOLD);

                for(int j=-18;j<=18;j+=12)
                    a.fillRect(x-17,y+j,34,3);

            } else if(i<5) {

                for(int j=-1;j<=1;j++) {

                    a.setColor(j==0 ? GREEN : GOLD);

                    a.fillRoundRect(
                            x+j*20-5,y-34,10,65,5,5
                    );
                }

            } else {

                a.fillRoundRect(
                        x-35,y-30,70,60,14,14
                );

                a.setColor(GOLD);

                a.drawRoundRect(
                        x-22,y-10,44,25,8,8
                );
            }

            a.dispose();
        }
    }

    // 3. Improved Product Details

    void details(int i) {

        JPanel p = stack();

        p.add(new ProductArt(i));
        p.add(label(names[i],26));
        p.add(label("Category: "+categories[i],16));
        p.add(label(money(prices[i]),24));
        p.add(label(descriptions[i],16));

        if(i==7) {

            p.add(label("Package includes:",20));

            for(String item:packageContents)
                p.add(label("• "+item,16));
        }

        JPanel r = row();

        JSpinner qty = new JSpinner(
                new SpinnerNumberModel(1,1,99,1)
        );

        r.add(label("Quantity",16));
        r.add(qty);

        r.add(btn("Add to cart",()->{

            try {

                qty.commitEdit();

            } catch(java.text.ParseException e) {

                feedback("Enter a valid quantity from 1 to 99.");
                return;
            }

            int n = (Integer)qty.getValue();

            if(cart[i]+n>99) {

                feedback("Maximum 99 units per product.");
                return;
            }

            cart[i] += n;

            feedback(names[i]+" added to cart.");

            // Improvement based on Participant 2 feedback

            JOptionPane.showMessageDialog(
                    this,
                    n+" x "+names[i]
                            +" added to your cart successfully.",
                    "Added to cart",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }));

        JPanel b = row();

        b.add(btn("Back to products",()->products()));
        b.add(btn("View cart",()->cartPage()));

        JPanel footer = new JPanel(new BorderLayout());

        footer.add(r,BorderLayout.NORTH);
        footer.add(b,BorderLayout.SOUTH);

        page(
                "Product details",
                "SHOP / DETAILS",
                scroll(top(p)),
                footer
        );
    }

    // 4. Improved Shopping Cart

    void cartPage() {

        JPanel p = stack();

        if(subtotal()==0)
            p.add(label(
                    "Your cart is empty. Explore our products.",20
            ));

        for(int i=0;i<cart.length;i++) {

            if(cart[i]==0)
                continue;

            final int k = i;

            JPanel r = row();

            r.add(label(names[i],17));

            r.add(btn("-",()->{

                if(cart[k]>1)
                    cart[k]--;

                feedback("Quantity updated");
                cartPage();
            }));

            r.add(label(""+cart[i],18));

            r.add(btn("+",()->{

                if(cart[k]<99)
                    cart[k]++;

                feedback("Quantity updated");
                cartPage();
            }));

            r.add(label(money(cart[i]*prices[i]),16));

            r.add(btn("Remove",()->{

                cart[k]=0;

                feedback("Item removed");
                cartPage();
            }));

            p.add(r);
        }

        JPanel summary = section("Order summary");

        summary.add(label(
                "Subtotal: "+money(subtotal()),18
        ));

        summary.add(label(
                "Delivery: "+money(subtotal()>0 ? 2000 : 0),18
        ));

        summary.add(label(
                "Total: "+money(total()),26
        ));

        JPanel b = row();

        b.add(btn("Continue shopping",()->products()));

        JButton next = btn("Checkout",()->delivery());

        next.setEnabled(subtotal()>0);

        b.add(next);

        JPanel footer = new JPanel(new BorderLayout());

        footer.add(summary,BorderLayout.NORTH);
        footer.add(b,BorderLayout.SOUTH);

        page(
                "Shopping cart",
                "CHECKOUT / 1 OF 4",
                scroll(top(p)),
                footer
        );
    }

    // Delivery Information Validation

    boolean valid() {

        return !customer.getText().trim().isEmpty()
                && phone.getText().trim().matches("[0-9+ -]{7,16}")
                && !address.getText().trim().isEmpty();
    }

    // 5. Improved Delivery Information

    void delivery() {

        JPanel p = section("Delivery information");

        for(Object[] f:new Object[][]{
                {"Full name *",customer},
                {"Phone number *",phone},
                {"Delivery address *",address}
        }) {

            JPanel r = row();

            JLabel fieldLabel = label((String)f[0],16);

            fieldLabel.setPreferredSize(
                    new Dimension(160,30)
            );

            r.add(fieldLabel);
            r.add((JTextField)f[1]);

            p.add(r);
        }

        p.add(label("Delivery fee: 2,000 IQD",18));

        JPanel b = row();

        b.add(btn("Back to cart",()->cartPage()));

        b.add(btn("Continue to payment",()->{

            if(!valid()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter your name, valid phone number and address."
                );

                return;
            }

            paymentPage();
        }));

        page(
                "Delivery details",
                "CHECKOUT / 2 OF 4",
                top(p),
                b
        );
    }

    // 6. Improved Payment Method

    void paymentPage() {

        JPanel p = stack();

        JRadioButton cash = new JRadioButton(
                "Cash on delivery",
                payment.equals("Cash on delivery")
        );

        JRadioButton pickup = new JRadioButton(
                "Simulated card payment (demo only)",
                !payment.equals("Cash on delivery")
        );

        ButtonGroup g = new ButtonGroup();

        g.add(cash);
        g.add(pickup);

        cash.addActionListener(
                e->payment="Cash on delivery"
        );

        pickup.addActionListener(
                e->payment="Simulated card payment"
        );

        for(JRadioButton option:
                new JRadioButton[]{cash,pickup}) {

            option.setFont(
                    new Font("SansSerif",Font.BOLD,18)
            );

            option.setForeground(GREEN);
            option.setOpaque(false);

            JPanel card = section(
                    option==cash
                            ? "Pay when your order arrives"
                            : "Electronic payment demonstration"
            );

            card.add(option);

            p.add(card);
            p.add(Box.createVerticalStrut(12));
        }

        p.add(label(
                "No real payment or card information is collected.",
                16
        ));

        JPanel b = row();

        b.add(btn("Back",()->delivery()));
        b.add(btn("Review order",()->review()));

        page(
                "Payment method",
                "CHECKOUT / 3 OF 4",
                top(p),
                b
        );
    }

    // 7. Improved Order Review

    void review() {

        JPanel p = stack();

        JPanel items = section("Order summary");

        for(int i=0;i<cart.length;i++) {

            if(cart[i]>0)
                items.add(label(
                        names[i]+" x "+cart[i]
                                +" — "+money(cart[i]*prices[i]),
                        17
                ));
        }

        items.add(label(
                "Delivery: "+money(2000),16
        ));

        items.add(label(
                "Total: "+money(total()),26
        ));

        p.add(items);
        p.add(Box.createVerticalStrut(12));

        JPanel deliveryInfo = section(
                "Delivery and payment"
        );

        for(String s:new String[]{
                "Customer: "+customer.getText(),
                "Phone: "+phone.getText(),
                "Address: "+address.getText(),
                "Payment: "+payment
        }) {

            JTextField f = new JTextField(s);

            f.setEditable(false);

            f.setMaximumSize(
                    new Dimension(Integer.MAX_VALUE,32)
            );

            deliveryInfo.add(f);
        }

        p.add(deliveryInfo);

        JPanel b = row();

        b.add(btn("Edit delivery",()->delivery()));
        b.add(btn("Edit payment",()->paymentPage()));

        b.add(btn("Place order",()->{

            if(subtotal()==0 || !valid()) {

                feedback("Check cart and delivery details.");
                return;
            }

            int paid = total();

            Arrays.fill(cart,0);

            customer.setText("");
            phone.setText("");
            address.setText("");

            payment = "Cash on delivery";

            feedback("Order placed successfully");

            confirmation(++order,paid);
        }));

        page(
                "Review your order",
                "CHECKOUT / 4 OF 4",
                scroll(top(p)),
                b
        );
    }

    // 8. Improved Order Confirmation

    void confirmation(int id,int paid) {

        JPanel p = section("Order completed");

        JPanel success = new JPanel() {

            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D a = (Graphics2D)g.create();

                a.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                int x = getWidth()/2;
                int y = getHeight()/2;

                a.setColor(GREEN);

                a.fillOval(x-35,y-35,70,70);

                a.setColor(Color.WHITE);

                a.setStroke(new BasicStroke(
                        6,
                        BasicStroke.CAP_ROUND,
                        BasicStroke.JOIN_ROUND
                ));

                a.drawLine(x-16,y,x-5,y+12);
                a.drawLine(x-5,y+12,x+18,y-14);

                a.dispose();
            }
        };

        success.setOpaque(false);

        success.setPreferredSize(
                new Dimension(100,90)
        );

        p.add(success);

        for(JLabel l:new JLabel[]{

                label("Thank you for shopping with us!",30),
                label("Order placed successfully",22),
                label("Order number: PP-"+id,20),
                label("Order total: "+money(paid),20)

        }) {

            l.setAlignmentX(Component.CENTER_ALIGNMENT);

            p.add(l);
            p.add(Box.createVerticalStrut(8));
        }

        JPanel b = row();

        b.add(btn("Continue shopping",()->home()));

        page(
                "Order confirmation",
                "SUCCESS",
                top(p),
                b
        );
    }

    // Main Method

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                ()->new StationeryStore().setVisible(true)
        );
    }
}
