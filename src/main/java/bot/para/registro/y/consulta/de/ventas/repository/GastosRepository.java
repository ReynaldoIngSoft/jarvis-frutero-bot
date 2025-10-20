package bot.para.registro.y.consulta.de.ventas.repository;

import bot.para.registro.y.consulta.de.ventas.model.Gastos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GastosRepository  extends JpaRepository<Gastos,Long> {

@Query("Select g.concepto, SUM(g.monto) from Gastos as g group by g.concepto")
public List<Object[]> obtenerGastosPorConcepto();
}
