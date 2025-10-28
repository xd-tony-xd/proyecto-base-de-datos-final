import api from "./axios";

export const getRoles = async () => (await api.get("/roles")).data;
export const agregarRol = async (rol) => await api.post("/roles", rol);
export const editarRol = async (id, rol) => await api.put(`/roles/${id}`, rol);
export const eliminarRol = async (id) => await api.delete(`/roles/${id}`);
