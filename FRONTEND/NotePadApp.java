import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Locale;

public class NotePadApp extends WindowAdapter {

    JFrame frm;
    JTextArea txt;
    JMenu file, edit, format, view, about;
    JMenuBar menubar;
    JMenuItem fit1, fit2, fit3, fit4, fit5, fit6;
    JMenuItem eit1, eit2, eit3, eit4, eit5, eit6;
    JMenuItem f1, f2, f3;
    JMenuItem v1, v2, v3, v4;
    JMenuItem a1, a2, a3, a4, a5, a6;
    JPopupMenu popup;
    JMenuItem cut, copy, past, undo, redo, select, delete;

    public NotePadApp() {

        frm = new JFrame("Notepad App");
        JOptionPane.showMessageDialog(frm, "Welcome to Notepad Application", "Notepad",
                JOptionPane.INFORMATION_MESSAGE);
        frm.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        txt = new JTextArea();
        txt.setBounds(0, 0, 1500, 1500);
        txt.setFont(new Font("Poppins", Font.PLAIN, 20));

        menubar = new JMenuBar();
        file = new JMenu("File");
        file.setFont(new Font("Consolas", Font.PLAIN, 18));
        fit1 = new JMenuItem("New");
        fit1.setFont(new Font("Poopins", Font.PLAIN, 18));
        fit2 = new JMenuItem("Open");
        fit2.setFont(new Font("Poopins", Font.PLAIN, 18));
        fit3 = new JMenuItem("Save");
        fit3.setFont(new Font("Poopins", Font.PLAIN, 18));
        fit4 = new JMenuItem("Save As");
        fit4.setFont(new Font("Poopins", Font.PLAIN, 18));
        fit5 = new JMenuItem("Print");
        fit5.setFont(new Font("Poopins", Font.PLAIN, 18));
        fit6 = new JMenuItem("Exit");
        fit6.setFont(new Font("Poopins", Font.PLAIN, 18));

        file.add(fit1);
        file.add(fit2);
        file.add(fit3);
        file.add(fit4);
        file.add(fit5);
        file.add(fit6);

        edit = new JMenu("Edit");
        edit.setFont(new Font("Consolas", Font.PLAIN, 18));

        eit1 = new JMenuItem("Undo");
        eit1.setFont(new Font("Poopins", Font.PLAIN, 18));
        eit2 = new JMenuItem("Redo");
        eit2.setFont(new Font("Poopins", Font.PLAIN, 18));
        eit3 = new JMenuItem("Cut");
        eit3.setFont(new Font("Poopins", Font.PLAIN, 18));
        eit4 = new JMenuItem("Copy");
        eit4.setFont(new Font("Poopins", Font.PLAIN, 18));
        eit5 = new JMenuItem("Past");
        eit5.setFont(new Font("Poopins", Font.PLAIN, 18));
        eit6 = new JMenuItem("Select Al");
        eit6.setFont(new Font("Poopins", Font.PLAIN, 18));

        edit.add(eit1);
        edit.add(eit2);
        edit.add(eit3);
        edit.add(eit4);
        edit.add(eit5);
        edit.add(eit6);

        format = new JMenu("Format");
        format.setFont(new Font("Consolas", Font.PLAIN, 18));
        f1 = new JMenuItem("Word Wrap");
        f1.setFont(new Font("Poopins", Font.PLAIN, 18));
        f2 = new JMenuItem("Font");
        f2.setFont(new Font("Poopins", Font.PLAIN, 18));
        f3 = new JMenuItem("Text Color");
        f3.setFont(new Font("Poopins", Font.PLAIN, 18));

        format.add(f1);
        format.add(f2);
        format.add(f3);

        view = new JMenu("View");
        view.setFont(new Font("Consolas", Font.PLAIN, 18));
        v1 = new JMenuItem("Zoom in");
        v1.setFont(new Font("Poopins", Font.PLAIN, 18));
        v2 = new JMenuItem("Zoom Out");
        v2.setFont(new Font("Poopins", Font.PLAIN, 18));
        v3 = new JMenuItem("Reset Zoom");
        v3.setFont(new Font("Poopins", Font.PLAIN, 18));
        v4 = new JMenuItem("Status Bar");
        v4.setFont(new Font("Poopins", Font.PLAIN, 18));

        view.add(v1);
        view.add(v2);
        view.add(v3);
        view.add(v4);

        about = new JMenu("Help");
        about.setFont(new Font("Consolas", Font.PLAIN, 18));
        a1 = new JMenuItem("About Notepad");
        a1.setFont(new Font("Poopins", Font.PLAIN, 18));

        about.add(a1);

        popup = new JPopupMenu();
        popup.setFont(new Font("Consolas", Font.PLAIN, 18));
        cut = new JMenuItem("Cut");
        cut.setFont(new Font("Consolas", Font.PLAIN, 18));
        copy = new JMenuItem("Copy");
        copy.setFont(new Font("Consolas", Font.PLAIN, 18));
        past = new JMenuItem("Past");
        past.setFont(new Font("Consolas", Font.PLAIN, 18));
        undo = new JMenuItem("Undo");
        undo.setFont(new Font("Consolas", Font.PLAIN, 18));
        redo = new JMenuItem("Redo");
        redo.setFont(new Font("Consolas", Font.PLAIN, 18));
        select = new JMenuItem("Select All");
        select.setFont(new Font("Consolas", Font.PLAIN, 18));
        delete = new JMenuItem("Delete");
        delete.setFont(new Font("Consolas", Font.PLAIN, 18));

        txt.addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {

                popup.show(txt, e.getX(), e.getY());

            }
        });

        popup.add(cut);
        popup.add(copy);
        popup.add(past);
        popup.add(undo);
        popup.add(redo);
        popup.add(select);
        popup.add(delete);

        frm.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                popup.show(frm, e.getX(), e.getY());
            }
        });

        menubar.add(file);
        menubar.add(edit);
        menubar.add(format);
        menubar.add(view);
        menubar.add(about);
        txt.add(popup);
        frm.add(popup);
        frm.setJMenuBar(menubar);
        frm.add(txt);
        frm.addWindowListener(this);

        frm.setSize(1500, 1500);
        frm.setLayout(null);
        frm.setVisible(true);

    }

    public static void main(String[] args) {

        new NotePadApp();
    }

    @Override
    public void windowClosing(WindowEvent e) {
        int i = JOptionPane.showConfirmDialog(frm, "Do You Want to Close?", "Notepad App", JOptionPane.CLOSED_OPTION);
        if (i == JOptionPane.YES_OPTION) {
            frm.dispose();
        }
    }

}
