import api from "./axios";

export const getUsuarios = async () => (await api.get("/usuarios")).data;
export const agregarUsuario = async (usuario) => await api.post("/usuarios", usuario);
export const editarUsuario = async (id, usuario) => await api.put(`/usuarios/${id}`, usuario);
export const eliminarUsuario = async (id) => await api.delete(`/usuarios/${id}`);
