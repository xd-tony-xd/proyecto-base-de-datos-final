import api from "./axios";

export const getCategorias = async () => (await api.get("/categorias")).data;
export const agregarCategoria = async (categoria) => (await api.post("/categorias", categoria)).data;
export const editarCategoria = async (id, categoria) => (await api.put(`/categorias/${id}`, categoria)).data;
export const eliminarCategoria = async (id) => await api.delete(`/categorias/${id}`);
