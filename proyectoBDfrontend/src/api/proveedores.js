import api from "./axios";

export const getProveedores = async () => (await api.get("/proveedores")).data;
export const agregarProveedor = async (prov) => await api.post("/proveedores", prov);
export const editarProveedor = async (id, prov) => await api.put(`/proveedores/${id}`, prov);
export const eliminarProveedor = async (id) => await api.delete(`/proveedores/${id}`);
