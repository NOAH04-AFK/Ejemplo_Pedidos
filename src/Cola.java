import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutionException;

public class Cola {

    private Queue<Pedido> colaPedidos;

    public Cola(){
        colaPedidos = new LinkedList<Pedido>();
    }

    public void agregar_encolar(Pedido x){
        colaPedidos.add(x);
    }


    public Pedido desencolar() throws Exception{
        if (colaPedidos.isEmpty()){
            throw new Exception("Esta Vacio");
        } else
            return colaPedidos.poll();

        /*return colaPedidos.remove(): /

        /*Extrae elemento inicial*/
    }

    public Pedido frente() throws Exception{
        if (colaPedidos.isEmpty()){
            throw new Exception("Esta Vacio");
        }
        return colaPedidos.peek();
    }

    public String mostrarElementos(){
        StringBuilder sb = new StringBuilder();
        for (Pedido p:colaPedidos){
            sb.append(p.toString());
        }
        return sb.toString().length()!=0?sb.toString():"No Hay elementos";
    }

































}
