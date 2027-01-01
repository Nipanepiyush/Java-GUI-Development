import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class StringUtiliy {

    Frame frm;
    Label Heading;
    Label SubHeading1;
    Label SubHeading2;
    Label InputText;
    Label SubHeading3;
    TextArea Input;
    Panel line;
    Panel Box1;
    TextArea Output;
    Label lbl;
    Button Toggle;
    Button Count;
    Button Reverse;
    Button Longest;
    Button CharacterFrq;
    Button ASCII;
    Button Vowels;
    Button Length;
    Button Palindrom;
    Label OutputText;

    public StringUtiliy() {

        frm = new Frame("String Studio");
        frm.setBackground(new Color(26, 26, 46));
        frm.setLayout(null);

        Heading = new Label("String Studio");
        Heading.setBounds(30, 50, 400, 50);
        Heading.setFont(new Font("Poppins", Font.BOLD, 35));
        Heading.setForeground(Color.WHITE);

        SubHeading1 = new Label("JAVA STRING TOOLKIT");
        SubHeading1.setBounds(30, 100, 400, 25);
        SubHeading1.setFont(new Font("Poppins", Font.PLAIN, 20));
        SubHeading1.setForeground(Color.WHITE);

        line = new Panel();
        line.setBounds(50, 150, 600, 1);
        line.setBackground(Color.white);

        SubHeading2 = new Label("WORKESPACE");
        SubHeading2.setBounds(30, 170, 200, 25);
        SubHeading2.setFont(new Font("Poppins", Font.PLAIN, 18));
        SubHeading2.setForeground(Color.WHITE);

        Box1 = new Panel();
        Box1.setBounds(50, 250, 600, 200);
        Box1.setBackground(Color.WHITE);

        InputText = new Label("INPUT TEXT");
        InputText.setBounds(80, 250, 400, 50);
        InputText.setFont(new Font("Poppins", Font.BOLD, 20));
        InputText.setBackground(Color.white);

        Input = new TextArea("", 0, 0, TextArea.SCROLLBARS_NONE);
        Input.setBounds(100, 300, 500, 100);
        Input.setBackground(new Color(27, 34, 52));
        Input.setForeground(Color.WHITE);
        Input.setFont(new Font("Poppins", Font.PLAIN, 20));

        SubHeading3 = new Label("Choose Operations");
        SubHeading3.setBounds(30, 480, 200, 25);
        SubHeading3.setFont(new Font("Poppins", Font.BOLD, 22));
        SubHeading3.setForeground(Color.WHITE);

        Toggle = new Button("Toggle Case");
        Toggle.setBounds(30, 550, 180, 50);
        Toggle.setFont(new Font("Poopins", Font.PLAIN, 18));

        Count = new Button("Count Words");
        Count.setBounds(500, 550, 180, 50);
        Count.setFont(new Font("Poopins", Font.PLAIN, 18));

        Reverse = new Button("Reverse String");
        Reverse.setBounds(260, 550, 180, 50);
        Reverse.setFont(new Font("Poopins", Font.PLAIN, 18));

        OutputText = new Label("OUTPUT RESULT");
        OutputText.setBounds(30, 850, 200, 25);
        OutputText.setFont(new Font("Poppins", Font.PLAIN, 18));
        OutputText.setForeground(Color.WHITE);

        Longest = new Button("Longest Word Finder");
        Longest.setBounds(30, 650, 180, 50);
        Longest.setFont(new Font("Poopins", Font.PLAIN, 18));

        CharacterFrq = new Button("Frequency Count");
        CharacterFrq.setBounds(260, 650, 180, 50);
        CharacterFrq.setFont(new Font("Poopins", Font.PLAIN, 18));

        ASCII = new Button("ASCII Finder");
        ASCII.setBounds(500, 650, 180, 50);
        ASCII.setFont(new Font("Poopins", Font.PLAIN, 18));

        Vowels = new Button("Vowals/Consonants");
        Vowels.setBounds(30, 750, 180, 50);
        Vowels.setFont(new Font("Poopins", Font.PLAIN, 18));

        Length = new Button("String Length");
        Length.setBounds(260, 750, 180, 50);
        Length.setFont(new Font("Poopins", Font.PLAIN, 18));

        Palindrom = new Button("String Palindrom");
        Palindrom.setBounds(500, 750, 180, 50);
        Palindrom.setFont(new Font("Poopins", Font.PLAIN, 18));

        Output = new TextArea("", 0, 0, TextArea.SCROLLBARS_NONE);
        Output.setBounds(50, 890, 600, 130);
        Output.setBackground(Color.WHITE);
        Output.setFont(new Font("Poppins", Font.PLAIN, 20));

        frm.add(Heading);
        frm.add(SubHeading1);
        frm.add(SubHeading2);
        frm.add(InputText);
        frm.add(Input);
        frm.add(Box1);
        frm.add(line);
        frm.add(SubHeading3);
        frm.add(Toggle);
        frm.add(Count);
        frm.add(Reverse);
        frm.add(Longest);
        frm.add(CharacterFrq);
        frm.add(Vowels);
        frm.add(Length);
        frm.add(Palindrom);
        frm.add(ASCII);
        frm.add(OutputText);
        frm.add(Output);

        frm.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                frm.dispose();
            }
        });

        Toggle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String str = Input.getText();
                String result = "";

                if (str.trim().isEmpty()) {
                    result = "Please enter some text.";
                } else if (str.equals(str.toUpperCase())) {
                    result = str.toLowerCase();
                } else if (str.equals(str.toLowerCase())) {
                    result = str.toUpperCase();
                }
                Output.setText(result);
            }
        });

        Reverse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String str = Input.getText();
                String result = "";

                if (str.trim().isEmpty()) {
                    result = "Please enter some text.";
                } else {
                    result = new StringBuilder(str).reverse().toString();
                }
                Output.setText(result);
            }

        });

        Length.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String str = Input.getText();
                String result = "";

                if (str.trim().isEmpty()) {
                    result = "Please enter some text.";
                } else {
                    result = String.valueOf(str.length());
                    result = "String Length: " + result;
                }

                Output.setText(result);
            }
        });

        Count.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String str = Input.getText();
                String result = "";

                if (str.trim().isEmpty()) {
                    result = "Please enter some text.";
                } else {
                    int charCount = str.length();
                    int wordCount = str.trim().split("\\s+").length;

                    result = "Characters: " + charCount + "\n" + "Words: " + wordCount;
                }
                Output.setText(result);
            }
        });

        frm.setSize(700, 1050);
        frm.setVisible(true);
    }

    public static void main(String[] args) {
        new StringUtiliy();
    }
}
