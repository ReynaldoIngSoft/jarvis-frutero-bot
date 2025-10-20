package bot.para.registro.y.consulta.de.ventas.model;


import java.time.LocalDate;

import jakarta.persistence.*;


@Entity
@Table(name="Ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;

    private String producto;

    private Double monto;

    @Column(name="tipo_pago")
    private String tipoPago;

    //Getters y setters


    public Long getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getProducto() {
        return producto;
    }

    public Double getMonto() {
        return monto;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }
}
