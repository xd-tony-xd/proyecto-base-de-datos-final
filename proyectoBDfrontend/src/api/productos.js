import api from "./axios";

export const getProductos = async () => (await api.get("/productos")).data;
export const agregarProducto = async (producto) => await api.post("/productos", producto);
export const editarProducto = async (id, producto) => await api.put(`/productos/${id}`, producto);
export const eliminarProducto = async (id) => await api.delete(`/productos/${id}`);
