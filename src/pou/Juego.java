/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pou;

/**
 *
 * @author Jorge
 */
public class Juego extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Juego.class.getName());
    private int puntuacion = 0;    //puntuacion del pou
    private int tiempo = 30; // segundos del temporizador
    private javax.swing.Timer timerComida; // timer que hace caer la comida
    private javax.swing.Timer timerTiempo;  // timer del tiempo


public Juego() {
    initComponents();
    setLocationRelativeTo(null);
    
    // color fondo
    java.awt.Color rosaSuave = new java.awt.Color(255, 204, 229);
    getContentPane().setBackground(rosaSuave);

    // cambiar el layout para poder mover pou
    getContentPane().setLayout(null);
    jLabel1.setBounds(160, 319, 49, 49);

    // configurar teclas para mover pou
    this.setFocusable(true);
    this.requestFocusInWindow();
    this.addKeyListener(new java.awt.event.KeyAdapter() {
        @Override
        public void keyPressed(java.awt.event.KeyEvent e) {
            int x = jLabel1.getX();
            int y = jLabel1.getY();
            int paso = 10;

            if (e.getKeyCode() == java.awt.event.KeyEvent.VK_LEFT) {
                if (x - paso >= 0) jLabel1.setLocation(x - paso, y);
            }
            if (e.getKeyCode() == java.awt.event.KeyEvent.VK_RIGHT) {
                if (x + paso + jLabel1.getWidth() <= getWidth()) jLabel1.setLocation(x + paso, y);
            }
        }
    });
    
    //tamaño y posicion de la comida
    jLabel2.setBounds(170, 0, 60, 60);
    jLabel2.setVisible(true);
    getContentPane().add(jLabel2);
        
   
    
    //texto puntuacion
    label1.setBackground(rosaSuave);
    label1.setText("Puntos: 0/15");
    label1.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 18));
    // timer que mueve la comida hacia abajo
    timerComida = new javax.swing.Timer(30, e -> {
        int y = jLabel2.getY();
        jLabel2.setLocation(jLabel2.getX(), y + 5); // velocidad de la comida

        // si el pou come
        if (jLabel2.getBounds().intersects(jLabel1.getBounds())) {
            puntuacion++; // sumar 1 punto
            label1.setText("Puntos: " + puntuacion + "/15"); // actualizar contador
            jLabel2.setLocation((int)(Math.random() * (getWidth() - jLabel2.getWidth())), 0); // reiniciar arriba

            // para comprobar si ha ganado
            if (puntuacion >= 15) {
                timerComida.stop();   // detener la comida
                timerTiempo.stop();    // detener el temporizador de tiempo
                this.removeKeyListener(this.getKeyListeners()[0]); // bloquear el movimiento del Pou
                javax.swing.JOptionPane.showMessageDialog(this, "¡Has ganado el juego!", "Fin del juego", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            }
        }

        // cunado llegue al suelo sin ser comido
        if (y + jLabel2.getHeight() >= getHeight()) {
            jLabel2.setLocation((int)(Math.random() * (getWidth() - jLabel2.getWidth())), 0);
        }
    });
    timerComida.start();

    //texto temporizador
    label2.setBackground(rosaSuave);
    label2.setText("Tiempo: 30");
    label2.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 18));
    
    
    //temporizador 
    timerTiempo = new javax.swing.Timer(1000, e -> {
    tiempo--; // restar 1 segundo
    label2.setText("Tiempo: " + tiempo);

    if (tiempo <= 0) {
        timerTiempo.stop(); // detener el temporizador
        timerComida.stop(); // parar la caída de la comida
        this.removeKeyListener(this.getKeyListeners()[0]); // bloquear al pou
        javax.swing.JOptionPane.showMessageDialog(this, "¡Se acabó el tiempo!", "Fin del juego", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }
    });
    timerTiempo.start();
    

}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        label1 = new java.awt.Label();
        label2 = new java.awt.Label();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pou/pou.png"))); // NOI18N
        jLabel1.setText("jLabel1");

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pou/comida.png"))); // NOI18N
        jLabel2.setText("jLabel2");

        label1.setAlignment(java.awt.Label.RIGHT);
        label1.setText("label1");

        label2.setText("label2");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addGap(11, 11, 11))
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(180, 180, 180))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(label2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addComponent(jLabel2)
                .addGap(206, 206, 206)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(35, 35, 35))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new Juego().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private java.awt.Label label1;
    private java.awt.Label label2;
    // End of variables declaration//GEN-END:variables
}
