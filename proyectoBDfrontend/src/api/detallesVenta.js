import api from "./axios";

export const getDetallesVenta = async () => (await api.get("/detalles-venta")).data;
export const agregarDetalleVenta = async (detalle) => await api.post("/detalles-venta", detalle);
export const eliminarDetalleVenta = async (id) => await api.delete(`/detalles-venta/${id}`);
