package bot.para.registro.y.consulta.de.ventas.repository;

import bot.para.registro.y.consulta.de.ventas.model.Compras;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComprasRepository  extends JpaRepository<Compras,Long> {
}
