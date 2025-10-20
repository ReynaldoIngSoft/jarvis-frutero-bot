package bot.para.registro.y.consulta.de.ventas.repository;

import bot.para.registro.y.consulta.de.ventas.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {

    @Query("SELECT v.producto, SUM(v.monto) from Venta v Group by v.producto")
    List<Object[]> obtenerTotalporProducto();
}
