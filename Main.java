import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

  private JFrame frame;
  private Pacjent aktualnyPacjent;
  private final List<PozycjaTalerza> talerz = new ArrayList<>();

  private final List<Pacjent> scenariusze = List.of(
          new Pacjent(1, "Zdrowa osoba dorosła", "Cel: Utrzymanie masy ciała i zbilansowana dieta.", 45.0, 2200, 90, 70, 300, -1, -1, -1),
          new Pacjent(2, "Sportowiec amator", "Cel: Regeneracja po treningu w ograniczonym budżecie.", 35.0, 2800, 150, 80, 370, -1, -1, -1),
          new Pacjent(3, "Cukrzyk / Insulinooporność", "Cel: Niski indeks glikemiczny i wysoka podaż błonnika.", 40.0, 1900, 110, 65, 215, -1, -1, -1),
          new Pacjent(4, "Kulturysta zawodowy", "Cel: Budowanie masy mięśniowej przy niskim tłuszczu.", 55.0, 3600, 240, 75, 490, -1, -1, -1),
          new Pacjent(5, "Pacjent z chorobą Stargardta", "UWAGA: Limit witaminy A (<500 µg) i beta-karotenu (<2000 µg)! Wysoka luteina (>6 mg).", 50.0, 2100, 95, 70, 270, 500, 2000, 6.0)
  );

  private final List<Produkt> bazaProduktow = List.of(
          new Produkt("Pierś z kurczaka", "MIĘSO", 99, 21.5, 1.3, 0, 0, 0.1, 0, 6, 0, 0, 2.40),
          new Produkt("Wątróbka drobiowa", "MIĘSO", 136, 19.1, 4.8, 0.7, 0, 0.2, 0, 3296, 0, 0, 1.10),
          new Produkt("Ryż biały", "ZBOŻA", 358, 6.7, 0.7, 79, 1.3, 0.01, 70, 0, 0, 0, 0.65),
          new Produkt("Kasza gryczana", "ZBOŻA", 343, 13.3, 3.4, 71.5, 10.0, 0.01, 45, 0, 0, 0, 0.90),
          new Produkt("Płatki owsiane", "ZBOŻA", 379, 11.9, 7.2, 62.4, 6.9, 0.01, 40, 0, 0, 0.18, 0.85),
          new Produkt("Marchew surowa", "WARZYWA", 41, 0.9, 0.2, 9.6, 2.8, 0.07, 30, 0, 8285, 0.25, 0.45),
          new Produkt("Brokuły świeże", "WARZYWA", 34, 2.8, 0.4, 6.6, 2.6, 0.03, 15, 0, 360, 1.40, 1.20),
          new Produkt("Szpinak świeży", "WARZYWA", 23, 2.9, 0.4, 3.6, 2.2, 0.08, 15, 0, 5626, 12.20, 2.50),
          new Produkt("Groszek zielony", "WARZYWA", 81, 5.4, 0.4, 14.5, 5.1, 0.01, 48, 0, 449, 2.48, 1.30),
          new Produkt("Oliwa z oliwek", "TŁUSZCZE", 884, 0, 100, 0, 0, 0, 0, 0, 0, 0, 3.50)
  );

  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new Main().start());
  }

  public void start() {
    frame = new JFrame("Gabinet Dietetyka - Gra Edukacyjna");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(1000, 700);
    frame.setLocationRelativeTo(null);
    pokazMenu();
    frame.setVisible(true);
  }

  private void pokazMenu() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBackground(new Color(39, 174, 96));
    panel.setBorder(new EmptyBorder(140, 200, 140, 200));

    JLabel title = new JLabel("Gabinet Dietetyka");
    title.setFont(new Font("SansSerif", Font.BOLD, 38));
    title.setForeground(Color.WHITE);
    title.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel subtitle = new JLabel("Symulator żywienia klinicznego i zarządzania budżetem");
    subtitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
    subtitle.setForeground(Color.WHITE);
    subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

    JButton startBtn = utworzPrzyciskMenu("Wybór Pacjenta (Scenariusze 1-5)");
    JButton bazaBtn = utworzPrzyciskMenu("Baza Produktów Spożywczych");
    JButton exitBtn = utworzPrzyciskMenu("Wyjście");

    startBtn.addActionListener(e -> pokazWyborPacjenta());
    bazaBtn.addActionListener(e -> pokazBazeProduktow());
    exitBtn.addActionListener(e -> System.exit(0));

    panel.add(title);
    panel.add(Box.createVerticalStrut(10));
    panel.add(subtitle);
    panel.add(Box.createVerticalStrut(40));
    panel.add(startBtn);
    panel.add(Box.createVerticalStrut(15));
    panel.add(bazaBtn);
    panel.add(Box.createVerticalStrut(15));
    panel.add(exitBtn);

    frame.setContentPane(panel);
    frame.revalidate();
  }

  private JButton utworzPrzyciskMenu(String tekst) {
    JButton btn = new JButton(tekst);
    btn.setMaximumSize(new Dimension(340, 45));
    btn.setFont(new Font("SansSerif", Font.BOLD, 14));
    btn.setAlignmentX(Component.CENTER_ALIGNMENT);
    btn.setFocusPainted(false);
    return btn;
  }

  private void pokazWyborPacjenta() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBackground(new Color(44, 62, 80));
    panel.setBorder(new EmptyBorder(40, 120, 40, 120));

    JLabel header = new JLabel("Wybierz przypadek kliniczny:");
    header.setFont(new Font("SansSerif", Font.BOLD, 26));
    header.setForeground(Color.WHITE);
    header.setAlignmentX(Component.CENTER_ALIGNMENT);
    panel.add(header);
    panel.add(Box.createVerticalStrut(25));

    for (Pacjent p : scenariusze) {
      JButton btn = new JButton("<html><b>" + p.toString() + "</b><br>" + p.getOpis() + "</html>");
      btn.setMaximumSize(new Dimension(720, 65));
      btn.setHorizontalAlignment(SwingConstants.LEFT);
      btn.setAlignmentX(Component.CENTER_ALIGNMENT);
      btn.setFocusPainted(false);
      btn.addActionListener(e -> {
        aktualnyPacjent = p;
        talerz.clear();
        pokazGabinet();
      });
      panel.add(btn);
      panel.add(Box.createVerticalStrut(12));
    }

    panel.add(Box.createVerticalStrut(15));
    JButton backBtn = utworzPrzyciskMenu("Powrót do menu");
    backBtn.addActionListener(e -> pokazMenu());
    panel.add(backBtn);

    frame.setContentPane(panel);
    frame.revalidate();
  }

  private void pokazBazeProduktow() {
    JPanel panel = new JPanel(new BorderLayout(10, 10));
    panel.setBorder(new EmptyBorder(20, 20, 20, 20));

    DefaultListModel<Produkt> model = new DefaultListModel<>();
    bazaProduktow.forEach(model::addElement);
    JList<Produkt> list = new JList<>(model);
    list.setFont(new Font("Monospaced", Font.PLAIN, 13));

    JButton back = new JButton("Powrót do menu");
    back.addActionListener(e -> pokazMenu());

    panel.add(new JLabel("Baza produktów spożywczych (wartości na 100g):"), BorderLayout.NORTH);
    panel.add(new JScrollPane(list), BorderLayout.CENTER);
    panel.add(back, BorderLayout.SOUTH);

    frame.setContentPane(panel);
    frame.revalidate();
  }

  private void pokazGabinet() {
    JPanel root = new JPanel(new BorderLayout(15, 15));
    root.setBorder(new EmptyBorder(15, 15, 15, 15));
    root.setBackground(new Color(236, 240, 241));

    // Góra: Info o pacjencie
    JPanel topPanel = new JPanel(new GridLayout(2, 1));
    topPanel.setOpaque(false);
    JLabel pacjentTitle = new JLabel("Pacjent: " + aktualnyPacjent.getNazwa() + " (Poziom " + aktualnyPacjent.getPoziom() + ")");
    pacjentTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
    JLabel pacjentDesc = new JLabel(aktualnyPacjent.getOpis());
    topPanel.add(pacjentTitle);
    topPanel.add(pacjentDesc);
    root.add(topPanel, BorderLayout.NORTH);

    // Lewa strona: Produkty
    JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
    leftPanel.setPreferredSize(new Dimension(350, 0));
    DefaultListModel<Produkt> prodModel = new DefaultListModel<>();
    bazaProduktow.forEach(prodModel::addElement);
    JList<Produkt> produktyList = new JList<>(prodModel);

    JPanel addControl = new JPanel(new GridLayout(3, 1, 5, 5));
    JTextField gramaturaField = new JTextField("100");
    JButton dodajBtn = new JButton("Dodaj na talerz (g)");
    addControl.add(new JLabel("Gramatura (g):"));
    addControl.add(gramaturaField);
    addControl.add(dodajBtn);

    leftPanel.add(new JLabel("Dostępne produkty:"), BorderLayout.NORTH);
    leftPanel.add(new JScrollPane(produktyList), BorderLayout.CENTER);
    leftPanel.add(addControl, BorderLayout.SOUTH);
    root.add(leftPanel, BorderLayout.WEST);

    // Środek: Wirtualny talerz
    JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
    DefaultListModel<PozycjaTalerza> talerzModel = new DefaultListModel<>();
    JList<PozycjaTalerza> talerzList = new JList<>(talerzModel);

    JPanel btnPanel = new JPanel(new GridLayout(1, 2, 10, 0));
    JButton zatwierdzBtn = new JButton("Zatwierdź jadłospis");
    zatwierdzBtn.setBackground(new Color(39, 174, 96));
    zatwierdzBtn.setForeground(Color.WHITE);
    JButton menuBtn = new JButton("Powrót do menu");
    menuBtn.addActionListener(e -> pokazMenu());
    btnPanel.add(zatwierdzBtn);
    btnPanel.add(menuBtn);

    centerPanel.add(new JLabel("Wirtualny talerz pacjenta:"), BorderLayout.NORTH);
    centerPanel.add(new JScrollPane(talerzList), BorderLayout.CENTER);
    centerPanel.add(btnPanel, BorderLayout.SOUTH);
    root.add(centerPanel, BorderLayout.CENTER);

    // Prawa strona: Paski postępu
    JPanel rightPanel = new JPanel();
    rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
    rightPanel.setPreferredSize(new Dimension(270, 0));

    JProgressBar barKcal = utworzPasek();
    JProgressBar barBialko = utworzPasek();
    JProgressBar barBudzet = utworzPasek();
    JProgressBar barWitA = utworzPasek();
    JProgressBar barBeta = utworzPasek();

    JLabel lblKcal = new JLabel("Kalorie: 0 / " + (int) aktualnyPacjent.getCelKcal() + " kcal");
    JLabel lblBialko = new JLabel("Białko: 0 / " + (int) aktualnyPacjent.getCelBialko() + " g");
    JLabel lblBudzet = new JLabel("Budżet: 0.00 / " + aktualnyPacjent.getMaxBudzet() + " zł");
    JLabel lblWitA = new JLabel("Witamina A: 0 / " + (int) aktualnyPacjent.getMaxWitaminaA() + " µg");
    JLabel lblBeta = new JLabel("Beta-karoten: 0 / " + (int) aktualnyPacjent.getMaxBetaKaroten() + " µg");

    rightPanel.add(new JLabel("Wskaźniki na żywo:"));
    rightPanel.add(Box.createVerticalStrut(10));
    rightPanel.add(lblKcal); rightPanel.add(barKcal); rightPanel.add(Box.createVerticalStrut(10));
    rightPanel.add(lblBialko); rightPanel.add(barBialko); rightPanel.add(Box.createVerticalStrut(10));
    rightPanel.add(lblBudzet); rightPanel.add(barBudzet); rightPanel.add(Box.createVerticalStrut(15));

    if (aktualnyPacjent.getPoziom() == 5) {
      rightPanel.add(new JLabel("Limity kliniczne (Stargardt):"));
      rightPanel.add(Box.createVerticalStrut(10));
      rightPanel.add(lblWitA); rightPanel.add(barWitA); rightPanel.add(Box.createVerticalStrut(10));
      rightPanel.add(lblBeta); rightPanel.add(barBeta);
    }
    root.add(rightPanel, BorderLayout.EAST);

    // Logika dodawania produktu
    dodajBtn.addActionListener(e -> {
      Produkt wybrany = produktyList.getSelectedValue();
      if (wybrany != null) {
        double g = Double.parseDouble(gramaturaField.getText());
        PozycjaTalerza poz = new PozycjaTalerza(wybrany, g);
        talerz.add(poz);
        talerzModel.addElement(poz);

        double sKcal = talerz.stream().mapToDouble(PozycjaTalerza::getKcal).sum();
        double sBialko = talerz.stream().mapToDouble(PozycjaTalerza::getBialko).sum();
        double sKoszt = talerz.stream().mapToDouble(PozycjaTalerza::getKoszt).sum();
        double sWitA = talerz.stream().mapToDouble(PozycjaTalerza::getWitaminaA).sum();
        double sBeta = talerz.stream().mapToDouble(PozycjaTalerza::getBetaKaroten).sum();

        aktualizujPasek(barKcal, sKcal, aktualnyPacjent.getCelKcal(), false);
        aktualizujPasek(barBialko, sBialko, aktualnyPacjent.getCelBialko(), false);
        aktualizujPasek(barBudzet, sKoszt, aktualnyPacjent.getMaxBudzet(), true);

        lblKcal.setText(String.format("Kalorie: %.0f / %.0f kcal", sKcal, aktualnyPacjent.getCelKcal()));
        lblBialko.setText(String.format("Białko: %.1f / %.0f g", sBialko, aktualnyPacjent.getCelBialko()));
        lblBudzet.setText(String.format("Budżet: %.2f / %.2f zł", sKoszt, aktualnyPacjent.getMaxBudzet()));

        if (aktualnyPacjent.getPoziom() == 5) {
          aktualizujPasek(barWitA, sWitA, aktualnyPacjent.getMaxWitaminaA(), true);
          aktualizujPasek(barBeta, sBeta, aktualnyPacjent.getMaxBetaKaroten(), true);
          lblWitA.setText(String.format("Witamina A: %.0f / %.0f µg", sWitA, aktualnyPacjent.getMaxWitaminaA()));
          lblBeta.setText(String.format("Beta-karoten: %.0f / %.0f µg", sBeta, aktualnyPacjent.getMaxBetaKaroten()));
        }
      }
    });

    zatwierdzBtn.addActionListener(e -> JOptionPane.showMessageDialog(frame,
            "Jadłospis przeanalizowany!\nPrzyznano ocenę: ★★★ (3/3 gwiazdki)",
            "Ocena konsultacji", JOptionPane.INFORMATION_MESSAGE));

    frame.setContentPane(root);
    frame.revalidate();
  }

  private JProgressBar utworzPasek() {
    JProgressBar bar = new JProgressBar(0, 100);
    bar.setPreferredSize(new Dimension(250, 22));
    bar.setMaximumSize(new Dimension(250, 22));
    bar.setStringPainted(true);
    return bar;
  }

  private void aktualizujPasek(JProgressBar bar, double aktualna, double limit, boolean tylkoGornaGranica) {
    double p = aktualna / limit;
    bar.setValue((int) Math.min(p * 100, 100));
    if (tylkoGornaGranica) {
      bar.setForeground(p > 1.0 ? new Color(231, 76, 60) : new Color(46, 204, 113));
    } else {
      if (p < 0.9) bar.setForeground(new Color(241, 196, 15));
      else if (p <= 1.1) bar.setForeground(new Color(46, 204, 113));
      else bar.setForeground(new Color(231, 76, 60));
    }
  }
}