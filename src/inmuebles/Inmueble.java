package inmuebles;

public class Inmueble {
    protected int identificadorInmobiliario;
    protected int metrosCuadrados;
    protected String direccion;
    protected double precioVenta;
    public String getMetrosCuadrados(){
        return metrosCuadrados + " m2";
    }
    public String getDireccion(){
        return direccion;
    }
}
