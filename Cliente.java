public class Cliente {
    private Integer id_cliente;
    private String nombre;
    private int edad;

    public Cliente(Integer id_cliente, String nombre, int edad){
        this.id_cliente = id_cliente;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getCliente(){
        return "ID: " + this.id_cliente + "\nNombre: " + this.nombre + "\nEdad: " + this.edad;
    }

    public Integer getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(Integer id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
