<template>
  <div class="p-6 bg-gray-50 min-h-screen">
    <div class="max-w-4xl mx-auto bg-white shadow-md rounded-lg p-6">
      <h2 class="text-2xl font-bold text-gray-800 mb-6 flex items-center gap-2">
        📂 Categorías
      </h2>

      <!-- Formulario -->
      <form
        @submit.prevent="guardarCategoria"
        class="mb-8 grid grid-cols-1 md:grid-cols-2 gap-4"
      >
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">Nombre</label>
          <input
            v-model="categoriaForm.nombre"
            type="text"
            placeholder="Nombre de la categoría"
            class="border border-gray-300 rounded-md px-3 py-2 w-full focus:ring-2 focus:ring-blue-500 outline-none"
            required
          />
        </div>

        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">Descripción</label>
          <input
            v-model="categoriaForm.descripcion"
            type="text"
            placeholder="Descripción"
            class="border border-gray-300 rounded-md px-3 py-2 w-full focus:ring-2 focus:ring-blue-500 outline-none"
          />
        </div>

        <div class="flex items-center mt-2 space-x-2 col-span-1 md:col-span-2">
          <input
            type="checkbox"
            id="estado"
            v-model="categoriaForm.estado"
            class="h-4 w-4 text-blue-600 focus:ring-blue-500 border-gray-300 rounded"
          />
          <label for="estado" class="text-gray-700">Activa</label>
        </div>

        <div class="flex gap-2 col-span-1 md:col-span-2">
          <button
            type="submit"
            class="bg-blue-600 hover:bg-blue-700 text-white px-5 py-2 rounded-md transition"
          >
            {{ categoriaForm.id ? "Actualizar" : "Agregar" }}
          </button>

          <button
            v-if="categoriaForm.id"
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
              <th class="px-4 py-3">Nombre</th>
              <th class="px-4 py-3">Descripción</th>
              <th class="px-4 py-3">Estado</th>
              <th class="px-4 py-3 text-center">Acciones</th>
            </tr>
          </thead>
          <tbody>
            <tr
              v-for="(cat, index) in categorias"
              :key="cat.id"
              class="border-b hover:bg-gray-50 transition"
            >
              <td class="px-4 py-2">{{ index + 1 }}</td>
              <td class="px-4 py-2">{{ cat.nombre }}</td>
              <td class="px-4 py-2">{{ cat.descripcion }}</td>
              <td class="px-4 py-2">
                <span
                  :class="cat.estado ? 'bg-green-100 text-green-700' : 'bg-red-100 text-red-700'"
                  class="px-2 py-1 rounded text-xs font-semibold"
                >
                  {{ cat.estado ? "Activo" : "Inactivo" }}
                </span>
              </td>
              <td class="px-4 py-2 flex justify-center gap-2">
                <button
                  @click="editar(cat)"
                  class="bg-yellow-400 hover:bg-yellow-500 text-white px-3 py-1 rounded text-sm transition"
                >
                  Editar
                </button>
                <button
                  @click="eliminar(cat.id)"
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
      <div v-if="categorias.length === 0" class="text-center py-6 text-gray-500">
        No hay categorías registradas aún.
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import {
  getCategorias,
  agregarCategoria,
  editarCategoria,
  eliminarCategoria,
} from "../api/categoria";

const categorias = ref([]);

const categoriaForm = ref({
  id: null,
  nombre: "",
  descripcion: "",
  estado: true,
});

const cargarCategorias = async () => {
  categorias.value = await getCategorias();
};
onMounted(cargarCategorias);

const guardarCategoria = async () => {
  if (categoriaForm.value.id) {
    await editarCategoria(categoriaForm.value.id, categoriaForm.value);
  } else {
    await agregarCategoria(categoriaForm.value);
  }
  categoriaForm.value = { id: null, nombre: "", descripcion: "", estado: true };
  await cargarCategorias();
};

const editar = (cat) => {
  categoriaForm.value = { ...cat };
};

const cancelarEdicion = () => {
  categoriaForm.value = { id: null, nombre: "", descripcion: "", estado: true };
};

const eliminar = async (id) => {
  if (confirm("¿Seguro que deseas eliminar esta categoría?")) {
    await eliminarCategoria(id);
    categorias.value = categorias.value.filter((c) => c.id !== id);
  }
};
</script>
