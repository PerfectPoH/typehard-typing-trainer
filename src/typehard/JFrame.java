/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package typehard;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.Timer;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 *
 * @author Andrea
 */
public class JFrame extends javax.swing.JFrame {

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    private int time = 0; // Variabile per tenere traccia del tempo
    private Timer timer;  // Timer Swing
    private boolean timerStarted = false;
    private String currentMode; // Variabile per tracciare la modalità corrente
    private String loggedInUser;
    private Icon showIcon = new ImageIcon("sfondoLoginShow.png"); // Percorso dell'icona "Mostra" 
    private Icon hideIcon = new ImageIcon("sfondoLoginHide.png"); // Percorso dell'icona "Nascondi"
    private boolean isPasswordVisible;

    /**
     * Creates new form JFrame
     */
    public JFrame(String tabella_con_Contenuto_Centrato) {
        initComponents();

        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        // Rimuove la barra del titolo e i bordi della finestra

        RegisterPage.setVisible(false);
        Home.setVisible(false);
        Game.setVisible(false);
        Classifica.setVisible(false);
        Ranking.setVisible(false);
        Modifica.setVisible(false);
        UsernameR.setBackground(new Color(0, 0, 0, 0)); // Imposta lo sfondo come completamente trasparente
        Mail.setBackground(new Color(0, 0, 0, 0)); // Imposta lo sfondo come completamente trasparente
        PasswordR.setBackground(new Color(0, 0, 0, 0)); // Imposta lo sfondo come completamente trasparente
        UsernameM.setBackground(new Color(0, 0, 0, 0)); // Imposta lo sfondo come completamente trasparente
        PasswordM.setBackground(new Color(0, 0, 0, 0)); // Imposta lo sfondo come completamente trasparente
        MailM.setBackground(new Color(0, 0, 0, 0)); // Imposta lo sfondo come completamente trasparente
        ConPasswordR.setBackground(new Color(0, 0, 0, 0)); // Imposta lo sfondo come completamente trasparente
        Username.setBackground(new Color(0, 0, 0, 0));
        Password.setBackground(new Color(0, 0, 0, 0));
        jScrollPane1.setVisible(true);
        jScrollPane2.setVisible(false);
        jScrollPane3.setVisible(false);
        InputText.setOpaque(false);
        InputText.setBackground(new Color(0, 0, 0, 0));
        InputText.setLineWrap(true); // Abilita il wrapping del testo 
        InputText.setWrapStyleWord(true); // Wrapping a livello di parola
        InputText.setBorder(BorderFactory.createEmptyBorder()); // Rimuove il bordo di JTextArea
        isPasswordVisible = false;

        InputText.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                checkInputAndSend();
            }
        });

        Password.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                    InvioActionPerformed(null);
                }
            }
        });

    }

    private void styleTable(JTable table, JScrollPane scrollPane) {
        // Intestazione della tabella
        JTableHeader header = table.getTableHeader();

        // Celle della tabella
        table.setFillsViewportHeight(true);
        table.setBackground(new Color(63, 114, 175)); // Colore dello sfondo della tabella
        table.setForeground(new Color(249, 247, 247));
        table.setFont(new Font("JetBrains Mono Medium", Font.PLAIN, 18));
        table.setRowHeight(30); // Aumenta lo spazio tra le righe
        table.setShowHorizontalLines(true); // Mostra solo le linee orizzontali
        table.setShowVerticalLines(false); // Nascondi le linee verticali
        table.setIntercellSpacing(new Dimension(0, 1)); // Imposta la spaziatura tra le celle
        table.setGridColor(new Color(249, 247, 247)); // Colore delle righe divisorie

        // Renderer per le celle della tabella
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(JLabel.CENTER); // Centra il contenuto delle celle
        table.setDefaultRenderer(Object.class, cellRenderer); // Imposta il renderer per le celle

        // Imposta il renderer per centrare i titoli
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setBackground(new Color(63, 114, 175));
        headerRenderer.setForeground(new Color(249, 247, 247));
        headerRenderer.setHorizontalAlignment(JLabel.CENTER);
        header.setDefaultRenderer(headerRenderer); // Imposta il renderer per l'intestazione

        // Adatta l'altezza dello JScrollPane alla tabella
        int rowCount = table.getRowCount();
        int rowHeight = table.getRowHeight();
        int totalHeight = rowCount * rowHeight;
        // Aggiungi l'altezza dell'intestazione
        totalHeight += header.getPreferredSize().height;

        // Imposta l'altezza preferita dello JScrollPane
        scrollPane.setPreferredSize(new Dimension(scrollPane.getWidth(), totalHeight));

        // Aggiorna il layout
        scrollPane.revalidate();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        LoginPage = new javax.swing.JPanel();
        RegistratiLabel = new javax.swing.JLabel();
        Username = new javax.swing.JTextField();
        Password = new javax.swing.JPasswordField();
        Registrati = new javax.swing.JButton();
        hideShow = new javax.swing.JButton();
        SfondoLogin = new javax.swing.JLabel();
        Invio = new javax.swing.JButton();
        Modifica = new javax.swing.JPanel();
        PasswordM = new javax.swing.JTextField();
        UsernameM = new javax.swing.JTextField();
        MailM = new javax.swing.JTextField();
        HomeButton1 = new javax.swing.JButton();
        ConfermaM = new javax.swing.JButton();
        Cancella = new javax.swing.JButton();
        SfondoModifica = new javax.swing.JLabel();
        Home = new javax.swing.JPanel();
        Facile = new javax.swing.JButton();
        Medio = new javax.swing.JButton();
        Difficile = new javax.swing.JButton();
        ClassificaBottone = new javax.swing.JButton();
        ModificaBottone = new javax.swing.JButton();
        SfondoHome = new javax.swing.JLabel();
        Ranking = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        classificaTableFacile = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        classificaTableMedio = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        classificaTableDifficile = new javax.swing.JTable();
        FacileR = new javax.swing.JButton();
        MedioR = new javax.swing.JButton();
        DifficileR = new javax.swing.JButton();
        BackHome2 = new javax.swing.JButton();
        SfondoRanking = new javax.swing.JLabel();
        Game = new javax.swing.JPanel();
        FacileText = new javax.swing.JLabel();
        MedioText = new javax.swing.JLabel();
        DifficileText = new javax.swing.JLabel();
        Timer = new javax.swing.JLabel();
        InputText = new javax.swing.JTextArea();
        Refresh = new javax.swing.JButton();
        Send = new javax.swing.JButton();
        Back = new javax.swing.JButton();
        SfondoGame = new javax.swing.JLabel();
        RegisterPage = new javax.swing.JPanel();
        UsernameR = new javax.swing.JTextField();
        Mail = new javax.swing.JTextField();
        PasswordR = new javax.swing.JPasswordField();
        ConPasswordR = new javax.swing.JPasswordField();
        Conferma = new javax.swing.JButton();
        HomeButton = new javax.swing.JButton();
        SfondoRegister = new javax.swing.JLabel();
        Classifica = new javax.swing.JPanel();
        MioPunteggio = new javax.swing.JLabel();
        Secondo = new javax.swing.JLabel();
        Posizione = new javax.swing.JLabel();
        UserClassifica = new javax.swing.JLabel();
        Terzo = new javax.swing.JLabel();
        Primo = new javax.swing.JLabel();
        PunteggioPrimo = new javax.swing.JLabel();
        PunteggioSecondo = new javax.swing.JLabel();
        PunteggioTerzo = new javax.swing.JLabel();
        QuartoPosto = new javax.swing.JLabel();
        Quarto = new javax.swing.JLabel();
        PunteggioQuarto = new javax.swing.JLabel();
        QuintoPosto = new javax.swing.JLabel();
        Quinto = new javax.swing.JLabel();
        PunteggioQuinto = new javax.swing.JLabel();
        Home2 = new javax.swing.JButton();
        SfondoClassifica = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(new java.awt.Dimension(1920, 1020));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        LoginPage.setPreferredSize(new java.awt.Dimension(1920, 1020));
        LoginPage.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        RegistratiLabel.setFont(new java.awt.Font("Inter", 1, 24)); // NOI18N
        RegistratiLabel.setForeground(new java.awt.Color(255, 255, 255));
        RegistratiLabel.setText("Non hai un account? Registrati");
        LoginPage.add(RegistratiLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 760, 440, -1));

        Username.setFont(new java.awt.Font("Inter", 0, 24)); // NOI18N
        Username.setForeground(new java.awt.Color(255, 255, 255));
        Username.setToolTipText("Username");
        Username.setBorder(null);
        Username.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UsernameActionPerformed(evt);
            }
        });
        LoginPage.add(Username, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 330, 630, 35));

        Password.setFont(new java.awt.Font("Inter", 0, 24)); // NOI18N
        Password.setForeground(new java.awt.Color(255, 255, 255));
        Password.setBorder(null);
        LoginPage.add(Password, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 560, 630, 35));

        Registrati.setFont(new java.awt.Font("Inter", 1, 24)); // NOI18N
        Registrati.setForeground(new java.awt.Color(255, 255, 255));
        Registrati.setBorder(null);
        Registrati.setBorderPainted(false);
        Registrati.setContentAreaFilled(false);
        Registrati.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Registrati.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RegistratiActionPerformed(evt);
            }
        });
        LoginPage.add(Registrati, new org.netbeans.lib.awtextra.AbsoluteConstraints(1005, 760, 130, 30));

        hideShow.setBorder(null);
        hideShow.setContentAreaFilled(false);
        hideShow.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        hideShow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hideShowActionPerformed(evt);
            }
        });
        LoginPage.add(hideShow, new org.netbeans.lib.awtextra.AbsoluteConstraints(1260, 560, 40, 30));

        SfondoLogin.setIcon(new javax.swing.ImageIcon(getClass().getResource("/typehard/Image/sfondoLoginHide.png"))); // NOI18N
        SfondoLogin.setText("jLabel1");
        SfondoLogin.setMaximumSize(new java.awt.Dimension(1920, 1080));
        SfondoLogin.setMinimumSize(new java.awt.Dimension(1920, 1080));
        SfondoLogin.setPreferredSize(new java.awt.Dimension(1920, 1080));
        LoginPage.add(SfondoLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        Invio.setBorder(null);
        Invio.setContentAreaFilled(false);
        Invio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                InvioActionPerformed(evt);
            }
        });
        LoginPage.add(Invio, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 880, 120, -1));

        getContentPane().add(LoginPage, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        Modifica.setMaximumSize(new java.awt.Dimension(1920, 1080));
        Modifica.setMinimumSize(new java.awt.Dimension(1920, 1080));
        Modifica.setPreferredSize(new java.awt.Dimension(1920, 1080));
        Modifica.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        PasswordM.setFont(new java.awt.Font("Inter", 0, 24)); // NOI18N
        PasswordM.setBorder(null);
        Modifica.add(PasswordM, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 642, 460, 40));

        UsernameM.setFont(new java.awt.Font("Inter", 0, 24)); // NOI18N
        UsernameM.setBorder(null);
        Modifica.add(UsernameM, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 412, 460, 40));

        MailM.setFont(new java.awt.Font("Inter", 0, 24)); // NOI18N
        MailM.setBorder(null);
        Modifica.add(MailM, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 412, 460, 40));

        HomeButton1.setToolTipText("");
        HomeButton1.setBorder(null);
        HomeButton1.setContentAreaFilled(false);
        HomeButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        HomeButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HomeButton1ActionPerformed(evt);
            }
        });
        Modifica.add(HomeButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 60, 320, 100));

        ConfermaM.setBorder(null);
        ConfermaM.setContentAreaFilled(false);
        ConfermaM.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConfermaMActionPerformed(evt);
            }
        });
        Modifica.add(ConfermaM, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 820, 410, 70));

        Cancella.setBorder(null);
        Cancella.setContentAreaFilled(false);
        Cancella.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancellaActionPerformed(evt);
            }
        });
        Modifica.add(Cancella, new org.netbeans.lib.awtextra.AbsoluteConstraints(1090, 820, 400, 70));

        SfondoModifica.setIcon(new javax.swing.ImageIcon(getClass().getResource("/typehard/Image/sfondoModifica.png"))); // NOI18N
        SfondoModifica.setText("jLabel1");
        SfondoModifica.setMaximumSize(new java.awt.Dimension(1920, 1080));
        SfondoModifica.setMinimumSize(new java.awt.Dimension(1920, 1080));
        Modifica.add(SfondoModifica, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        getContentPane().add(Modifica, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        Home.setMaximumSize(new java.awt.Dimension(1920, 1080));
        Home.setMinimumSize(new java.awt.Dimension(1920, 1080));
        Home.setPreferredSize(new java.awt.Dimension(1920, 1080));
        Home.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Facile.setBorder(null);
        Facile.setContentAreaFilled(false);
        Facile.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Facile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FacileActionPerformed(evt);
            }
        });
        Home.add(Facile, new org.netbeans.lib.awtextra.AbsoluteConstraints(162, 320, 440, 430));

        Medio.setBorder(null);
        Medio.setBorderPainted(false);
        Medio.setContentAreaFilled(false);
        Medio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Medio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MedioActionPerformed(evt);
            }
        });
        Home.add(Medio, new org.netbeans.lib.awtextra.AbsoluteConstraints(745, 320, 430, 430));

        Difficile.setBorder(null);
        Difficile.setBorderPainted(false);
        Difficile.setContentAreaFilled(false);
        Difficile.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Difficile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DifficileActionPerformed(evt);
            }
        });
        Home.add(Difficile, new org.netbeans.lib.awtextra.AbsoluteConstraints(1325, 320, 430, 430));

        ClassificaBottone.setBorder(null);
        ClassificaBottone.setBorderPainted(false);
        ClassificaBottone.setContentAreaFilled(false);
        ClassificaBottone.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ClassificaBottone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClassificaBottoneActionPerformed(evt);
            }
        });
        Home.add(ClassificaBottone, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 865, 510, 110));

        ModificaBottone.setBorder(null);
        ModificaBottone.setContentAreaFilled(false);
        ModificaBottone.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ModificaBottone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ModificaBottoneActionPerformed(evt);
            }
        });
        Home.add(ModificaBottone, new org.netbeans.lib.awtextra.AbsoluteConstraints(1690, 70, 80, 80));

        SfondoHome.setIcon(new javax.swing.ImageIcon(getClass().getResource("/typehard/Image/SfondoHome.png"))); // NOI18N
        SfondoHome.setMaximumSize(new java.awt.Dimension(1920, 1080));
        SfondoHome.setMinimumSize(new java.awt.Dimension(1920, 1080));
        SfondoHome.setPreferredSize(new java.awt.Dimension(1920, 1080));
        Home.add(SfondoHome, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        getContentPane().add(Home, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        Ranking.setMaximumSize(new java.awt.Dimension(1920, 1080));
        Ranking.setMinimumSize(new java.awt.Dimension(1920, 1080));
        Ranking.setPreferredSize(new java.awt.Dimension(1920, 1080));
        Ranking.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setBorder(null);

        classificaTableFacile.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 18)); // NOI18N
        classificaTableFacile.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        classificaTableFacile.setOpaque(false);
        jScrollPane1.setViewportView(classificaTableFacile);

        Ranking.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 390, 1160, -1));

        jScrollPane2.setBorder(null);

        classificaTableMedio.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 18)); // NOI18N
        classificaTableMedio.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        classificaTableMedio.setOpaque(false);
        jScrollPane2.setViewportView(classificaTableMedio);

        Ranking.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 390, 1160, -1));

        jScrollPane3.setBorder(null);
        jScrollPane3.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 18)); // NOI18N
        jScrollPane3.setOpaque(false);

        classificaTableDifficile.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 18)); // NOI18N
        classificaTableDifficile.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        classificaTableDifficile.setOpaque(false);
        jScrollPane3.setViewportView(classificaTableDifficile);

        Ranking.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 390, 1160, -1));

        FacileR.setBorder(null);
        FacileR.setContentAreaFilled(false);
        FacileR.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        FacileR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FacileRActionPerformed(evt);
            }
        });
        Ranking.add(FacileR, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 250, 380, 100));

        MedioR.setToolTipText("");
        MedioR.setBorder(null);
        MedioR.setContentAreaFilled(false);
        MedioR.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MedioR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MedioRActionPerformed(evt);
            }
        });
        Ranking.add(MedioR, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 250, 380, 100));

        DifficileR.setBorder(null);
        DifficileR.setContentAreaFilled(false);
        DifficileR.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DifficileR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DifficileRActionPerformed(evt);
            }
        });
        Ranking.add(DifficileR, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 250, 370, 100));

        BackHome2.setBorder(null);
        BackHome2.setContentAreaFilled(false);
        BackHome2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BackHome2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackHome2ActionPerformed(evt);
            }
        });
        Ranking.add(BackHome2, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 60, 310, 110));

        SfondoRanking.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 18)); // NOI18N
        SfondoRanking.setIcon(new javax.swing.ImageIcon(getClass().getResource("/typehard/Image/sfondoRanking.png"))); // NOI18N
        SfondoRanking.setText("jLabel1");
        SfondoRanking.setMaximumSize(new java.awt.Dimension(1920, 1080));
        SfondoRanking.setMinimumSize(new java.awt.Dimension(1920, 1080));
        Ranking.add(SfondoRanking, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        getContentPane().add(Ranking, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        Game.setMaximumSize(new java.awt.Dimension(1920, 1080));
        Game.setMinimumSize(new java.awt.Dimension(1920, 1080));
        Game.setPreferredSize(new java.awt.Dimension(1920, 1080));
        Game.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        FacileText.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 50)); // NOI18N
        FacileText.setText("anno palla tempo avevamo massa bisogno perdere chiesto molte papà");
        FacileText.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        FacileText.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        Game.add(FacileText, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 320, 690, 450));

        MedioText.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 38)); // NOI18N
        MedioText.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Game.add(MedioText, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 300, 710, 510));

        DifficileText.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 28)); // NOI18N
        DifficileText.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Game.add(DifficileText, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 310, 720, 510));

        Timer.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 65)); // NOI18N
        Timer.setText("00:00");
        Game.add(Timer, new org.netbeans.lib.awtextra.AbsoluteConstraints(1350, 290, -1, -1));

        InputText.setColumns(20);
        InputText.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 20)); // NOI18N
        InputText.setRows(5);
        InputText.setText("Inserisci il testo qui...");
        InputText.setBorder(null);
        InputText.setOpaque(false);
        InputText.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                InputTextFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                InputTextFocusLost(evt);
            }
        });
        InputText.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                InputTextKeyTyped(evt);
            }
        });
        Game.add(InputText, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 530, 660, -1));

        Refresh.setAutoscrolls(true);
        Refresh.setBorder(null);
        Refresh.setContentAreaFilled(false);
        Refresh.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Refresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RefreshActionPerformed(evt);
            }
        });
        Game.add(Refresh, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 830, 60, 70));

        Send.setBorder(null);
        Send.setBorderPainted(false);
        Send.setContentAreaFilled(false);
        Send.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Send.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SendActionPerformed(evt);
            }
        });
        Game.add(Send, new org.netbeans.lib.awtextra.AbsoluteConstraints(1300, 830, 280, 80));

        Back.setBorder(null);
        Back.setContentAreaFilled(false);
        Back.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });
        Game.add(Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 60, 340, 100));

        SfondoGame.setIcon(new javax.swing.ImageIcon(getClass().getResource("/typehard/Image/SfondoGame.png"))); // NOI18N
        SfondoGame.setText("jLabel1");
        SfondoGame.setMaximumSize(new java.awt.Dimension(1920, 1080));
        SfondoGame.setMinimumSize(new java.awt.Dimension(1920, 1080));
        SfondoGame.setPreferredSize(new java.awt.Dimension(1920, 1080));
        Game.add(SfondoGame, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        getContentPane().add(Game, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        RegisterPage.setMaximumSize(new java.awt.Dimension(1920, 1080));
        RegisterPage.setMinimumSize(new java.awt.Dimension(1920, 1080));
        RegisterPage.setPreferredSize(new java.awt.Dimension(1920, 1080));
        RegisterPage.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        UsernameR.setFont(new java.awt.Font("Inter", 0, 24)); // NOI18N
        UsernameR.setBorder(null);
        RegisterPage.add(UsernameR, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 400, 460, 40));

        Mail.setFont(new java.awt.Font("Inter", 0, 24)); // NOI18N
        Mail.setBorder(null);
        RegisterPage.add(Mail, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 400, 460, 40));

        PasswordR.setFont(new java.awt.Font("Inter", 0, 24)); // NOI18N
        PasswordR.setBorder(null);
        PasswordR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PasswordRActionPerformed(evt);
            }
        });
        RegisterPage.add(PasswordR, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 632, 460, 40));

        ConPasswordR.setFont(new java.awt.Font("Inter", 0, 24)); // NOI18N
        ConPasswordR.setBorder(null);
        RegisterPage.add(ConPasswordR, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 632, 460, 40));

        Conferma.setBorder(null);
        Conferma.setBorderPainted(false);
        Conferma.setContentAreaFilled(false);
        Conferma.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Conferma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConfermaActionPerformed(evt);
            }
        });
        RegisterPage.add(Conferma, new org.netbeans.lib.awtextra.AbsoluteConstraints(755, 820, 420, 70));

        HomeButton.setToolTipText("");
        HomeButton.setBorder(null);
        HomeButton.setContentAreaFilled(false);
        HomeButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        HomeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HomeButtonActionPerformed(evt);
            }
        });
        RegisterPage.add(HomeButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 60, 320, 110));

        SfondoRegister.setIcon(new javax.swing.ImageIcon(getClass().getResource("/typehard/Image/SfondoRegister.png"))); // NOI18N
        SfondoRegister.setText("jLabel1");
        SfondoRegister.setMinimumSize(new java.awt.Dimension(1920, 1080));
        SfondoRegister.setPreferredSize(new java.awt.Dimension(1920, 1080));
        RegisterPage.add(SfondoRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        getContentPane().add(RegisterPage, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        Classifica.setMaximumSize(new java.awt.Dimension(1920, 1080));
        Classifica.setMinimumSize(new java.awt.Dimension(1920, 1080));
        Classifica.setPreferredSize(new java.awt.Dimension(1920, 1080));
        Classifica.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        MioPunteggio.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 36)); // NOI18N
        MioPunteggio.setText("1000");
        Classifica.add(MioPunteggio, new org.netbeans.lib.awtextra.AbsoluteConstraints(1340, 330, 90, 50));

        Secondo.setFont(new java.awt.Font("JetBrains Mono Medium", 1, 28)); // NOI18N
        Secondo.setForeground(new java.awt.Color(255, 255, 255));
        Secondo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Secondo.setText("Username");
        Classifica.add(Secondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 570, 230, -1));

        Posizione.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 36)); // NOI18N
        Posizione.setText("22.");
        Classifica.add(Posizione, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 330, -1, -1));

        UserClassifica.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 36)); // NOI18N
        UserClassifica.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        UserClassifica.setText("Username");
        Classifica.add(UserClassifica, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 330, 760, -1));

        Terzo.setFont(new java.awt.Font("JetBrains Mono Medium", 1, 28)); // NOI18N
        Terzo.setForeground(new java.awt.Color(255, 255, 255));
        Terzo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Terzo.setText("Username");
        Classifica.add(Terzo, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 600, 250, -1));

        Primo.setFont(new java.awt.Font("JetBrains Mono Medium", 1, 28)); // NOI18N
        Primo.setForeground(new java.awt.Color(255, 255, 255));
        Primo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Primo.setText("Username");
        Classifica.add(Primo, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 520, 330, -1));

        PunteggioPrimo.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 42)); // NOI18N
        PunteggioPrimo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PunteggioPrimo.setText("1000");
        Classifica.add(PunteggioPrimo, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 710, 330, -1));

        PunteggioSecondo.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 38)); // NOI18N
        PunteggioSecondo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PunteggioSecondo.setText("1000");
        Classifica.add(PunteggioSecondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 740, 260, -1));

        PunteggioTerzo.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 36)); // NOI18N
        PunteggioTerzo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PunteggioTerzo.setText("1000");
        Classifica.add(PunteggioTerzo, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 750, 270, -1));

        QuartoPosto.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 32)); // NOI18N
        QuartoPosto.setText("4.");
        Classifica.add(QuartoPosto, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 890, 40, 50));

        Quarto.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 28)); // NOI18N
        Quarto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Quarto.setText("Username");
        Classifica.add(Quarto, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 900, 280, -1));

        PunteggioQuarto.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 32)); // NOI18N
        PunteggioQuarto.setText("1000");
        Classifica.add(PunteggioQuarto, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 890, -1, 50));

        QuintoPosto.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 32)); // NOI18N
        QuintoPosto.setText("5.");
        Classifica.add(QuintoPosto, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 890, -1, 50));

        Quinto.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 28)); // NOI18N
        Quinto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Quinto.setText("AndFranc2712");
        Classifica.add(Quinto, new org.netbeans.lib.awtextra.AbsoluteConstraints(1080, 900, 280, -1));

        PunteggioQuinto.setFont(new java.awt.Font("JetBrains Mono Medium", 0, 32)); // NOI18N
        PunteggioQuinto.setText("1000");
        Classifica.add(PunteggioQuinto, new org.netbeans.lib.awtextra.AbsoluteConstraints(1360, 890, -1, 50));

        Home2.setBorder(null);
        Home2.setContentAreaFilled(false);
        Home2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Home2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Home2ActionPerformed(evt);
            }
        });
        Classifica.add(Home2, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 60, 350, 110));

        SfondoClassifica.setIcon(new javax.swing.ImageIcon(getClass().getResource("/typehard/Image/SfondoClassifica.png"))); // NOI18N
        SfondoClassifica.setText("jLabel1");
        SfondoClassifica.setMaximumSize(new java.awt.Dimension(1920, 1080));
        SfondoClassifica.setMinimumSize(new java.awt.Dimension(1920, 1080));
        SfondoClassifica.setPreferredSize(new java.awt.Dimension(1920, 1080));
        Classifica.add(SfondoClassifica, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        getContentPane().add(Classifica, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1080));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void checkInputAndSend() {
        String inputText = InputText.getText().trim();
        String[] inputWords = inputText.split("\\s+");
        int requiredWords;
        switch (currentMode) {
            case "facile":
                requiredWords = 10;
                break;
            case "medio":
                requiredWords = 25;
                break;
            case "difficile":
                requiredWords = 50;
                break;
            default:
                requiredWords = 0;
                break;
        } // Verifica che il numero di parole sia corretto e che l'ultima parola sia corretta 
        if (inputWords.length == requiredWords) { // Ottieni le parole di confronto 
            String[] compareWords = getCompareText(currentMode).split("\\s+");
            if (inputWords[inputWords.length - 1].equals(compareWords[inputWords.length - 1])) {
                SendActionPerformed(null);
            }
        }
    }

    private String getCompareText(String mode) {
        String text = "";
        switch (mode) {
            case "facile":
                text = FacileText.getText();
                break;
            case "medio":
                text = MedioText.getText();
                break;
            case "difficile":
                text = DifficileText.getText();
                break;
        }
        return text.replace("<html><body style='width:500px;'>", "").replace("</body></html>", "").trim();
    }

    private void UsernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UsernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UsernameActionPerformed

    private void PasswordRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PasswordRActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PasswordRActionPerformed

    private void RegistratiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegistratiActionPerformed
        // TODO add your handling code here:
        LoginPage.setVisible(false);
        RegisterPage.setVisible(true);
    }//GEN-LAST:event_RegistratiActionPerformed

    private void ConfermaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfermaActionPerformed

        // Controllo sulla corrispondenza delle password
        if (!new String(PasswordR.getPassword()).equals(new String(ConPasswordR.getPassword()))) {
            JOptionPane.showMessageDialog(this, "Le password non corrispondono!");
            return;
        }

        // Controllo sulla lunghezza del nome utente
        if (UsernameR.getText().length() <= 5) {
            JOptionPane.showMessageDialog(this, "Il nome utente deve essere più lungo di 5 caratteri!");
            return;
        }

        // Controllo sulla complessità della password
        String password = new String(PasswordR.getPassword());
        if (!isPasswordValid(password)) {
            JOptionPane.showMessageDialog(this, "La password deve contenere almeno 8 caratteri, una maiuscola e un numero!");
            return;
        }

        try {
            connectToServer();
            out.println("register");
            out.println(UsernameR.getText());
            out.println(password);
            out.println(Mail.getText());
            String response = in.readLine();
            if (response.equals("registered")) {
                LoginPage.setVisible(true);
                RegisterPage.setVisible(false);
            } else if (response.equals("exists")) {
                JOptionPane.showMessageDialog(this, "Utente già esistente!");
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Nessuna connesione con il server!");
        }


    }//GEN-LAST:event_ConfermaActionPerformed

    private boolean isPasswordValid(String password) {
        if (password.length() < 8) {
            return false;
        }
        boolean hasUppercase = false;
        boolean hasNumber = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            }
            if (Character.isDigit(c)) {
                hasNumber = true;
            }
        }
        return hasUppercase && hasNumber;
    }

    private void InvioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_InvioActionPerformed
        // TODO add your handling code here:
        try {
            connectToServer();
            out.println("login");
            out.println(Username.getText());
            out.println(new String(Password.getPassword()));
            String response = in.readLine();
            if (response.equals("success")) {
                LoginPage.setVisible(false);
                Home.setVisible(true);
                loggedInUser = Username.getText().toLowerCase();
                Username.setText("");
                Password.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password!");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Mancata connesione con il server!");
        }
    }//GEN-LAST:event_InvioActionPerformed

    private void HomeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HomeButtonActionPerformed
        // TODO add your handling code here:
        LoginPage.setVisible(true);
        RegisterPage.setVisible(false);
    }//GEN-LAST:event_HomeButtonActionPerformed

    private void startTimer() {
        // Configurazione e avvio del timer
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                time++;
                int minutes = time / 60;
                int seconds = time % 60;
                Timer.setText(String.format("%02d:%02d", minutes, seconds)); // Aggiorna la label con il tempo in formato mm:ss
            }
        });
        timerStarted = true;
        timer.start();
    }

    private void stopTimer() {
        // Ferma e resetta il timer
        if (timer != null) {
            timer.stop();
        }
        timerStarted = false;
        time = 0;
        Timer.setText("00:00"); // Reset della label del timer
    }
    private void FacileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FacileActionPerformed
        Home.setVisible(false);
        Game.setVisible(true);
        FacileText.setVisible(true);
        MedioText.setVisible(false);
        DifficileText.setVisible(false);
        InputText.setText("Inserisci il testo qui...");
        stopTimer();
        currentMode = "facile";
        requestWordsFromServer(currentMode, FacileText);
    }//GEN-LAST:event_FacileActionPerformed

    private void MedioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MedioActionPerformed
        // TODO add your handling code here:
        Home.setVisible(false);
        Game.setVisible(true);
        FacileText.setVisible(false);
        MedioText.setVisible(true);
        DifficileText.setVisible(false);
        InputText.setText("Inserisci il testo qui...");
        stopTimer();
        currentMode = "medio";
        requestWordsFromServer(currentMode, MedioText);
    }//GEN-LAST:event_MedioActionPerformed

    private void DifficileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DifficileActionPerformed
        // TODO add your handling code here:
        Home.setVisible(false);
        Game.setVisible(true);
        MedioText.setVisible(false);
        FacileText.setVisible(false);
        DifficileText.setVisible(true);
        InputText.setText("Inserisci il testo qui...");
        stopTimer();
        currentMode = "difficile";
        requestWordsFromServer(currentMode, DifficileText);
    }//GEN-LAST:event_DifficileActionPerformed

    // Metodo comune per richiedere parole dal server e impostarle nella JLabel 
    private void requestWordsFromServer(String mode, JLabel label) {
        try {
            connectToServer();
            out.println(mode); // Richiesta per la modalità specifica 
            StringBuilder wordsBuilder = new StringBuilder("<html><body style='width:500px;'>");
            String word;
            while (!(word = in.readLine()).equals("end")) {
                wordsBuilder.append(word).append(" ");
            }
            wordsBuilder.append("</body></html>");
            label.setText(wordsBuilder.toString());
            label.setVisible(true); // Assicura che la label sia visibile 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void ClassificaBottoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClassificaBottoneActionPerformed
        // TODO add your handling code here:
        Home.setVisible(false);
        Ranking.setVisible(true);
        caricaTutteLeClassifiche();

    }//GEN-LAST:event_ClassificaBottoneActionPerformed

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        // TODO add your handling code here:
        Game.setVisible(false);
        Home.setVisible(true);

    }//GEN-LAST:event_BackActionPerformed

    private void RefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RefreshActionPerformed
        // TODO add your handling code here:
        InputText.setText("Inserisci il testo qui...");
        stopTimer();
        if (currentMode != null) {
            switch (currentMode) {
                case "facile":
                    requestWordsFromServer(currentMode, FacileText);
                    break;
                case "medio":
                    requestWordsFromServer(currentMode, MedioText);
                    break;
                case "difficile":
                    requestWordsFromServer(currentMode, DifficileText);
                    break;
            }
        }
    }//GEN-LAST:event_RefreshActionPerformed

    private void SendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SendActionPerformed
        try {
            connectToServer();
            out.println("calculate_score");
            out.println(currentMode);
            out.println(InputText.getText());
            out.println(time); // Invia il tempo impiegato 
            int score = Integer.parseInt(in.readLine());
            MioPunteggio.setText("" + score);
            stopTimer();
            caricaClassifica();
            Classifica.setVisible(true);
            Game.setVisible(false);
            InputText.setText("Inserisci il testo qui...");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }//GEN-LAST:event_SendActionPerformed

    private void caricaClassifica() {
        try {
            connectToServer();
            out.println("get_classifica");
            out.println(currentMode); // Invia la modalità corrente

            String[] top5 = new String[5];
            int count = 0;
            String line = null;
            while (count < 5) {
                line = in.readLine();
                if (line.equals("end")) {
                    break;
                }
                top5[count++] = line;
            }

            if (count > 0) {
                String[] primo = top5[0].split(" ");
                Primo.setText(primo[0]);
                PunteggioPrimo.setText(primo[1]);
            }
            if (count > 1) {
                String[] secondo = top5[1].split(" ");
                Secondo.setText(secondo[0]);
                PunteggioSecondo.setText(secondo[1]);
            }
            if (count > 2) {
                String[] terzo = top5[2].split(" ");
                Terzo.setText(terzo[0]);
                PunteggioTerzo.setText(terzo[1]);
            }
            if (count > 3) {
                String[] quarto = top5[3].split(" ");
                Quarto.setText(quarto[0]);
                PunteggioQuarto.setText(quarto[1]);
            }
            if (count > 4) {
                String[] quinto = top5[4].split(" ");
                Quinto.setText(quinto[0]);
                PunteggioQuinto.setText(quinto[1]);
            }

            // Leggi la posizione dello username logato
            String posizioneString = in.readLine();
            if (!posizioneString.equals("end")) {
                int posizione = Integer.parseInt(posizioneString);
                Posizione.setText(posizione + ".");
                UserClassifica.setText("" + loggedInUser);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void caricaTutteLeClassifiche() {

        try {
            connectToServer();
            out.println("get_all_classifiche");

            String mode = "";
            DefaultTableModel modelFacile = new DefaultTableModel() {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // Rendi la tabella non editabile 
                }
            };
            DefaultTableModel modelMedio = new DefaultTableModel() {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // Rendi la tabella non editabile 
                }
            };
            DefaultTableModel modelDifficile = new DefaultTableModel() {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // Rendi la tabella non editabile 
                }
            };
            modelFacile.addColumn("Posizione");
            modelFacile.addColumn("Username");
            modelFacile.addColumn("Punteggio");
            modelMedio.addColumn("Posizione");
            modelMedio.addColumn("Username");
            modelMedio.addColumn("Punteggio");
            modelDifficile.addColumn("Posizione");
            modelDifficile.addColumn("Username");
            modelDifficile.addColumn("Punteggio");

            String line;
            int posizione = 1;
            while (!(line = in.readLine()).equals("end_all")) {
                if (line.startsWith("MODE ")) {
                    mode = line.split(" ")[1];
                    posizione = 1;
                } else if (!line.equals("end_mode")) {
                    String[] parts = line.split(" ");
                    switch (mode) {
                        case "facile":
                            modelFacile.addRow(new Object[]{posizione++, parts[0], parts[1]});
                            break;
                        case "medio":
                            modelMedio.addRow(new Object[]{posizione++, parts[0], parts[1]});
                            break;
                        case "difficile":
                            modelDifficile.addRow(new Object[]{posizione++, parts[0], parts[1]});
                            break;
                    }
                }
            }

            classificaTableFacile.setModel(modelFacile);
            classificaTableMedio.setModel(modelMedio);
            classificaTableDifficile.setModel(modelDifficile);

        } catch (IOException e) {
            e.printStackTrace();
        }
        styleTable(classificaTableFacile, jScrollPane1);
        styleTable(classificaTableMedio, jScrollPane2);
        styleTable(classificaTableDifficile, jScrollPane3);
    }


    private void Home2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home2ActionPerformed
        // TODO add your handling code here:
        Classifica.setVisible(false);
        Home.setVisible(true);
    }//GEN-LAST:event_Home2ActionPerformed

    private void InputTextFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_InputTextFocusGained
        // TODO add your handling code here:
        if (InputText.getText().equals("Inserisci il testo qui...")) {
            InputText.setText("");
        }
    }//GEN-LAST:event_InputTextFocusGained

    private void InputTextFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_InputTextFocusLost
        // TODO add your handling code here:
        if (InputText.getText().isEmpty()) {
            InputText.setText("Inserisci il testo qui...");
        }
    }//GEN-LAST:event_InputTextFocusLost

    private void InputTextKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InputTextKeyTyped
        // TODO add your handling code here:
        if (!timerStarted) {
            startTimer();
        }
    }//GEN-LAST:event_InputTextKeyTyped

    private void MedioRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MedioRActionPerformed
        // TODO add your handling code here:
        jScrollPane1.setVisible(false);
        jScrollPane2.setVisible(true);
        jScrollPane3.setVisible(false);
    }//GEN-LAST:event_MedioRActionPerformed

    private void FacileRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FacileRActionPerformed
        // TODO add your handling code here:
        jScrollPane1.setVisible(true);
        jScrollPane2.setVisible(false);
        jScrollPane3.setVisible(false);
    }//GEN-LAST:event_FacileRActionPerformed

    private void DifficileRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DifficileRActionPerformed
        // TODO add your handling code here:
        jScrollPane1.setVisible(false);
        jScrollPane2.setVisible(false);
        jScrollPane3.setVisible(true);
    }//GEN-LAST:event_DifficileRActionPerformed

    private void BackHome2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackHome2ActionPerformed
        // TODO add your handling code here:
        Ranking.setVisible(false);
        Home.setVisible(true);
    }//GEN-LAST:event_BackHome2ActionPerformed

    private void hideShowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hideShowActionPerformed
        // TODO add your handling code here:
        if (isPasswordVisible) {
            Password.setEchoChar('*'); // Nasconde la password 
            SfondoLogin.setIcon(hideIcon); // Imposta l'icona "Nascondi" 
        } else {
            Password.setEchoChar((char) 0); // Mostra la password 
            SfondoLogin.setIcon(showIcon); // Imposta l'icona "Mostra" 
        }
        isPasswordVisible = !isPasswordVisible; // Inverte lo stato della visibilità
    }//GEN-LAST:event_hideShowActionPerformed

    private void ModificaBottoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ModificaBottoneActionPerformed
        // TODO add your handling code here:
        // Nascondi la pagina principale e mostra la pagina di modifica
        Home.setVisible(false);
        Modifica.setVisible(true);

        // Chiedi i dati dell'utente loggato
        try {
            connectToServer();
            out.println("get_user_data"); // Invia un comando per ottenere i dati dell'utente loggato
            out.println(loggedInUser.toLowerCase()); // Invia il nome utente loggato

            // Leggi i dati restituiti dal server
            String userData = in.readLine(); // Dati dell'utente in formato "username,password,mail"
            if (userData != null) {
                String[] parts = userData.split(",");
                if (parts.length == 3) {
                    UsernameM.setText(parts[0]); // Imposta il nome utente
                    PasswordM.setText(parts[1]); // Imposta la password
                    MailM.setText(parts[2]); // Imposta l'email
                } else {
                    JOptionPane.showMessageDialog(this, "Dati dell'utente non validi!");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Errore nella connessione al server!");
        }

    }//GEN-LAST:event_ModificaBottoneActionPerformed

    private void HomeButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HomeButton1ActionPerformed
        // TODO add your handling code here:
        Modifica.setVisible(false);
        Home.setVisible(true);
    }//GEN-LAST:event_HomeButton1ActionPerformed

    private void ConfermaMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfermaMActionPerformed
        // TODO add your handling code here:
        // Ottieni i nuovi valori dai campi di testo
        String newUsername = UsernameM.getText();
        String newEmail = MailM.getText();
        String newPassword = PasswordM.getText();

        // Controlla se i campi sono validi
        if (newUsername.isEmpty() || newPassword.isEmpty() || newEmail.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tutti i campi devono essere riempiti!");
            return;
        }
        if (!isPasswordValid(newPassword)) {
            JOptionPane.showMessageDialog(this, "La password deve contenere almeno 8 caratteri, una maiuscola e un numero!");
            return;
        }

        // Invia i dati al server per l'aggiornamento
        try {
            connectToServer();
            out.println("update_user"); // Comando per aggiornare l'utente
            out.println(loggedInUser.toLowerCase()); // Invia il nome utente loggato
            out.println(newUsername);   // Nuovo nome utente
            out.println(newPassword);    // Nuova password
            out.println(newEmail);       // Nuova email

            String response = in.readLine(); // Leggi la risposta dal server
            if (response.equals("success")) {
                loggedInUser = newUsername; // Aggiorna il nome utente loggato
                Modifica.setVisible(false);
                Home.setVisible(true);
            } else if (response.equals("username_exists")) {
                JOptionPane.showMessageDialog(this, "Il nome utente esiste già ! Scegli un altro nome utente.");
            } else {
                JOptionPane.showMessageDialog(this, "Errore durante il salvataggio delle modifiche!");
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Errore di connessione al server!");
        }
    }//GEN-LAST:event_ConfermaMActionPerformed

    private void CancellaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancellaActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(this, "Sei sicuro di voler cancellare il tuo account?", "Conferma Cancellazione", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                connectToServer();
                out.println("delete_user"); // Comando per cancellare l'utente
                out.println(loggedInUser);   // Invia il nome utente loggato

                String response = in.readLine(); // Leggi la risposta dal server
                if (response.equals("delete_success")) {
                    JOptionPane.showMessageDialog(this, "Account cancellato con successo!");
                    closeConnection();
                    Modifica.setVisible(false);
                    LoginPage.setVisible(true);
                } else if (response.equals("user_not_found")) {
                    JOptionPane.showMessageDialog(this, "Utente non trovato!");
                }
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Errore di connessione al server!");
            }
        }
    }//GEN-LAST:event_CancellaActionPerformed

    private void connectToServer() throws IOException {
        socket = new Socket("localhost", 12345);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    private void closeConnection() {
        try {
            if (out != null) {
                out.close();
            }
            if (in != null) {
                in.close();
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(JFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JFrame("Tabella con Contenuto Centrato").setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Back;
    private javax.swing.JButton BackHome2;
    private javax.swing.JButton Cancella;
    private javax.swing.JPanel Classifica;
    private javax.swing.JButton ClassificaBottone;
    private javax.swing.JPasswordField ConPasswordR;
    private javax.swing.JButton Conferma;
    private javax.swing.JButton ConfermaM;
    private javax.swing.JButton Difficile;
    private javax.swing.JButton DifficileR;
    private javax.swing.JLabel DifficileText;
    private javax.swing.JButton Facile;
    private javax.swing.JButton FacileR;
    private javax.swing.JLabel FacileText;
    private javax.swing.JPanel Game;
    private javax.swing.JPanel Home;
    private javax.swing.JButton Home2;
    private javax.swing.JButton HomeButton;
    private javax.swing.JButton HomeButton1;
    private javax.swing.JTextArea InputText;
    private javax.swing.JButton Invio;
    private javax.swing.JPanel LoginPage;
    private javax.swing.JTextField Mail;
    private javax.swing.JTextField MailM;
    private javax.swing.JButton Medio;
    private javax.swing.JButton MedioR;
    private javax.swing.JLabel MedioText;
    private javax.swing.JLabel MioPunteggio;
    private javax.swing.JPanel Modifica;
    private javax.swing.JButton ModificaBottone;
    private javax.swing.JPasswordField Password;
    private javax.swing.JTextField PasswordM;
    private javax.swing.JPasswordField PasswordR;
    private javax.swing.JLabel Posizione;
    private javax.swing.JLabel Primo;
    private javax.swing.JLabel PunteggioPrimo;
    private javax.swing.JLabel PunteggioQuarto;
    private javax.swing.JLabel PunteggioQuinto;
    private javax.swing.JLabel PunteggioSecondo;
    private javax.swing.JLabel PunteggioTerzo;
    private javax.swing.JLabel Quarto;
    private javax.swing.JLabel QuartoPosto;
    private javax.swing.JLabel Quinto;
    private javax.swing.JLabel QuintoPosto;
    private javax.swing.JPanel Ranking;
    private javax.swing.JButton Refresh;
    private javax.swing.JPanel RegisterPage;
    private javax.swing.JButton Registrati;
    private javax.swing.JLabel RegistratiLabel;
    private javax.swing.JLabel Secondo;
    private javax.swing.JButton Send;
    private javax.swing.JLabel SfondoClassifica;
    private javax.swing.JLabel SfondoGame;
    private javax.swing.JLabel SfondoHome;
    private javax.swing.JLabel SfondoLogin;
    private javax.swing.JLabel SfondoModifica;
    private javax.swing.JLabel SfondoRanking;
    private javax.swing.JLabel SfondoRegister;
    private javax.swing.JLabel Terzo;
    private javax.swing.JLabel Timer;
    private javax.swing.JLabel UserClassifica;
    private javax.swing.JTextField Username;
    private javax.swing.JTextField UsernameM;
    private javax.swing.JTextField UsernameR;
    private javax.swing.JTable classificaTableDifficile;
    private javax.swing.JTable classificaTableFacile;
    private javax.swing.JTable classificaTableMedio;
    private javax.swing.JButton hideShow;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    // End of variables declaration//GEN-END:variables
}
