<template>
  <div class="p-6 bg-gray-50 min-h-screen">
    <div class="max-w-5xl mx-auto bg-white shadow-md rounded-lg p-6">
      <h2 class="text-2xl font-bold text-gray-800 mb-6 flex items-center gap-2">
        👥 Clientes
      </h2>

      <!-- Formulario -->
      <form
        @submit.prevent="guardar"
        class="mb-8 grid grid-cols-1 md:grid-cols-2 gap-4"
      >
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">Documento</label>
          <input
            v-model="clienteForm.documento"
            placeholder="Número de documento"
            class="border border-gray-300 rounded-md px-3 py-2 w-full focus:ring-2 focus:ring-blue-500 outline-none"
            required
          />
        </div>

        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">Nombres</label>
          <input
            v-model="clienteForm.nombres"
            placeholder="Nombre completo"
            class="border border-gray-300 rounded-md px-3 py-2 w-full focus:ring-2 focus:ring-blue-500 outline-none"
            required
          />
        </div>

        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">Dirección</label>
          <input
            v-model="clienteForm.direccion"
            placeholder="Dirección"
            class="border border-gray-300 rounded-md px-3 py-2 w-full focus:ring-2 focus:ring-blue-500 outline-none"
          />
        </div>

        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">Teléfono</label>
          <input
            v-model="clienteForm.telefono"
            placeholder="Teléfono"
            class="border border-gray-300 rounded-md px-3 py-2 w-full focus:ring-2 focus:ring-blue-500 outline-none"
          />
        </div>

        <div class="col-span-1 md:col-span-2 flex gap-2">
          <button
            type="submit"
            class="bg-blue-600 hover:bg-blue-700 text-white px-5 py-2 rounded-md transition"
          >
            {{ clienteForm.id_cliente ? "Actualizar" : "Agregar" }}
          </button>
          <button
            v-if="clienteForm.id_cliente"
            type="button"
            @click="cancelarEdicion"
            class="bg-gray-500 hover:bg-gray-600 text-white px-5 py-2 rounded-md transition"
          >
            Cancelar
          </button>
        </div>
      </form>

      <!-- Tabla -->
      <div class="overflow-x-auto">
        <table class="w-full border border-gray-200 text-left text-sm">
          <thead class="bg-blue-600 text-white">
            <tr>
              <th class="px-4 py-3">#</th>
              <th class="px-4 py-3">Documento</th>
              <th class="px-4 py-3">Nombres</th>
              <th class="px-4 py-3">Dirección</th>
              <th class="px-4 py-3">Teléfono</th>
              <th class="px-4 py-3 text-center">Acciones</th>
            </tr>
          </thead>
          <tbody>
            <tr
              v-for="(cli, index) in clientes"
              :key="cli.id_cliente"
              class="border-b hover:bg-gray-50 transition"
            >
              <td class="px-4 py-2">{{ index + 1 }}</td>
              <td class="px-4 py-2">{{ cli.documento }}</td>
              <td class="px-4 py-2">{{ cli.nombres }}</td>
              <td class="px-4 py-2">{{ cli.direccion }}</td>
              <td class="px-4 py-2">{{ cli.telefono }}</td>
              <td class="px-4 py-2 flex justify-center gap-2">
                <button
                  @click="editar(cli)"
                  class="bg-yellow-400 hover:bg-yellow-500 text-white px-3 py-1 rounded text-sm transition"
                >
                  Editar
                </button>
                <button
                  @click="eliminar(cli.id_cliente)"
                  class="bg-red-500 hover:bg-red-600 text-white px-3 py-1 rounded text-sm transition"
                >
                  Eliminar
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <!-- Sin datos -->
      <div v-if="clientes.length === 0" class="text-center py-6 text-gray-500">
        No hay clientes registrados aún.
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import {
  getClientes,
  agregarCliente,
  editarCliente,
  eliminarCliente,
} from "../api/clientes";

const clientes = ref([]);

const clienteForm = ref({
  id_cliente: null,
  documento: "",
  nombres: "",
  direccion: "",
  telefono: "",
});

const cargarClientes = async () => {
  clientes.value = await getClientes();
};
onMounted(cargarClientes);

const guardar = async () => {
  if (clienteForm.value.id_cliente) {
    await editarCliente(clienteForm.value.id_cliente, clienteForm.value);
  } else {
    await agregarCliente(clienteForm.value);
  }
  clienteForm.value = {
    id_cliente: null,
    documento: "",
    nombres: "",
    direccion: "",
    telefono: "",
  };
  await cargarClientes();
};

const editar = (cli) => {
  clienteForm.value = { ...cli };
};

const cancelarEdicion = () => {
  clienteForm.value = {
    id_cliente: null,
    documento: "",
    nombres: "",
    direccion: "",
    telefono: "",
  };
};

const eliminar = async (id) => {
  if (confirm("¿Seguro que deseas eliminar este cliente?")) {
    await eliminarCliente(id);
    await cargarClientes();
  }
};
</script>
