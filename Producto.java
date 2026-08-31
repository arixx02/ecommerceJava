class Producto{
    //private Integer stock;
    private String nombre;
    private Double precio;
    private String descripcion;

    public Producto(String nombre, Double precio, String descripcion){
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    public Producto(String nombre, Double precio){
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = "";
    }

    public String getProducto(){
        return "Nombre: " + this.nombre + "\nPrecio: " + this.precio + "\nDescripcion: " + this.descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

}