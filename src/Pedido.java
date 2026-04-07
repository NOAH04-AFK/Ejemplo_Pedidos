import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pedido {
    private String numero;
    private String plato;
    private int cantidad;
    private LocalDateTime fecha;
    private int cantador;

    public Pedido(String numero, String plato, int cantidad) {
        this.numero = numero;
        this.plato = plato;
        this.cantidad = cantidad;
        fecha=LocalDateTime.now();
    }

    public String getFecha(){
        return fecha.format(DateTimeFormatter.ofPattern("dd/mm/yy HH:mm:ss"));
    }




    @Override
    public String toString() {
        return "Pedido" +
                "Numero:'" + numero +
                ",Plato:'" + plato +
                ",Cantidad:" + cantidad +
                ",Fecha:" + getFecha() + "\n"
                ;
    }








}
