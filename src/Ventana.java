import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel Panelsito;
    private JTextField txtNumero;
    private JLabel TxtTexto;
    private JLabel txtText2;
    private JComboBox cboPlato;
    private JButton btnRegistrar;
    private JTextArea txtPedidos;
    private JSpinner spiCantidad;
    private JButton btnFinalizar;
    private JTextArea txtConcluido;
    private JButton btnCompleto;
    private Cola pedidos = new Cola();
    private Cola culminados = new Cola();
    private int contador = 1;



    public Ventana() {
        txtNumero.setText("Orden No." + contador);
        SpinnerNumberModel snm = new SpinnerNumberModel(1,1,20,1);
        spiCantidad.setModel(snm);
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String plato = cboPlato.getSelectedItem().toString();
                int cantidad = Integer.parseInt(spiCantidad.getValue().toString());
                Pedido obj = new Pedido(txtNumero.getText(),plato,cantidad);
                pedidos.agregar_encolar(obj);
                JOptionPane.showMessageDialog(null,"Pedido Registrado");
                txtPedidos.setText(pedidos.mostrarElementos());
                txtNumero.setText("Orden No. " +(++contador));
            }
        });
        btnFinalizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Pedido atendido = pedidos.desencolar();
                    culminados.agregar_encolar(atendido);
                    txtPedidos.setText(pedidos.mostrarElementos());
                    txtConcluido.setText(culminados.mostrarElementos());
                } catch (Exception ex){
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }

            }
        });
        btnCompleto.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pedidos.frente().
                if (spiCantidad ==)

                try {

                } catch (Exception ex){
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Panelsito);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
