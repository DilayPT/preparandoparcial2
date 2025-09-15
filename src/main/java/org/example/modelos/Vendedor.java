package org.example.modelos;

public class Vendedor {

    private Integer id;
    private  String nombre;
    private  String telefono;
    private String correo;
    private double salariomensual;
    private Integer ventastotales;

    public Vendedor() {
    }

    public Vendedor(Integer id, String nombre, String telefono, String correo, double salariomensual, Integer ventastotales) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.salariomensual = salariomensual;
        this.ventastotales = ventastotales;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public double getSalariomensual() {
        return salariomensual;
    }

    public Integer getVentastotales() {
        return ventastotales;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setSalariomensual(double salariomensual) {
        this.salariomensual = salariomensual;
    }

    public void setVentastotales(Integer ventastotales) {
        this.ventastotales = ventastotales;
    }
}
