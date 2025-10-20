package bot.para.registro.y.consulta.de.ventas;

import bot.para.registro.y.consulta.de.ventas.model.Compras;
import bot.para.registro.y.consulta.de.ventas.model.Gastos;
import bot.para.registro.y.consulta.de.ventas.model.Venta;
import bot.para.registro.y.consulta.de.ventas.service.ComprasService;
import bot.para.registro.y.consulta.de.ventas.service.GastosService;
import bot.para.registro.y.consulta.de.ventas.service.VentaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class MyTelegramBot extends TelegramLongPollingBot {

    @Value("${telegram.bot.username}")
    private String botUsername;

    @Value("${telegram.bot.token}")
    private String botToken;

    private final VentaService ventaService;
    private final GastosService gastosService;
    private final ComprasService comprasService;
    // Inyección de dependencia de VentaService


    public MyTelegramBot(VentaService ventaService, GastosService gastosService, ComprasService comprasService) {
        this.ventaService = ventaService;
        this.gastosService = gastosService;
        this.comprasService = comprasService;
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) return;

        String texto = update.getMessage().getText().trim();
        Long chatId = update.getMessage().getChatId();

        String respuesta = procesarMensaje(texto);

        SendMessage msg = new SendMessage(chatId.toString(), respuesta);

        try {
            execute(msg);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    private String procesarMensaje(String texto) {
        String low = texto.toLowerCase();

        // Comando /start
        if (low.equals("/start")) {
            return "🍎 Hola, soy tu bot de frutería.\nUsa /help para ver los comandos disponibles.";
        }

        // Comando /help
        if (low.equals("/help")) {
            return "📌 Comandos disponibles:\n\n" +
                    "👉 venta <producto> <monto> <tipo_pago>\n   (ej: venta manzana 12.50 efectivo)\n\n" +
                    "👉 venta <yyyy-mm-dd> <producto> <monto> <tipo_pago>\n   (ej: venta 2025-09-16 manzana 12.50 yape)\n\n" +
                    "👉 listar ventas\n   (muestra las últimas ventas)\n\n" +
                    "👉 buscar <id>\n   (busca una venta por ID)";
        }
        //REGISTRAR COMPRAS
        if (low.startsWith("compras")){
            String[] tokens = texto.split("\\s+");
            try{
                Compras c = new Compras();

                if(tokens.length == 4){
                    c.setFecha(LocalDate.now());
                    c.setProducto(tokens[1]);
                    c.setMonto(Double.parseDouble(tokens[2]));
                    c.setTipoPago(tokens[3]);
                }
                else if(tokens.length >= 5){
                    LocalDate fecha = LocalDate.parse(tokens[1]);
                    c.setFecha(fecha);
                    c.setProducto(tokens[2]);
                    c.setMonto(Double.parseDouble(tokens[3]));
                    c.setTipoPago(tokens[4]);
                }else{
                    return "❌ Formato inválido.\nUsa:\n" +
                            "compra <producto> <monto> <tipo_pago>\n" +
                            "o\ncompra <yyyy-mm-dd> <producto> <monto> <tipo_pago>";
                }
                Compras saved = comprasService.registrarCompras(c);
                return "✅ Compra registrada:\nID: " + saved.getId() +
                        " | Producto: " + saved.getProducto() +
                        " | Monto: S/ " + String.format("%.2f", saved.getMonto()) +
                        " | Pago: " + saved.getTipoPago();
            }catch (NumberFormatException e) {
                return "⚠️ Error: el monto debe ser un número decimal (ej: 12.50)";
            } catch (DateTimeException e) {
                return "⚠️ Error: la fecha es inválida. Formato correcto: yyyy-mm-dd (ej: 2025-09-16)";
            } catch (Exception e) {
                e.printStackTrace();
                return "⚠️ Error al guardar la compra en la base de datos.";
            }
        }
        //Registrar Gastos
        if (low.startsWith("gasto")){
            String[] tokens = texto.split("\\s+");
            try{
                Gastos g = new Gastos();
                if(tokens.length == 4 ) {
                    g.setFecha(LocalDate.now());
                    g.setConcepto(tokens[1]);
                    g.setMonto(Double.parseDouble(tokens[2]));
                    g.setTipoPago(tokens[3]);
                }
                else if(tokens.length>=5){
                    LocalDate fecha = LocalDate.parse(tokens[1]);
                    g.setConcepto(tokens[2]);
                    g.setMonto(Double.parseDouble(tokens[3]));
                    g.setTipoPago(tokens[4]);
                }
                else{
                    return "❌ Formato inválido.\nUsa:\n" +
                            "venta <producto> <monto> <tipo_pago>\n" +
                            "o\nventa <yyyy-mm-dd> <producto> <monto> <tipo_pago>";
                }

                Gastos saved = gastosService.registrarGastos(g);
                return "Venta Registrada: \nID: " + saved.getId() +
                        "Concepto : " + saved.getConcepto() +
                        "Monto :" + saved.getMonto() +
                        "Tipo de Pago :" + saved.getTipoPago();
            }catch (NumberFormatException e) {
            return "⚠️ Error: el gasto debe ser un número decimal (ej: 12.50)";
        } catch (DateTimeException e) {
            return "⚠️ Error: la fecha es inválida. Formato correcto: yyyy-mm-dd (ej: 2025-09-16)";
        } catch (Exception e) {
            e.printStackTrace();
            return "⚠️ Error al guardar el gasto en la base de datos.";
        }
        }
        // Registrar venta
        if (low.startsWith("venta")) {
            String[] tokens = texto.split("\\s+");
            try {
                Venta v = new Venta();

                if (tokens.length == 4) {
                    v.setFecha(LocalDate.now());
                    v.setProducto(tokens[1]);
                    v.setMonto(Double.parseDouble(tokens[2]));
                    v.setTipoPago(tokens[3]);

                } else if (tokens.length >= 5) {
                    LocalDate fecha = LocalDate.parse(tokens[1]);
                    v.setFecha(fecha);
                    v.setProducto(tokens[2]);
                    v.setMonto(Double.parseDouble(tokens[3]));
                    v.setTipoPago(tokens[4]);

                } else {
                    return "❌ Formato inválido.\nUsa:\n" +
                            "venta <producto> <monto> <tipo_pago>\n" +
                            "o\nventa <yyyy-mm-dd> <producto> <monto> <tipo_pago>";
                }

                Venta saved = ventaService.registrarVenta(v);
                return "✅ Venta registrada:\nID: " + saved.getId() +
                        " | Producto: " + saved.getProducto() +
                        " | Monto: S/ " + String.format("%.2f", saved.getMonto()) +
                        " | Pago: " + saved.getTipoPago();

            } catch (NumberFormatException e) {
                return "⚠️ Error: el monto debe ser un número decimal (ej: 12.50)";
            } catch (DateTimeException e) {
                return "⚠️ Error: la fecha es inválida. Formato correcto: yyyy-mm-dd (ej: 2025-09-16)";
            } catch (Exception e) {
                e.printStackTrace();
                return "⚠️ Error al guardar la venta en la base de datos.";
            }
        }
        //Monto Total Productos
        if(low.startsWith("reporte por producto")){
            List<Object[]> totales = ventaService.listarProductoPorTotal();
            if(totales.isEmpty()) return " Aun no hay productos ";

            StringBuilder sb = new StringBuilder("Ventas acumuladas por producto:\n\n");
            for (Object[] fila : totales){
                String producto = (String) fila[0];
                Double total = (Double) fila[1];
                sb.append(" \uD83C\uDF4E ").append(producto)
                        .append(" -> S/").append(String.format("%.2f", total))
                        .append("\n");
            }
            return sb.toString();
        }
        //Listar Compras
        if(low.startsWith("listar compras")){
            List<Compras> compras = comprasService.listarCompras();
            if(compras.isEmpty()) return "No hay compras registradas";
            List<Compras> ultimas =compras.stream()
                    .sorted((a,b)-> b.getId().compareTo(a.getId()))
                    .limit(10)
                    .collect(Collectors.toList());
            StringBuilder sb = new StringBuilder("Ultimas 10 compras:  \n\n");
            for(Compras c: ultimas){
                sb.append(c.getId())
                        .append(" | ").append(c.getFecha())
                        .append(" | ").append(c.getProducto())
                        .append(" | S/ ").append(String.format("%.2f",c.getMonto()))
                        .append("\n");
            }
            return sb.toString();
        }
        //Listar gastos
        if(low.startsWith("listar gastos")){
            List<Gastos> gastos = gastosService.listarGastos();
            if(gastos.isEmpty()) return "📂 No hay gastos registradas.";
            List<Gastos> ultimas = gastos.stream()
                    .sorted((a,b)->b.getId().compareTo(a.getId()))
                    .limit(10)
                    .collect(Collectors.toList());
            StringBuilder sb = new StringBuilder("Ultimos 10 Gastos: \n\n");
                for (Gastos g :ultimas){
                    sb.append(g.getId())
                            .append(" | ").append(g.getFecha())
                            .append(" | ").append(g.getConcepto())
                            .append(" | S/ ").append(String.format("%.2f",g.getMonto()))
                            .append("\n");
                }
                return sb.toString();
        }

        // Listar ventas
        if (low.startsWith("listar ventas")) {
            List<Venta> ventas = ventaService.listarVentas();
            if (ventas.isEmpty()) return "📂 No hay ventas registradas.";

            List<Venta> ultimas = ventas.stream()
                    .sorted((a, b) -> b.getId().compareTo(a.getId()))
                    .limit(10)
                    .collect(Collectors.toList());

            StringBuilder sb = new StringBuilder("📊 Últimas ventas:\n\n");
            for (Venta v : ultimas) {
                sb.append(v.getId())
                        .append(" | ").append(v.getFecha())
                        .append(" | ").append(v.getProducto())
                        .append(" | S/ ").append(String.format("%.2f", v.getMonto()))
                        .append(" | ").append(v.getTipoPago())
                        .append("\n");
            }
            return sb.toString();
        }

        // Buscar venta por ID
        if (low.startsWith("buscar")) {
            String[] t = texto.split("\\s+");
            if (t.length < 2) return "Formato correcto: buscar <id>";
            try {
                Long id = Long.parseLong(t[1]);
                return ventaService.obtenerPorId(id)
                        .map(v -> "🔎 Venta encontrada:\n" +
                                "ID: " + v.getId() +
                                " | Fecha: " + v.getFecha() +
                                " | Producto: " + v.getProducto() +
                                " | Monto: S/ " + String.format("%.2f", v.getMonto()) +
                                " | Pago: " + v.getTipoPago())
                        .orElse("⚠️ No existe venta con ID " + id);
            } catch (NumberFormatException e) {
                return "⚠️ Error: el ID debe ser un número.";
            }
        }

        return "🤖 No entiendo ese comando. Usa /help para ver las opciones.";
    }
}
