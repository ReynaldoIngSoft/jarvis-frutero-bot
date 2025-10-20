package bot.para.registro.y.consulta.de.ventas.service;

import bot.para.registro.y.consulta.de.ventas.model.Compras;
import bot.para.registro.y.consulta.de.ventas.repository.ComprasRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComprasService {

     private final ComprasRepository comprasRepository;

     public ComprasService(ComprasRepository comprasRepository){
         this.comprasRepository = comprasRepository;
     }

     public Compras registrarCompras(Compras compras){
         return comprasRepository.save(compras);
     }
     public List<Compras>listarCompras(){
         return comprasRepository.findAll();
     }
}
