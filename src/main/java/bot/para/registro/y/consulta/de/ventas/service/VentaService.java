package bot.para.registro.y.consulta.de.ventas.service;

import bot.para.registro.y.consulta.de.ventas.model.Venta;
import bot.para.registro.y.consulta.de.ventas.repository.VentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VentaService {
    private final VentaRepository ventaRepository;

    public VentaService(VentaRepository ventaRepository){
        this.ventaRepository = ventaRepository;
    }
    public Venta registrarVenta(Venta venta){
        return ventaRepository.save(venta);
    }

    public List<Venta> listarVentas(){
        return ventaRepository.findAll();
    }

    public Optional<Venta> obtenerPorId(Long id){
        return ventaRepository.findById(id);
    }

    public List<Object[]>listarProductoPorTotal(){
        return ventaRepository.obtenerTotalporProducto();
    }
}
