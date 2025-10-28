import api from "./axios";

export const getVentas = async () => (await api.get("/ventas")).data;
export const agregarVenta = async (venta) => await api.post("/ventas", venta);
export const eliminarVenta = async (id) => await api.delete(`/ventas/${id}`);
