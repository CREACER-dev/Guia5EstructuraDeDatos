package front;

import java.awt.CardLayout;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class front extends javax.swing.JFrame {

    private String ubicacion;
    private String accion = "";

    public front() {
        initComponents();
        clicked("home", jPanelHome, jLabelHome);
    }

    private void cambioCard(JPanel jPanel, String card) {
        CardLayout cardH = (CardLayout) jPanel.getLayout();
        cardH.show(jPanel, card);
    }

    private void clicked(String card, JPanel jPanel, JLabel jLabel) {
        JPanel[] jPanels = {jPanelHome, jPanelUniversidad, jPanelCantantes};
        JLabel[] jLabels = {jLabelHome, jLabelUniversidad, jLabelCantantes};
        ubicacion = card;
        cambioCard(jPanelCardsPrincipal, card);
        jPanel.setBackground(Color.WHITE);
        jLabel.setForeground(new Color(113, 30, 34));
        for (JPanel jPanelAux : jPanels) {
            if (jPanelAux != jPanel) {
                jPanelAux.setBackground(new Color(140, 43, 35));
            }
        }
        for (JLabel jLabelAux : jLabels) {
            if (jLabelAux != jLabel) {
                jLabelAux.setForeground(Color.WHITE);
            }
        }
    }

    private void action(String action, String card, JPanel jPanel, JLabel jLabel, boolean tipo) {
        if (tipo) {
            if (!ubicacion.equals(card) && action.equals("entered")) {
                jPanel.setBackground(new Color(113, 30, 34));
                jLabel.setForeground(Color.WHITE);
            } else if (!ubicacion.equals(card) && action.equals("exited")) {
                jPanel.setBackground(new Color(140, 43, 35));
                jLabel.setForeground(Color.WHITE);
            }
        } else {
            if (!accion.equals(card) && action.equals("entered")) {
                jPanel.setBackground(new Color(140, 43, 35));
                jLabel.setForeground(Color.WHITE);
            } else if (!accion.equals(card) && action.equals("exited")) {
                jPanel.setBackground(Color.WHITE);
                jLabel.setForeground(new Color(113, 30, 34));
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanelHome = new javax.swing.JPanel();
        jLabelHome = new javax.swing.JLabel();
        jPanelUniversidad = new javax.swing.JPanel();
        jLabelUniversidad = new javax.swing.JLabel();
        jPanelCantantes = new javax.swing.JPanel();
        jLabelCantantes = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jPanelExit = new javax.swing.JPanel();
        jLabelExit = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanelCardsPrincipal = new javax.swing.JPanel();
        home = new javax.swing.JPanel();
        universidad = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanelAgregarEstudiante = new javax.swing.JPanel();
        jLabelAgregarEstudiante = new javax.swing.JLabel();
        jPanelModificarEstudiante = new javax.swing.JPanel();
        jLabelModificarEstudiante = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jPanelBuscarEstudiante = new javax.swing.JPanel();
        jLabelBuscarEstudiante = new javax.swing.JLabel();
        jPanelBorrarEstudiante = new javax.swing.JPanel();
        jLabelBorrarEstudiante = new javax.swing.JLabel();
        cardsUniversidad = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        jPanelFormAgregarEstudiante = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        cantantes = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanelAgregarCantante = new javax.swing.JPanel();
        jLabelAgregarCantante = new javax.swing.JLabel();
        jPanelModificarCantante = new javax.swing.JPanel();
        jLabelModificarCantante = new javax.swing.JLabel();
        jPanelEliminarCantante = new javax.swing.JPanel();
        jLabelEliminarCantante = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanelBuscarCantante = new javax.swing.JPanel();
        jLabelBuscarCantante = new javax.swing.JLabel();
        jPanelMayorMenorCantante = new javax.swing.JPanel();
        jLabelMayorMenorCantante = new javax.swing.JLabel();
        jPanelMenorMayorCantante = new javax.swing.JPanel();
        jLabelMenorMayorCantante = new javax.swing.JLabel();
        cardsCantantes = new javax.swing.JPanel();
        jPanelPrincipalCantantes = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationByPlatform(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jPanel4.setBackground(new java.awt.Color(140, 43, 35));
        jPanel4.setLayout(new java.awt.GridLayout(0, 1));

        jPanelHome.setBackground(new java.awt.Color(140, 43, 35));

        jLabelHome.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabelHome.setForeground(new java.awt.Color(255, 255, 255));
        jLabelHome.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelHome.setText("Home");
        jLabelHome.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabelHome.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelHomeMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabelHomeMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabelHomeMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanelHomeLayout = new javax.swing.GroupLayout(jPanelHome);
        jPanelHome.setLayout(jPanelHomeLayout);
        jPanelHomeLayout.setHorizontalGroup(
            jPanelHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelHomeLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelHome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanelHomeLayout.setVerticalGroup(
            jPanelHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelHomeLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelHome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(jPanelHome);

        jPanelUniversidad.setBackground(new java.awt.Color(140, 43, 35));

        jLabelUniversidad.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabelUniversidad.setForeground(new java.awt.Color(255, 255, 255));
        jLabelUniversidad.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelUniversidad.setText("Universidad");
        jLabelUniversidad.setToolTipText("");
        jLabelUniversidad.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabelUniversidad.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelUniversidadMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabelUniversidadMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabelUniversidadMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanelUniversidadLayout = new javax.swing.GroupLayout(jPanelUniversidad);
        jPanelUniversidad.setLayout(jPanelUniversidadLayout);
        jPanelUniversidadLayout.setHorizontalGroup(
            jPanelUniversidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelUniversidadLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelUniversidad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanelUniversidadLayout.setVerticalGroup(
            jPanelUniversidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelUniversidadLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelUniversidad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(jPanelUniversidad);

        jPanelCantantes.setBackground(new java.awt.Color(140, 43, 35));

        jLabelCantantes.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabelCantantes.setForeground(new java.awt.Color(255, 255, 255));
        jLabelCantantes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelCantantes.setText("Cantantes");
        jLabelCantantes.setToolTipText("");
        jLabelCantantes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabelCantantes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelCantantesMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabelCantantesMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabelCantantesMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanelCantantesLayout = new javax.swing.GroupLayout(jPanelCantantes);
        jPanelCantantes.setLayout(jPanelCantantesLayout);
        jPanelCantantesLayout.setHorizontalGroup(
            jPanelCantantesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelCantantesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelCantantes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanelCantantesLayout.setVerticalGroup(
            jPanelCantantesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelCantantesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelCantantes, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(jPanelCantantes);

        jPanel8.setBackground(new java.awt.Color(140, 43, 35));

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 51, Short.MAX_VALUE)
        );

        jPanel4.add(jPanel8);

        jPanel9.setBackground(new java.awt.Color(140, 43, 35));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 51, Short.MAX_VALUE)
        );

        jPanel4.add(jPanel9);

        jPanelExit.setBackground(new java.awt.Color(140, 43, 35));

        jLabelExit.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabelExit.setForeground(new java.awt.Color(255, 255, 255));
        jLabelExit.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelExit.setText("Exit");
        jLabelExit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabelExit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelExitMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabelExitMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabelExitMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanelExitLayout = new javax.swing.GroupLayout(jPanelExit);
        jPanelExit.setLayout(jPanelExitLayout);
        jPanelExitLayout.setHorizontalGroup(
            jPanelExitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelExitLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelExit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanelExitLayout.setVerticalGroup(
            jPanelExitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelExitLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelExit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.add(jPanelExit);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon("/Users/cristianlopez/Documents/NetBeansProjects/Guia5/resources/logoUMB.png")); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanelCardsPrincipal.setBackground(new java.awt.Color(255, 255, 255));
        jPanelCardsPrincipal.setLayout(new java.awt.CardLayout());

        home.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout homeLayout = new javax.swing.GroupLayout(home);
        home.setLayout(homeLayout);
        homeLayout.setHorizontalGroup(
            homeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 370, Short.MAX_VALUE)
        );
        homeLayout.setVerticalGroup(
            homeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 430, Short.MAX_VALUE)
        );

        jPanelCardsPrincipal.add(home, "home");

        universidad.setBackground(new java.awt.Color(255, 255, 255));
        universidad.setBorder(javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createEmptyBorder(),
            " ",
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
            javax.swing.border.TitledBorder.DEFAULT_POSITION,
            new java.awt.Font("Roboto", 0, 14),
            new java.awt.Color(0, 0, 0)));

    jPanel10.setBackground(new java.awt.Color(255, 255, 255));
    jPanel10.setPreferredSize(new java.awt.Dimension(335, 29));
    jPanel10.setLayout(new java.awt.GridLayout(0, 1));

    jPanel11.setBackground(new java.awt.Color(255, 255, 255));
    jPanel11.setLayout(new java.awt.GridLayout(1, 0));

    jPanelAgregarEstudiante.setBackground(new java.awt.Color(255, 255, 255));

    jLabelAgregarEstudiante.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
    jLabelAgregarEstudiante.setForeground(new java.awt.Color(113, 30, 34));
    jLabelAgregarEstudiante.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabelAgregarEstudiante.setText("Agregar");
    jLabelAgregarEstudiante.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jLabelAgregarEstudiante.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jLabelAgregarEstudianteMouseClicked(evt);
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jLabelAgregarEstudianteMouseEntered(evt);
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jLabelAgregarEstudianteMouseExited(evt);
        }
    });

    javax.swing.GroupLayout jPanelAgregarEstudianteLayout = new javax.swing.GroupLayout(jPanelAgregarEstudiante);
    jPanelAgregarEstudiante.setLayout(jPanelAgregarEstudianteLayout);
    jPanelAgregarEstudianteLayout.setHorizontalGroup(
        jPanelAgregarEstudianteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelAgregarEstudianteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelAgregarEstudiante, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
            .addContainerGap())
    );
    jPanelAgregarEstudianteLayout.setVerticalGroup(
        jPanelAgregarEstudianteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelAgregarEstudianteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelAgregarEstudiante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    jPanel11.add(jPanelAgregarEstudiante);

    jPanelModificarEstudiante.setBackground(new java.awt.Color(255, 255, 255));

    jLabelModificarEstudiante.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
    jLabelModificarEstudiante.setForeground(new java.awt.Color(113, 30, 34));
    jLabelModificarEstudiante.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabelModificarEstudiante.setText("Modificar");
    jLabelModificarEstudiante.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jLabelModificarEstudiante.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jLabelModificarEstudianteMouseClicked(evt);
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jLabelModificarEstudianteMouseEntered(evt);
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jLabelModificarEstudianteMouseExited(evt);
        }
    });

    javax.swing.GroupLayout jPanelModificarEstudianteLayout = new javax.swing.GroupLayout(jPanelModificarEstudiante);
    jPanelModificarEstudiante.setLayout(jPanelModificarEstudianteLayout);
    jPanelModificarEstudianteLayout.setHorizontalGroup(
        jPanelModificarEstudianteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelModificarEstudianteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelModificarEstudiante, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
            .addContainerGap())
    );
    jPanelModificarEstudianteLayout.setVerticalGroup(
        jPanelModificarEstudianteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelModificarEstudianteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelModificarEstudiante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    jPanel11.add(jPanelModificarEstudiante);

    jPanel10.add(jPanel11);

    jPanel12.setBackground(new java.awt.Color(255, 255, 255));
    jPanel12.setForeground(new java.awt.Color(255, 255, 255));
    jPanel12.setLayout(new java.awt.GridLayout(1, 0));

    jPanelBuscarEstudiante.setBackground(new java.awt.Color(255, 255, 255));

    jLabelBuscarEstudiante.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
    jLabelBuscarEstudiante.setForeground(new java.awt.Color(113, 30, 34));
    jLabelBuscarEstudiante.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabelBuscarEstudiante.setText("Buscar");
    jLabelBuscarEstudiante.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jLabelBuscarEstudiante.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jLabelBuscarEstudianteMouseClicked(evt);
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jLabelBuscarEstudianteMouseEntered(evt);
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jLabelBuscarEstudianteMouseExited(evt);
        }
    });

    javax.swing.GroupLayout jPanelBuscarEstudianteLayout = new javax.swing.GroupLayout(jPanelBuscarEstudiante);
    jPanelBuscarEstudiante.setLayout(jPanelBuscarEstudianteLayout);
    jPanelBuscarEstudianteLayout.setHorizontalGroup(
        jPanelBuscarEstudianteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelBuscarEstudianteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelBuscarEstudiante, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
            .addContainerGap())
    );
    jPanelBuscarEstudianteLayout.setVerticalGroup(
        jPanelBuscarEstudianteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelBuscarEstudianteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelBuscarEstudiante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    jPanel12.add(jPanelBuscarEstudiante);

    jPanelBorrarEstudiante.setBackground(new java.awt.Color(255, 255, 255));

    jLabelBorrarEstudiante.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
    jLabelBorrarEstudiante.setForeground(new java.awt.Color(113, 30, 34));
    jLabelBorrarEstudiante.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabelBorrarEstudiante.setText("Borrar");
    jLabelBorrarEstudiante.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jLabelBorrarEstudiante.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jLabelBorrarEstudianteMouseClicked(evt);
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jLabelBorrarEstudianteMouseEntered(evt);
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jLabelBorrarEstudianteMouseExited(evt);
        }
    });

    javax.swing.GroupLayout jPanelBorrarEstudianteLayout = new javax.swing.GroupLayout(jPanelBorrarEstudiante);
    jPanelBorrarEstudiante.setLayout(jPanelBorrarEstudianteLayout);
    jPanelBorrarEstudianteLayout.setHorizontalGroup(
        jPanelBorrarEstudianteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelBorrarEstudianteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelBorrarEstudiante, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
            .addContainerGap())
    );
    jPanelBorrarEstudianteLayout.setVerticalGroup(
        jPanelBorrarEstudianteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelBorrarEstudianteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelBorrarEstudiante)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    jPanel12.add(jPanelBorrarEstudiante);

    jPanel10.add(jPanel12);

    cardsUniversidad.setBackground(new java.awt.Color(255, 255, 255));
    cardsUniversidad.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
    cardsUniversidad.setLayout(new java.awt.CardLayout());

    javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
    jPanel16.setLayout(jPanel16Layout);
    jPanel16Layout.setHorizontalGroup(
        jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 362, Short.MAX_VALUE)
    );
    jPanel16Layout.setVerticalGroup(
        jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 358, Short.MAX_VALUE)
    );

    cardsUniversidad.add(jPanel16, "cardPrincipal");

    jPanelFormAgregarEstudiante.setBackground(new java.awt.Color(255, 255, 255));

    javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
    jPanel3.setLayout(jPanel3Layout);
    jPanel3Layout.setHorizontalGroup(
        jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 0, Short.MAX_VALUE)
    );
    jPanel3Layout.setVerticalGroup(
        jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 30, Short.MAX_VALUE)
    );

    jPanel13.setBackground(new java.awt.Color(255, 255, 255));
    jPanel13.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
    jPanel13.setLayout(jPanel13Layout);
    jPanel13Layout.setHorizontalGroup(
        jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 358, Short.MAX_VALUE)
    );
    jPanel13Layout.setVerticalGroup(
        jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 318, Short.MAX_VALUE)
    );

    javax.swing.GroupLayout jPanelFormAgregarEstudianteLayout = new javax.swing.GroupLayout(jPanelFormAgregarEstudiante);
    jPanelFormAgregarEstudiante.setLayout(jPanelFormAgregarEstudianteLayout);
    jPanelFormAgregarEstudianteLayout.setHorizontalGroup(
        jPanelFormAgregarEstudianteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
    );
    jPanelFormAgregarEstudianteLayout.setVerticalGroup(
        jPanelFormAgregarEstudianteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelFormAgregarEstudianteLayout.createSequentialGroup()
            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    cardsUniversidad.add(jPanelFormAgregarEstudiante, "cardAgregarEstudiante");

    javax.swing.GroupLayout universidadLayout = new javax.swing.GroupLayout(universidad);
    universidad.setLayout(universidadLayout);
    universidadLayout.setHorizontalGroup(
        universidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, universidadLayout.createSequentialGroup()
            .addGroup(universidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(jPanel10, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(cardsUniversidad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    universidadLayout.setVerticalGroup(
        universidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, universidadLayout.createSequentialGroup()
            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, 58, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(cardsUniversidad, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap())
    );

    jPanelCardsPrincipal.add(universidad, "universidad");

    cantantes.setBackground(new java.awt.Color(255, 255, 255));
    cantantes.setBorder(javax.swing.BorderFactory.createTitledBorder(
        javax.swing.BorderFactory.createEmptyBorder(),
        " ",
        javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
        javax.swing.border.TitledBorder.DEFAULT_POSITION,
        new java.awt.Font("Roboto", 0, 14),
        new java.awt.Color(0, 0, 0)));

jPanel5.setBackground(new java.awt.Color(255, 255, 255));
jPanel5.setPreferredSize(new java.awt.Dimension(335, 29));
jPanel5.setLayout(new java.awt.GridLayout(0, 1));

jPanel6.setBackground(new java.awt.Color(255, 255, 255));
jPanel6.setLayout(new java.awt.GridLayout(1, 0));

jPanelAgregarCantante.setBackground(new java.awt.Color(255, 255, 255));
jPanelAgregarCantante.setForeground(new java.awt.Color(0, 0, 0));
jPanelAgregarCantante.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

jLabelAgregarCantante.setBackground(new java.awt.Color(255, 255, 255));
jLabelAgregarCantante.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
jLabelAgregarCantante.setForeground(new java.awt.Color(113, 30, 34));
jLabelAgregarCantante.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
jLabelAgregarCantante.setText("Agregar");
jLabelAgregarCantante.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        jLabelAgregarCantanteMouseClicked(evt);
    }
    public void mouseEntered(java.awt.event.MouseEvent evt) {
        jLabelAgregarCantanteMouseEntered(evt);
    }
    public void mouseExited(java.awt.event.MouseEvent evt) {
        jLabelAgregarCantanteMouseExited(evt);
    }
    });

    javax.swing.GroupLayout jPanelAgregarCantanteLayout = new javax.swing.GroupLayout(jPanelAgregarCantante);
    jPanelAgregarCantante.setLayout(jPanelAgregarCantanteLayout);
    jPanelAgregarCantanteLayout.setHorizontalGroup(
        jPanelAgregarCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelAgregarCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelAgregarCantante, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
            .addContainerGap())
    );
    jPanelAgregarCantanteLayout.setVerticalGroup(
        jPanelAgregarCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelAgregarCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelAgregarCantante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    jPanel6.add(jPanelAgregarCantante);

    jPanelModificarCantante.setBackground(new java.awt.Color(255, 255, 255));

    jLabelModificarCantante.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
    jLabelModificarCantante.setForeground(new java.awt.Color(113, 30, 34));
    jLabelModificarCantante.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabelModificarCantante.setText("Modificar");
    jLabelModificarCantante.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jLabelModificarCantante.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jLabelModificarCantanteMouseClicked(evt);
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jLabelModificarCantanteMouseEntered(evt);
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jLabelModificarCantanteMouseExited(evt);
        }
    });

    javax.swing.GroupLayout jPanelModificarCantanteLayout = new javax.swing.GroupLayout(jPanelModificarCantante);
    jPanelModificarCantante.setLayout(jPanelModificarCantanteLayout);
    jPanelModificarCantanteLayout.setHorizontalGroup(
        jPanelModificarCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelModificarCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelModificarCantante, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
            .addContainerGap())
    );
    jPanelModificarCantanteLayout.setVerticalGroup(
        jPanelModificarCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelModificarCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelModificarCantante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    jPanel6.add(jPanelModificarCantante);

    jPanelEliminarCantante.setBackground(new java.awt.Color(255, 255, 255));

    jLabelEliminarCantante.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
    jLabelEliminarCantante.setForeground(new java.awt.Color(113, 30, 34));
    jLabelEliminarCantante.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabelEliminarCantante.setText("Eliminar");
    jLabelEliminarCantante.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jLabelEliminarCantante.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jLabelEliminarCantanteMouseClicked(evt);
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jLabelEliminarCantanteMouseEntered(evt);
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jLabelEliminarCantanteMouseExited(evt);
        }
    });

    javax.swing.GroupLayout jPanelEliminarCantanteLayout = new javax.swing.GroupLayout(jPanelEliminarCantante);
    jPanelEliminarCantante.setLayout(jPanelEliminarCantanteLayout);
    jPanelEliminarCantanteLayout.setHorizontalGroup(
        jPanelEliminarCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelEliminarCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelEliminarCantante, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
            .addContainerGap())
    );
    jPanelEliminarCantanteLayout.setVerticalGroup(
        jPanelEliminarCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelEliminarCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelEliminarCantante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    jPanel6.add(jPanelEliminarCantante);

    jPanel5.add(jPanel6);

    jPanel7.setBackground(new java.awt.Color(255, 255, 255));
    jPanel7.setForeground(new java.awt.Color(255, 255, 255));
    jPanel7.setLayout(new java.awt.GridLayout(1, 0));

    jPanelBuscarCantante.setBackground(new java.awt.Color(255, 255, 255));
    jPanelBuscarCantante.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jPanelBuscarCantanteMouseEntered(evt);
        }
    });

    jLabelBuscarCantante.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
    jLabelBuscarCantante.setForeground(new java.awt.Color(113, 30, 34));
    jLabelBuscarCantante.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabelBuscarCantante.setText("Buscar");
    jLabelBuscarCantante.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jLabelBuscarCantante.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jLabelBuscarCantanteMouseClicked(evt);
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jLabelBuscarCantanteMouseEntered(evt);
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jLabelBuscarCantanteMouseExited(evt);
        }
    });

    javax.swing.GroupLayout jPanelBuscarCantanteLayout = new javax.swing.GroupLayout(jPanelBuscarCantante);
    jPanelBuscarCantante.setLayout(jPanelBuscarCantanteLayout);
    jPanelBuscarCantanteLayout.setHorizontalGroup(
        jPanelBuscarCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelBuscarCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelBuscarCantante, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
            .addContainerGap())
    );
    jPanelBuscarCantanteLayout.setVerticalGroup(
        jPanelBuscarCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelBuscarCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelBuscarCantante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    jPanel7.add(jPanelBuscarCantante);

    jPanelMayorMenorCantante.setBackground(new java.awt.Color(255, 255, 255));

    jLabelMayorMenorCantante.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
    jLabelMayorMenorCantante.setForeground(new java.awt.Color(113, 30, 34));
    jLabelMayorMenorCantante.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabelMayorMenorCantante.setText("Mayor a Menor");
    jLabelMayorMenorCantante.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jLabelMayorMenorCantante.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jLabelMayorMenorCantanteMouseClicked(evt);
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jLabelMayorMenorCantanteMouseEntered(evt);
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jLabelMayorMenorCantanteMouseExited(evt);
        }
    });

    javax.swing.GroupLayout jPanelMayorMenorCantanteLayout = new javax.swing.GroupLayout(jPanelMayorMenorCantante);
    jPanelMayorMenorCantante.setLayout(jPanelMayorMenorCantanteLayout);
    jPanelMayorMenorCantanteLayout.setHorizontalGroup(
        jPanelMayorMenorCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelMayorMenorCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelMayorMenorCantante, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
            .addContainerGap())
    );
    jPanelMayorMenorCantanteLayout.setVerticalGroup(
        jPanelMayorMenorCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelMayorMenorCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelMayorMenorCantante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    jPanel7.add(jPanelMayorMenorCantante);

    jPanelMenorMayorCantante.setBackground(new java.awt.Color(255, 255, 255));

    jLabelMenorMayorCantante.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
    jLabelMenorMayorCantante.setForeground(new java.awt.Color(113, 30, 34));
    jLabelMenorMayorCantante.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabelMenorMayorCantante.setText("Menor a Mayor");
    jLabelMenorMayorCantante.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jLabelMenorMayorCantante.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jLabelMenorMayorCantanteMouseClicked(evt);
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jLabelMenorMayorCantanteMouseEntered(evt);
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jLabelMenorMayorCantanteMouseExited(evt);
        }
    });

    javax.swing.GroupLayout jPanelMenorMayorCantanteLayout = new javax.swing.GroupLayout(jPanelMenorMayorCantante);
    jPanelMenorMayorCantante.setLayout(jPanelMenorMayorCantanteLayout);
    jPanelMenorMayorCantanteLayout.setHorizontalGroup(
        jPanelMenorMayorCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelMenorMayorCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelMenorMayorCantante, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
            .addContainerGap())
    );
    jPanelMenorMayorCantanteLayout.setVerticalGroup(
        jPanelMenorMayorCantanteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelMenorMayorCantanteLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelMenorMayorCantante)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    jPanel7.add(jPanelMenorMayorCantante);

    jPanel5.add(jPanel7);

    cardsCantantes.setBackground(new java.awt.Color(255, 255, 255));
    cardsCantantes.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
    cardsCantantes.setLayout(new java.awt.CardLayout());

    jPanelPrincipalCantantes.setBackground(new java.awt.Color(255, 255, 255));

    javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
    jPanel14.setLayout(jPanel14Layout);
    jPanel14Layout.setHorizontalGroup(
        jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 362, Short.MAX_VALUE)
    );
    jPanel14Layout.setVerticalGroup(
        jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 30, Short.MAX_VALUE)
    );

    jPanel15.setBackground(new java.awt.Color(255, 255, 255));
    jPanel15.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
    jPanel15.setLayout(jPanel15Layout);
    jPanel15Layout.setHorizontalGroup(
        jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 0, Short.MAX_VALUE)
    );
    jPanel15Layout.setVerticalGroup(
        jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGap(0, 318, Short.MAX_VALUE)
    );

    javax.swing.GroupLayout jPanelPrincipalCantantesLayout = new javax.swing.GroupLayout(jPanelPrincipalCantantes);
    jPanelPrincipalCantantes.setLayout(jPanelPrincipalCantantesLayout);
    jPanelPrincipalCantantesLayout.setHorizontalGroup(
        jPanelPrincipalCantantesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(jPanel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
    );
    jPanelPrincipalCantantesLayout.setVerticalGroup(
        jPanelPrincipalCantantesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelPrincipalCantantesLayout.createSequentialGroup()
            .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    cardsCantantes.add(jPanelPrincipalCantantes, "principalCantantes");

    javax.swing.GroupLayout cantantesLayout = new javax.swing.GroupLayout(cantantes);
    cantantes.setLayout(cantantesLayout);
    cantantesLayout.setHorizontalGroup(
        cantantesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, cantantesLayout.createSequentialGroup()
            .addGroup(cantantesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(cardsCantantes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    cantantesLayout.setVerticalGroup(
        cantantesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, cantantesLayout.createSequentialGroup()
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, 58, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(cardsCantantes, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap())
    );

    jPanelCardsPrincipal.add(cantantes, "cantantes");

    javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
    jPanel1.setLayout(jPanel1Layout);
    jPanel1Layout.setHorizontalGroup(
        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanel1Layout.createSequentialGroup()
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(jPanelCardsPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    jPanel1Layout.setVerticalGroup(
        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(jPanelCardsPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
    );

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(0, 0, Short.MAX_VALUE))
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabelHomeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelHomeMouseEntered
        action("entered", "home", jPanelHome, jLabelHome, true);
    }//GEN-LAST:event_jLabelHomeMouseEntered

    private void jLabelHomeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelHomeMouseExited
        action("exited", "home", jPanelHome, jLabelHome, true);
    }//GEN-LAST:event_jLabelHomeMouseExited

    private void jLabelUniversidadMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelUniversidadMouseEntered
        action("entered", "universidad", jPanelUniversidad, jLabelUniversidad, true);
    }//GEN-LAST:event_jLabelUniversidadMouseEntered

    private void jLabelUniversidadMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelUniversidadMouseExited
        action("exited", "universidad", jPanelUniversidad, jLabelUniversidad, true);
    }//GEN-LAST:event_jLabelUniversidadMouseExited

    private void jLabelCantantesMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelCantantesMouseEntered
        action("entered", "cantantes", jPanelCantantes, jLabelCantantes, true);
    }//GEN-LAST:event_jLabelCantantesMouseEntered

    private void jLabelCantantesMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelCantantesMouseExited
        action("exited", "cantantes", jPanelCantantes, jLabelCantantes, true);
    }//GEN-LAST:event_jLabelCantantesMouseExited

    private void jLabelExitMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelExitMouseEntered
        jPanelExit.setBackground(new Color(113, 30, 34));
    }//GEN-LAST:event_jLabelExitMouseEntered

    private void jLabelExitMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelExitMouseExited
        jPanelExit.setBackground(new Color(140, 43, 35));
    }//GEN-LAST:event_jLabelExitMouseExited

    private void jLabelHomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelHomeMouseClicked
        clicked("home", jPanelHome, jLabelHome);
    }//GEN-LAST:event_jLabelHomeMouseClicked

    private void jLabelUniversidadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelUniversidadMouseClicked
        clicked("universidad", jPanelUniversidad, jLabelUniversidad);
        cambioCard(cardsUniversidad, "principalUniversidad");
    }//GEN-LAST:event_jLabelUniversidadMouseClicked

    private void jLabelCantantesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelCantantesMouseClicked
        clicked("cantantes", jPanelCantantes, jLabelCantantes);
    }//GEN-LAST:event_jLabelCantantesMouseClicked

    private void jLabelExitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelExitMouseClicked
        System.exit(0);
    }//GEN-LAST:event_jLabelExitMouseClicked

    private void jLabelAgregarCantanteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelAgregarCantanteMouseEntered
        action("entered", "agregarCantante", jPanelAgregarCantante, jLabelAgregarCantante, false);
    }//GEN-LAST:event_jLabelAgregarCantanteMouseEntered

    private void jLabelModificarCantanteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelModificarCantanteMouseEntered
        action("entered", "modificarCantante", jPanelModificarCantante, jLabelModificarCantante, false);
    }//GEN-LAST:event_jLabelModificarCantanteMouseEntered

    private void jLabelEliminarCantanteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelEliminarCantanteMouseEntered
        action("entered", "eliminarCantante", jPanelEliminarCantante, jLabelEliminarCantante, false);
    }//GEN-LAST:event_jLabelEliminarCantanteMouseEntered

    private void jLabelBuscarCantanteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelBuscarCantanteMouseEntered
        action("entered", "buscarCantante", jPanelBuscarCantante, jLabelBuscarCantante, false);
    }//GEN-LAST:event_jLabelBuscarCantanteMouseEntered

    private void jLabelMayorMenorCantanteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelMayorMenorCantanteMouseEntered
        action("entered", "mayorMenorCantante", jPanelMayorMenorCantante, jLabelMayorMenorCantante, false);
    }//GEN-LAST:event_jLabelMayorMenorCantanteMouseEntered

    private void jLabelMenorMayorCantanteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelMenorMayorCantanteMouseEntered
        action("entered", "menorMayorCantante", jPanelMenorMayorCantante, jLabelMenorMayorCantante, false);
    }//GEN-LAST:event_jLabelMenorMayorCantanteMouseEntered

    private void jLabelAgregarCantanteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelAgregarCantanteMouseExited
        action("exited", "agregarCantante", jPanelAgregarCantante, jLabelAgregarCantante, false);
    }//GEN-LAST:event_jLabelAgregarCantanteMouseExited

    private void jLabelModificarCantanteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelModificarCantanteMouseExited
        action("exited", "modificarCantante", jPanelModificarCantante, jLabelModificarCantante, false);
    }//GEN-LAST:event_jLabelModificarCantanteMouseExited

    private void jLabelEliminarCantanteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelEliminarCantanteMouseExited
        action("exited", "eliminarCantante", jPanelEliminarCantante, jLabelEliminarCantante, false);
    }//GEN-LAST:event_jLabelEliminarCantanteMouseExited

    private void jLabelBuscarCantanteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelBuscarCantanteMouseExited
        action("exited", "buscarCantante", jPanelBuscarCantante, jLabelBuscarCantante, false);
    }//GEN-LAST:event_jLabelBuscarCantanteMouseExited

    private void jLabelMayorMenorCantanteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelMayorMenorCantanteMouseExited
        action("exited", "mayorMenorCantante", jPanelMayorMenorCantante, jLabelMayorMenorCantante, false);
    }//GEN-LAST:event_jLabelMayorMenorCantanteMouseExited

    private void jLabelMenorMayorCantanteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelMenorMayorCantanteMouseExited
        action("exited", "menorMayorCantante", jPanelMenorMayorCantante, jLabelMenorMayorCantante, false);
    }//GEN-LAST:event_jLabelMenorMayorCantanteMouseExited

    private void jPanelBuscarCantanteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanelBuscarCantanteMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanelBuscarCantanteMouseEntered

    private void jLabelAgregarCantanteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelAgregarCantanteMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabelAgregarCantanteMouseClicked

    private void jLabelModificarCantanteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelModificarCantanteMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabelModificarCantanteMouseClicked

    private void jLabelEliminarCantanteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelEliminarCantanteMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabelEliminarCantanteMouseClicked

    private void jLabelBuscarCantanteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelBuscarCantanteMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabelBuscarCantanteMouseClicked

    private void jLabelMayorMenorCantanteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelMayorMenorCantanteMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabelMayorMenorCantanteMouseClicked

    private void jLabelMenorMayorCantanteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelMenorMayorCantanteMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabelMenorMayorCantanteMouseClicked

    private void jLabelAgregarEstudianteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelAgregarEstudianteMouseClicked
        cambioCard(cardsUniversidad, "cardAgregarEstudiante");
    }//GEN-LAST:event_jLabelAgregarEstudianteMouseClicked

    private void jLabelAgregarEstudianteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelAgregarEstudianteMouseEntered
        action("entered", "agregarEstudiante", jPanelAgregarEstudiante, jLabelAgregarEstudiante, false);
    }//GEN-LAST:event_jLabelAgregarEstudianteMouseEntered

    private void jLabelAgregarEstudianteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelAgregarEstudianteMouseExited
        action("exited", "agregarEstudiante", jPanelAgregarEstudiante, jLabelAgregarEstudiante, false);
    }//GEN-LAST:event_jLabelAgregarEstudianteMouseExited

    private void jLabelModificarEstudianteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelModificarEstudianteMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabelModificarEstudianteMouseClicked

    private void jLabelModificarEstudianteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelModificarEstudianteMouseEntered
        action("entered", "modificarEstudiante", jPanelModificarEstudiante, jLabelModificarEstudiante, false);
    }//GEN-LAST:event_jLabelModificarEstudianteMouseEntered

    private void jLabelModificarEstudianteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelModificarEstudianteMouseExited
        action("exited", "modificarEstudiante", jPanelModificarEstudiante, jLabelModificarEstudiante, false);
    }//GEN-LAST:event_jLabelModificarEstudianteMouseExited

    private void jLabelBuscarEstudianteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelBuscarEstudianteMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabelBuscarEstudianteMouseClicked

    private void jLabelBuscarEstudianteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelBuscarEstudianteMouseEntered
        action("entered", "buscarEstudiante", jPanelBuscarEstudiante, jLabelBuscarEstudiante, false);
    }//GEN-LAST:event_jLabelBuscarEstudianteMouseEntered

    private void jLabelBuscarEstudianteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelBuscarEstudianteMouseExited
        action("exited", "buscarEstudiante", jPanelBuscarEstudiante, jLabelBuscarEstudiante, false);
    }//GEN-LAST:event_jLabelBuscarEstudianteMouseExited

    private void jLabelBorrarEstudianteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelBorrarEstudianteMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabelBorrarEstudianteMouseClicked

    private void jLabelBorrarEstudianteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelBorrarEstudianteMouseEntered
        action("entered", "borrarEstudiante", jPanelBorrarEstudiante, jLabelBorrarEstudiante, false);
    }//GEN-LAST:event_jLabelBorrarEstudianteMouseEntered

    private void jLabelBorrarEstudianteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelBorrarEstudianteMouseExited
        action("exited", "borrarEstudiante", jPanelBorrarEstudiante, jLabelBorrarEstudiante, false);
    }//GEN-LAST:event_jLabelBorrarEstudianteMouseExited
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new front().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel cantantes;
    private javax.swing.JPanel cardsCantantes;
    private javax.swing.JPanel cardsUniversidad;
    private javax.swing.JPanel home;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelAgregarCantante;
    private javax.swing.JLabel jLabelAgregarEstudiante;
    private javax.swing.JLabel jLabelBorrarEstudiante;
    private javax.swing.JLabel jLabelBuscarCantante;
    private javax.swing.JLabel jLabelBuscarEstudiante;
    private javax.swing.JLabel jLabelCantantes;
    private javax.swing.JLabel jLabelEliminarCantante;
    private javax.swing.JLabel jLabelExit;
    private javax.swing.JLabel jLabelHome;
    private javax.swing.JLabel jLabelMayorMenorCantante;
    private javax.swing.JLabel jLabelMenorMayorCantante;
    private javax.swing.JLabel jLabelModificarCantante;
    private javax.swing.JLabel jLabelModificarEstudiante;
    private javax.swing.JLabel jLabelUniversidad;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPanel jPanelAgregarCantante;
    private javax.swing.JPanel jPanelAgregarEstudiante;
    private javax.swing.JPanel jPanelBorrarEstudiante;
    private javax.swing.JPanel jPanelBuscarCantante;
    private javax.swing.JPanel jPanelBuscarEstudiante;
    private javax.swing.JPanel jPanelCantantes;
    private javax.swing.JPanel jPanelCardsPrincipal;
    private javax.swing.JPanel jPanelEliminarCantante;
    private javax.swing.JPanel jPanelExit;
    private javax.swing.JPanel jPanelFormAgregarEstudiante;
    private javax.swing.JPanel jPanelHome;
    private javax.swing.JPanel jPanelMayorMenorCantante;
    private javax.swing.JPanel jPanelMenorMayorCantante;
    private javax.swing.JPanel jPanelModificarCantante;
    private javax.swing.JPanel jPanelModificarEstudiante;
    private javax.swing.JPanel jPanelPrincipalCantantes;
    private javax.swing.JPanel jPanelUniversidad;
    private javax.swing.JPanel universidad;
    // End of variables declaration//GEN-END:variables
}
