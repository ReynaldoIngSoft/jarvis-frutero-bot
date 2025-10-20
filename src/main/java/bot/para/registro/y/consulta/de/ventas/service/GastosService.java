package bot.para.registro.y.consulta.de.ventas.service;

import bot.para.registro.y.consulta.de.ventas.model.Gastos;
import bot.para.registro.y.consulta.de.ventas.repository.GastosRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GastosService {

    private final GastosRepository gastosRepository;

    public GastosService(GastosRepository gastosRepository){
        this.gastosRepository = gastosRepository;
    }

    public Gastos registrarGastos(Gastos gastos){
        return gastosRepository.save(gastos);
    }

    public List<Gastos> listarGastos(){
        return gastosRepository.findAll();
    }
    public Optional<Gastos> obtenerPorId(Long id){
        return gastosRepository.findById(id);
    }

    public List<Object[]>listarGastosPorConcepto(){
        return gastosRepository.obtenerGastosPorConcepto();
    }
}
