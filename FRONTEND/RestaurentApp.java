/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.Swing;

/**
 *
 * @author piyus
 */
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class Resturant extends WindowAdapter {

    int grandTotal = 0;
    JFrame frm;
    JLabel heading1, subheading, heading2, heading4;
    JLabel h1, h2, h3, h4, h5, h6;
    JLabel sub1, sub2, sub3, sub4, sub5, sub6;
    JLabel prc1, prc2, prc3, prc4, prc5, prc6;
    JTextField search;
    JPanel notification;
    JPanel setting;
    JTextArea bill, orderbox;
    JPanel bgbox1, box1, box2, box3, box4, box5, box6;
    JButton item, pizza, burger, drinks, snacks;
    JButton add1, add2, add3, add4, add5, add6;
    JButton order, print, clear, pay;
    JLabel footer;

    public Resturant() {

        frm = new JFrame("RESTURANT APPLICATION");
        frm.getContentPane().setBackground(Color.WHITE);
        frm.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JOptionPane.showMessageDialog(frm, "Welcome to Foodify! Order Now", "Restaurent App", JOptionPane.INFORMATION_MESSAGE);

        heading1 = new JLabel("WELCOME TO FOODIFY!");
        heading1.setBounds(20, 10, 400, 50);
        heading1.setFont(new Font("Poppins", Font.BOLD, 20));

        subheading = new JLabel("Resturant Ordering & Billing Dashboard");
        subheading.setBounds(20, 30, 400, 50);
        subheading.setFont(new Font("Arial", Font.PLAIN, 14));

        search = new JTextField("Search.....");
        search.setBounds(400, 20, 300, 40);
        search.setFont(new Font("Arial", Font.PLAIN, 14));

        ImageIcon icon = new ImageIcon("C:\\JAVA REPO\\Images\\Notification.png");
        Image image = icon.getImage();
        Image image2 = image.getScaledInstance(40, 40, Image.SCALE_SMOOTH);

        JLabel notification = new JLabel(new ImageIcon(image2));
        notification.setBounds(1050, 20, 40, 40);
        notification.setBackground(Color.WHITE);

        ImageIcon icon1 = new ImageIcon("C:\\JAVA REPO\\Images\\Menu.png");
        Image image1 = icon1.getImage();
        Image image3 = image1.getScaledInstance(40, 40, Image.SCALE_SMOOTH);

        JLabel setting = new JLabel(new ImageIcon(image3));
        setting.setBounds(1110, 20, 40, 40);
        setting.setBackground(Color.WHITE);

        bgbox1 = new JPanel();
        bgbox1.setBounds(0, 100, 1200, 600);
        bgbox1.setBackground(Color.decode("#F1F5F9"));

        footer = new JLabel("FOODIFY | Restaurent Ordering System");
        footer.setBounds(480, 700, 300, 60);
        footer.setFont(new Font("Arial", Font.PLAIN, 14));

        heading2 = new JLabel("EXPLORE OUR MENU");
        heading2.setBounds(30, 120, 400, 50);
        heading2.setFont(new Font("Poppins", Font.BOLD, 20));

        item = new JButton("Items");
        item.setBounds(30, 170, 100, 30);
        item.setBackground(Color.decode("#172033"));
        item.setForeground(Color.white);

        pizza = new JButton("Pizza");
        pizza.setBounds(140, 170, 100, 30);
        pizza.setBackground(Color.decode("#EA580C"));
        pizza.setForeground(Color.white);

        burger = new JButton("Burger");
        burger.setBounds(250, 170, 100, 30);
        burger.setBackground(Color.decode("#EA580C"));
        burger.setForeground(Color.white);

        drinks = new JButton("Drinks");
        drinks.setBounds(360, 170, 100, 30);
        drinks.setBackground(Color.decode("#EA580C"));
        drinks.setForeground(Color.white);

        snacks = new JButton("Snacks");
        snacks.setBounds(470, 170, 100, 30);
        snacks.setBackground(Color.decode("#EA580C"));
        snacks.setForeground(Color.white);

        box1 = new JPanel();
        box1.setBounds(30, 240, 200, 200);
        box1.setBackground(Color.WHITE);
        box1.setLayout(null);

        ImageIcon icon2 = new ImageIcon("C:\\JAVA REPO\\Images\\pizza.jpg");
        Image pizzaimg = icon2.getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH);

        JLabel box1Icon = new JLabel(new ImageIcon(pizzaimg));
        box1Icon.setBounds(50, 20, 100, 80);

        h1 = new JLabel("PIZZA");
        h1.setBounds(50, 360, 100, 30);
        h1.setFont(new Font("Arial", Font.BOLD, 16));

        sub1 = new JLabel("Delicious Chees Pizza");
        sub1.setBounds(50, 380, 100, 30);
        sub1.setFont(new Font("Arial", Font.PLAIN, 14));

        prc1 = new JLabel("Rs 400");
        prc1.setBounds(50, 400, 100, 30);
        prc1.setFont(new Font("Poppins", Font.BOLD, 14));
        prc1.setForeground(Color.decode("#E85C0D"));

        add1 = new JButton("BUY");
        add1.setBounds(150, 410, 70, 20);
        add1.setFont(new Font("Poppins", Font.BOLD, 14));
        add1.setForeground(Color.decode("#E85C0D"));

        box2 = new JPanel();
        box2.setBounds(250, 240, 200, 200);
        box2.setBackground(Color.WHITE);
        box2.setLayout(null);

        ImageIcon icon3 = new ImageIcon("C:\\JAVA REPO\\Images\\Burger.png");
        Image burgerimg = icon3.getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH);

        JLabel box2Icon = new JLabel(new ImageIcon(burgerimg));
        box2Icon.setBounds(50, 20, 100, 80);

        h2 = new JLabel("BURGER");
        h2.setBounds(270, 360, 100, 30);
        h2.setFont(new Font("Arial", Font.BOLD, 16));

        sub2 = new JLabel("Fresh Crispy Burger");
        sub2.setBounds(270, 380, 100, 30);
        sub2.setFont(new Font("Arial", Font.PLAIN, 14));

        prc2 = new JLabel("Rs 100");
        prc2.setBounds(270, 400, 100, 30);
        prc2.setFont(new Font("Poppins", Font.BOLD, 14));
        prc2.setForeground(Color.decode("#E85C0D"));

        add2 = new JButton("BUY");
        add2.setBounds(370, 410, 70, 20);
        add2.setFont(new Font("Poppins", Font.BOLD, 14));
        add2.setForeground(Color.decode("#E85C0D"));

        box3 = new JPanel();
        box3.setBounds(470, 240, 200, 200);
        box3.setBackground(Color.WHITE);
        box3.setLayout(null);

        ImageIcon icon4 = new ImageIcon("C:\\JAVA REPO\\Images\\Tea.png");
        Image drinksimg = icon4.getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH);

        JLabel box3Icon = new JLabel(new ImageIcon(drinksimg));
        box3Icon.setBounds(50, 20, 100, 80);

        h3 = new JLabel("TEA");
        h3.setBounds(490, 360, 100, 30);
        h3.setFont(new Font("Arial", Font.BOLD, 16));

        sub3 = new JLabel("Fresh Hot Tea");
        sub3.setBounds(490, 380, 100, 30);
        sub3.setFont(new Font("Arial", Font.PLAIN, 14));

        prc3 = new JLabel("Rs 10");
        prc3.setBounds(490, 400, 100, 30);
        prc3.setFont(new Font("Poppins", Font.BOLD, 14));
        prc3.setForeground(Color.decode("#E85C0D"));

        add3 = new JButton("BUY");
        add3.setBounds(590, 410, 70, 20);
        add3.setFont(new Font("Poppins", Font.BOLD, 14));
        add3.setForeground(Color.decode("#E85C0D"));

        box4 = new JPanel();
        box4.setBounds(30, 470, 200, 200);
        box4.setBackground(Color.WHITE);
        box4.setLayout(null);

        ImageIcon icon5 = new ImageIcon("C:\\JAVA REPO\\Images\\Noodles.png");
        Image noodlesimg = icon5.getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH);

        JLabel box4Icon = new JLabel(new ImageIcon(noodlesimg));
        box4Icon.setBounds(50, 20, 100, 80);

        h4 = new JLabel("NOODLES");
        h4.setBounds(50, 590, 100, 30);
        h4.setFont(new Font("Arial", Font.BOLD, 16));

        sub4 = new JLabel("Soicy Noodles");
        sub4.setBounds(50, 610, 100, 30);
        sub4.setFont(new Font("Arial", Font.PLAIN, 14));

        prc4 = new JLabel("Rs 150");
        prc4.setBounds(50, 630, 100, 30);
        prc4.setFont(new Font("Poppins", Font.BOLD, 14));
        prc4.setForeground(Color.decode("#E85C0D"));

        add4 = new JButton("BUY");
        add4.setBounds(150, 640, 70, 20);
        add4.setFont(new Font("Poppins", Font.BOLD, 14));
        add4.setForeground(Color.decode("#E85C0D"));

        box5 = new JPanel();
        box5.setBounds(250, 470, 200, 200);
        box5.setBackground(Color.WHITE);
        box5.setLayout(null);

        ImageIcon icon6 = new ImageIcon("C:\\JAVA REPO\\Images\\Chips.png");
        Image chipsimg = icon6.getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH);

        JLabel box5Icon = new JLabel(new ImageIcon(chipsimg));
        box5Icon.setBounds(50, 20, 100, 80);

        h5 = new JLabel("CHIPS");
        h5.setBounds(270, 590, 100, 30);
        h5.setFont(new Font("Arial", Font.BOLD, 16));

        sub5 = new JLabel("Spicy Chips");
        sub5.setBounds(270, 610, 100, 30);
        sub5.setFont(new Font("Arial", Font.PLAIN, 14));

        prc5 = new JLabel("Rs 50");
        prc5.setBounds(270, 630, 100, 30);
        prc5.setFont(new Font("Poppins", Font.BOLD, 14));
        prc5.setForeground(Color.decode("#E85C0D"));

        add5 = new JButton("BUY");
        add5.setBounds(370, 640, 70, 20);
        add5.setFont(new Font("Poppins", Font.BOLD, 14));
        add5.setForeground(Color.decode("#E85C0D"));

        box6 = new JPanel();
        box6.setBounds(470, 470, 200, 200);
        box6.setBackground(Color.WHITE);
        box6.setLayout(null);

        ImageIcon icon7 = new ImageIcon("C:\\JAVA REPO\\Images\\Coffee.jpg");
        Image coffeeimg = icon7.getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH);

        JLabel box6Icon = new JLabel(new ImageIcon(coffeeimg));
        box6Icon.setBounds(50, 20, 100, 80);

        h6 = new JLabel("COFFEE");
        h6.setBounds(490, 590, 100, 30);
        h6.setFont(new Font("Arial", Font.BOLD, 16));

        sub6 = new JLabel("Cold Coffee");
        sub6.setBounds(490, 610, 100, 30);
        sub6.setFont(new Font("Arial", Font.PLAIN, 14));

        prc6 = new JLabel("Rs 50");
        prc6.setBounds(490, 630, 100, 30);
        prc6.setFont(new Font("Poppins", Font.BOLD, 14));
        prc6.setForeground(Color.decode("#E85C0D"));

        add6 = new JButton("BUY");
        add6.setBounds(590, 640, 70, 20);
        add6.setFont(new Font("Poppins", Font.BOLD, 14));
        add6.setForeground(Color.decode("#E85C0D"));

        heading4 = new JLabel("YOUR ORDER");
        heading4.setBounds(730, 180, 400, 50);
        heading4.setFont(new Font("Poppins", Font.BOLD, 20));

        orderbox = new JTextArea();
        orderbox.setBounds(720, 240, 400, 350);
        orderbox.setFont(new Font("Poppins", Font.PLAIN, 18));

        order = new JButton("ORDER");
        order.setBounds(730, 600, 150, 40);
        order.setFont(new Font("Poppins", Font.PLAIN, 18));
        order.setBackground(Color.decode("#E85C0D"));
        order.setForeground(Color.white);

        order.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (orderbox.getText().isEmpty()) {
                    return;
                } else {
                    JOptionPane.showMessageDialog(frm, "You Food is Order Succesfully", "Foodify", JOptionPane.INFORMATION_MESSAGE);
                }

            }
        });
        

        pay = new JButton("PAY");
        pay.setBounds(950, 600, 150, 40);
        pay.setFont(new Font("Poppins", Font.PLAIN, 18));
        pay.setForeground(Color.white);
        pay.setBackground(Color.decode("#1F2937"));
        
        pay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (orderbox.getText().isEmpty()) {
                    return;
                } else {
                    JOptionPane.showMessageDialog(frm, "Payment is Successfully Done!", "Foodify", JOptionPane.INFORMATION_MESSAGE);
                }

            }
        });

        clear = new JButton("CLEAR");
        clear.setBounds(730, 650, 150, 40);
        clear.setFont(new Font("Poppins", Font.PLAIN, 18));
        clear.setForeground(Color.white);
        clear.setBackground(Color.decode("#DC2626"));
        
            clear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               orderbox.setText("");

            }
        });

        print = new JButton("PRINT");
        print.setBounds(950, 650, 150, 40);
        print.setFont(new Font("Poppins", Font.PLAIN, 18));
        print.setForeground(Color.white);
        print.setBackground(Color.decode("#4B5563"));
        
            print.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
    

            }
        });

        add1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String qtyInput = JOptionPane.showInputDialog(frm, "Enter Pizza Quantity:", "Quantity", JOptionPane.QUESTION_MESSAGE);

                if (qtyInput == null) {
                    JOptionPane.showMessageDialog(frm, "Enter the Quantity", "Quantity", JOptionPane.ERROR_MESSAGE);

                }
                try {
                    int qty = Integer.parseInt(qtyInput.trim());
                    if (qty <= 0) {
                        JOptionPane.showMessageDialog(frm, "Please enter quantity greater than 0!", "Invalid Quantity", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    int price = 400;
                    int itemTotal = price * qty;
                    grandTotal += itemTotal;
                    orderbox.append("\n\t || FOODYFY BILL || \t\n");
                    orderbox.append("========================================");
                    orderbox.append("\n Date: 15/01/2027\t    Bill No: 2321\n");
                    orderbox.append("========================================");
                    orderbox.append("\n  Item\tQty\tAmt\tTotal\n");
                    orderbox.append("\t         --------------\t");
                    orderbox.append("\n  Pizza\t" + qty + "\t400\t" + itemTotal + "\n");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frm, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        frm.addWindowListener(this);
        frm.add(heading1);
        frm.add(subheading);
        frm.add(search);
        frm.add(notification);
        frm.add(setting);
        frm.add(heading2);
        frm.add(h1);
        frm.add(h2);
        frm.add(h3);
        frm.add(h4);
        frm.add(h5);
        frm.add(h6);
        frm.add(sub1);
        frm.add(sub2);
        frm.add(sub3);
        frm.add(sub4);
        frm.add(sub5);
        frm.add(sub6);
        frm.add(prc1);
        frm.add(prc2);
        frm.add(prc3);
        frm.add(prc4);
        frm.add(prc5);
        frm.add(prc6);
        frm.add(add1);
        frm.add(add2);
        frm.add(add3);
        frm.add(add4);
        frm.add(add5);
        frm.add(add6);
        frm.add(item);
        frm.add(pizza);
        frm.add(burger);
        frm.add(drinks);
        frm.add(snacks);
        frm.add(box1);
        box1.add(box1Icon);
        frm.add(box2);
        box2.add(box2Icon);
        frm.add(box3);
        box3.add(box3Icon);
        frm.add(box4);
        box4.add(box4Icon);
        frm.add(box5);
        box5.add(box5Icon);
        frm.add(box6);
        box6.add(box6Icon);
        frm.add(heading4);
        frm.add(orderbox);
        frm.add(order);
        frm.add(print);
        frm.add(clear);
        frm.add(pay);
        frm.add(bgbox1);
        frm.add(footer);

        frm.setSize(1200, 800);
        frm.setLayout(null);
        frm.setVisible(true);
    }

    public static void main(String[] args) {
        new Resturant();
    }

    @Override
    public void windowClosing(WindowEvent e) {
        int i = JOptionPane.showConfirmDialog(frm, "Do You Want to Close?", "Restaurent App", JOptionPane.CLOSED_OPTION);
        if (i == JOptionPane.YES_OPTION) {
            frm.dispose();
        }

    }

}
