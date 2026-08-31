import java.util.ArrayList;
import java.util.List;

class Pedido{
    private Cliente cliente;
    private List<Producto> productos;

    private Double total;

    public Pedido(Cliente cliente){
        this.cliente = cliente;
        this.productos = new ArrayList<Producto>();
        this.total = 0.0;   
    }

    public Pedido(){
        this.cliente = null;
        this.productos = new ArrayList<Producto>();
        this.total = 0.0;   
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public void agregarProducto(Producto producto){
        this.productos.add(producto);
        this.total += producto.getPrecio();
    }

    public List<Producto> getProductos() {
        return productos;
    }   

    public void mostrarPedido(){
        System.out.println("Cliente: " + this.cliente.getNombre());
        System.out.println("Productos: ");
        for(Producto producto : this.productos){
            System.out.println(producto.getProducto());
        }
        System.out.println("Total: " + this.total);
    }
}