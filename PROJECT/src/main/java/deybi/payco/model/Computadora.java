package main.java.deybi.payco.model;

public class Computadora {

    private int id;
    private String codigo;
    private String tipoEquipo;
    private String marca;
    private String modelo;
    private String sistemaOperativo;
    private String ram;                // Ej: "8GB"
    private int almacenamiento;        // GB
    private String fechaMantenimiento; // "YYYY-MM-DD"
    private String fechaRegistro;      // "YYYY-MM-DD"
    private String estado;             // "Activo" / "Inactivo"

    public Computadora() {}

    public Computadora(int id, String codigo, String tipoEquipo, String marca, String modelo,
                       String sistemaOperativo, String ram, int almacenamiento,
                       String fechaMantenimiento, String fechaRegistro, String estado) {
        this.id = id;
        this.codigo = codigo;
        this.tipoEquipo = tipoEquipo;
        this.marca = marca;
        this.modelo = modelo;
        this.sistemaOperativo = sistemaOperativo;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
        this.fechaMantenimiento = fechaMantenimiento;
        this.fechaRegistro = fechaRegistro;
        this.estado = estado;
    }

    // getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getTipoEquipo() { return tipoEquipo; }
    public void setTipoEquipo(String tipoEquipo) { this.tipoEquipo = tipoEquipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getSistemaOperativo() { return sistemaOperativo; }
    public void setSistemaOperativo(String sistemaOperativo) { this.sistemaOperativo = sistemaOperativo; }

    public String getRam() { return ram; }
    public void setRam(String ram) { this.ram = ram; }

    public int getAlmacenamiento() { return almacenamiento; }
    public void setAlmacenamiento(int almacenamiento) { this.almacenamiento = almacenamiento; }

    public String getFechaMantenimiento() { return fechaMantenimiento; }
    public void setFechaMantenimiento(String fechaMantenimiento) { this.fechaMantenimiento = fechaMantenimiento; }

    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
