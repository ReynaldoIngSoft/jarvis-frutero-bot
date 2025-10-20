package bot.para.registro.y.consulta.de.ventas.controller;


import bot.para.registro.y.consulta.de.ventas.model.Venta;
import bot.para.registro.y.consulta.de.ventas.service.VentaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService){
        this.ventaService = ventaService;
    }

    @PostMapping
    public ResponseEntity<Venta> crearVenta(@RequestBody Venta venta){
        Venta v = ventaService.registrarVenta(venta);
        return ResponseEntity.ok(v);
    }

    @GetMapping
    public ResponseEntity<List<Venta>> listar(){
        return ResponseEntity.ok(ventaService.listarVentas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id){
        return ventaService.obtenerPorId(id).
                <ResponseEntity<?>>map(ResponseEntity::ok).orElseGet(()-> ResponseEntity.status(404).body("No existe venta con id  "+id));
    }
}
