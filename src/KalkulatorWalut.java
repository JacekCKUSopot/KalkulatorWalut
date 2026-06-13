import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KalkulatorWalut extends JFrame {
    private JLabel lblTytul;
    private JLabel lblKwota;
    private JTextField txtKwota;
    private JButton btnPrzelicz;
    private JLabel lblStatus;

    public KalkulatorWalut() {
        setTitle("Kalkulator walut");
        setSize(500, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //Sposób 1: ustawienie layoutu z jego jawną definicją
        //BorderLayout borderlayout = new BorderLayout(5,5);
        //setLayout(borderlayout);
        //Sposób 2: ustawienie Layoutu w sposob anonimowy
        setLayout(new BorderLayout(5, 5));
        lblTytul = new JLabel("Kalkulator walut", SwingConstants.CENTER); //wyśrodkowuję napis
        add(lblTytul, BorderLayout.NORTH);//ustawiam napis w rejonie północnyum

        //definiujemy panel, który znajdzie się w rejonie CENTER
        JPanel panelCentralny = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        add(panelCentralny, BorderLayout.CENTER);

        //Definiujemy kontrolki dla panelu centralnego
        lblKwota = new JLabel("Kwota w PLN: ");
        txtKwota = new JTextField(8);
        btnPrzelicz = new JButton("Przelicz na Euro");

        //dodajemy kontrolki do panelu centralnego:
        panelCentralny.add(lblKwota);
        panelCentralny.add(txtKwota);
        panelCentralny.add(btnPrzelicz);

        lblStatus = new JLabel("Gotowy", SwingConstants.CENTER);
        add(lblStatus, BorderLayout.SOUTH);

        btnPrzelicz.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String plnStr = txtKwota.getText();
                    double plnDbl = Double.parseDouble(plnStr);
                    double euroDbl = plnDbl / 4.25;
                    lblStatus.setText(String.format("Kupujesz %.2f Euro", euroDbl));
                } catch (NumberFormatException ex) {
                    lblStatus.setText("Błąd. Kwota powinna być liczba rzeczywistą");
                    txtKwota.setText("");
                }
            }
        });


        setVisible(true);
    }

    public static void main(String[] args) {
        new KalkulatorWalut();
    }
}