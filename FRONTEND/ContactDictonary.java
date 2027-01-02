import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Locale;

public class ContactDictonary extends WindowAdapter {

    JFrame frm;
    JPanel pnl;
    JLabel lblH, lblS, id, name, add, phone, city;
    JTextField search, txtid, txtname, txtphone, txtcity;
    JTextArea txtadd;
    JButton btnnew, save, delete, clear, update;

    private ContactDictonary() {

        frm = new JFrame("Contact Dictonaty");
        JOptionPane.showMessageDialog(frm, "Save your Contact", "Contact Dictonary", JOptionPane.INFORMATION_MESSAGE);
        pnl = new JPanel();
        pnl.setBounds(0, 0, 500, 80);
        pnl.setBackground(new Color(26, 26, 46));

        lblH = new JLabel("Contact Dictonaty");
        lblH.setBounds(20, 0, 400, 50);
        lblH.setFont(new Font("Poppins", Font.BOLD, 24));
        lblH.setForeground(Color.WHITE);

        lblS = new JLabel("Manage and organize your contacts in one place.");
        lblS.setBounds(20, 20, 400, 50);
        lblS.setFont(new Font("Poppins", Font.PLAIN, 16));
        lblS.setForeground(Color.WHITE);

        search = new JTextField("Search.....");
        search.setBounds(30, 100, 400, 50);
        search.setFont(new Font("Poppins", Font.PLAIN, 16));

        id = new JLabel("ID");
        id.setBounds(60, 170, 400, 50);
        id.setFont(new Font("Poppins", Font.PLAIN, 20));

        txtid = new JTextField();
        txtid.setBounds(60, 210, 350, 50);
        txtid.setFont(new Font("Poppins", Font.PLAIN, 20));

        name = new JLabel("Name");
        name.setBounds(60, 260, 400, 50);
        name.setFont(new Font("Poppins", Font.PLAIN, 20));

        txtname = new JTextField();
        txtname.setBounds(60, 310, 350, 50);
        txtname.setFont(new Font("Poppins", Font.PLAIN, 20));

        add = new JLabel("Address");
        add.setBounds(60, 360, 400, 50);
        add.setFont(new Font("Poppins", Font.PLAIN, 20));

        txtadd = new JTextArea();
        txtadd.setBounds(60, 400, 350, 100);
        txtadd.setFont(new Font("Poppins", Font.PLAIN, 20));

        phone = new JLabel("Phone");
        phone.setBounds(60, 500, 400, 50);
        phone.setFont(new Font("Poppins", Font.PLAIN, 20));

        txtphone = new JTextField();
        txtphone.setBounds(60, 540, 350, 50);
        txtphone.setFont(new Font("Poppins", Font.PLAIN, 20));

        city = new JLabel("City");
        city.setBounds(60, 590, 400, 50);
        city.setFont(new Font("Poppins", Font.PLAIN, 20));

        txtcity = new JTextField();
        txtcity.setBounds(60, 630, 350, 50);
        txtcity.setFont(new Font("Poppins", Font.PLAIN, 20));

        btnnew = new JButton("New");
        btnnew.setBounds(60, 750, 150, 50);
        btnnew.setFont(new Font("Poppins", Font.PLAIN, 20));
        btnnew.setBackground(Color.decode("#0F766E"));
        btnnew.setForeground(Color.WHITE);

        save = new JButton("Save");
        save.setBounds(240, 750, 150, 50);
        save.setFont(new Font("Poppins", Font.PLAIN, 20));
        save.setBackground(Color.decode("#87CEFA"));
        save.setForeground(Color.WHITE);

        update = new JButton("Update");
        update.setBounds(30, 820, 120, 50);
        update.setFont(new Font("Poppins", Font.PLAIN, 20));
        update.setBackground(Color.decode("#172554"));
        update.setForeground(Color.WHITE);

        delete = new JButton("Delete");
        delete.setBounds(165, 820, 120, 50);
        delete.setFont(new Font("Poppins", Font.PLAIN, 20));
        delete.setBackground(Color.decode("#495057"));
        delete.setForeground(Color.WHITE);

        clear = new JButton("Clear");
        clear.setBounds(300, 820, 120, 50);
        clear.setFont(new Font("Poppins", Font.PLAIN, 20));
        clear.setBackground(Color.decode("#E85C0D"));
        clear.setForeground(Color.WHITE);

        frm.add(lblH);
        frm.add(lblS);
        frm.add(pnl);
        frm.add(search);
        frm.add(id);
        frm.add(txtid);
        frm.add(name);
        frm.add(txtname);
        frm.add(add);
        frm.add(txtadd);
        frm.add(phone);
        frm.add(txtphone);
        frm.add(city);
        frm.add(txtcity);
        frm.add(btnnew);
        frm.add(save);
        frm.add(update);
        frm.add(delete);
        frm.add(clear);

        frm.setSize(500, 1000);
        frm.setLayout(null);
        frm.setVisible(true);
        frm.addWindowListener(this);

        frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new ContactDictonary();
    }

    @Override
    public void windowClosing(WindowEvent e) {
        int i = JOptionPane.showConfirmDialog(frm, "Do You Want to Close?", "Contact Dictonary", JOptionPane.CLOSED_OPTION);
        if (i == JOptionPane.YES_OPTION) {
            frm.dispose();
        }
    }
}
