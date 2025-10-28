import api from "./axios";

export const getCompras = async () => (await api.get("/compras")).data;
export const agregarCompra = async (compra) => await api.post("/compras", compra);
export const eliminarCompra = async (id) => await api.delete(`/compras/${id}`);
