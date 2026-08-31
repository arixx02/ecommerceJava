import java.util.List;
import java.util.ArrayList;
import java.util.Random;


public class Main {
    public static void main(String[] args) {

        List<Pedido> pedidos = new ArrayList<Pedido>();
        Integer id_cliente = 1;
        Random random = new Random();
        //random.nextDouble(); esto da un numero entre 0.0 y 1.0

        while(true){
            System.out.println("Ingrese el nombre del cliente: ");
            String nombreCliente = System.console().readLine();
            Cliente cliente = new Cliente(id_cliente, nombreCliente, random.nextInt(10)+18);

            Pedido pedido = new Pedido(cliente);

            while(true){
                System.out.println("Ingrese el nombre del producto (o 'salir' para terminar): ");
                String nombreProducto = System.console().readLine();
                if(nombreProducto.equalsIgnoreCase("salir")){
                    break;
                }
                System.out.println("Ingrese el precio del producto: ");
                Double precioProducto = Double.parseDouble(System.console().readLine());
                Producto producto = new Producto(nombreProducto, precioProducto);
                pedido.agregarProducto(producto);
            }

            for(Cliente c : pedidos.stream().map(Pedido::getCliente).toList()){
                if(c.getId_cliente().equals(cliente.getId_cliente())){
                    System.out.println("El cliente ya tiene un pedido registrado.");
                    break;
                }
            }

            pedidos.add(pedido);
            id_cliente++;
            
            System.out.println("¿Desea ingresar otro pedido? (s/n): ");
            String respuesta = System.console().readLine();
            if(respuesta.equalsIgnoreCase("n")){
                break;
            }
        }
        
        for(Pedido pedido : pedidos){
            pedido.mostrarPedido();
        }
    }
}
