package dao;

import java.util.List;
import java.util.Date;
import model.Venta;
import model.DetalleVenta;

public interface VentaDao {
    List<Venta> listar();
    Venta obtener(int id);
    boolean insertar(Venta venta);
    boolean anular(int id);
    List<Venta> porFecha(Date fechaInicio, Date fechaFin);
    List<DetalleVenta> obtenerDetalles(int idVenta);
}