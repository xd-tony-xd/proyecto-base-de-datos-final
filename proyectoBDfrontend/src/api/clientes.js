import api from "./axios";

export const getClientes = async () => (await api.get("/clientes")).data;
export const agregarCliente = async (cliente) => await api.post("/clientes", cliente);
export const editarCliente = async (id, cliente) => await api.put(`/clientes/${id}`, cliente);
export const eliminarCliente = async (id) => await api.delete(`/clientes/${id}`);
