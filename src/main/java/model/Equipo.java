package model;

public class Equipo {
    private int id;
    private String codigo;
    private String marca;
    private String sistemaOperativo;
    private String ram;
    private String fechaMantenimiento;
    private String tipoEquipo;
    private String modelo;
    private String almacenamiento;
    private String estado;
    private String fechaRegistro;

    public Equipo() {}

    public Equipo(int id, String codigo, String marca, String sistemaOperativo, String ram,
                  String fechaMantenimiento, String tipoEquipo, String modelo,
                  String almacenamiento, String estado, String fechaRegistro) {
        this.id = id;
        this.codigo = codigo;
        this.marca = marca;
        this.sistemaOperativo = sistemaOperativo;
        this.ram = ram;
        this.fechaMantenimiento = fechaMantenimiento;
        this.tipoEquipo = tipoEquipo;
        this.modelo = modelo;
        this.almacenamiento = almacenamiento;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getSistemaOperativo() { return sistemaOperativo; }
    public void setSistemaOperativo(String sistemaOperativo) { this.sistemaOperativo = sistemaOperativo; }

    public String getRam() { return ram; }
    public void setRam(String ram) { this.ram = ram; }

    public String getFechaMantenimiento() { return fechaMantenimiento; }
    public void setFechaMantenimiento(String fechaMantenimiento) { this.fechaMantenimiento = fechaMantenimiento; }

    public String getTipoEquipo() { return tipoEquipo; }
    public void setTipoEquipo(String tipoEquipo) { this.tipoEquipo = tipoEquipo; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getAlmacenamiento() { return almacenamiento; }
    public void setAlmacenamiento(String almacenamiento) { this.almacenamiento = almacenamiento; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}