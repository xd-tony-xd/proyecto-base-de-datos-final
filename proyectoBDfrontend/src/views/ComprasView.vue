<template>
  <div>
    <h1>Compras</h1>
    <form @submit.prevent="guardar">
      <input type="date" v-model="fecha" />
      <input v-model.number="id_proveedor" placeholder="ID Proveedor" type="number" />
      <input v-model.number="id_usuario" placeholder="ID Usuario" type="number" />
      <input v-model.number="monto_total" placeholder="Monto total" type="number" />
      <button type="submit">Agregar</button>
    </form>

    <ul>
      <li v-for="c in compras" :key="c.id_compra">
        {{ c.id_compra }} - {{ c.fecha }} - Proveedor: {{ c.id_proveedor }} - Total: {{ c.monto_total }}
        <button @click="eliminar(c.id_compra)">Eliminar</button>
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { getCompras, agregarCompra, eliminarCompra } from "../api/compras";

const compras = ref([]);
const fecha = ref("");
const id_proveedor = ref(0);
const id_usuario = ref(0);
const monto_total = ref(0);

const cargarCompras = async () => compras.value = await getCompras();

const guardar = async () => {
  await agregarCompra({ fecha: fecha.value, id_proveedor: id_proveedor.value, id_usuario: id_usuario.value, monto_total: monto_total.value });
  fecha.value=""; id_proveedor.value=0; id_usuario.value=0; monto_total.value=0;
  cargarCompras();
};

const eliminar = async (id) => { if(confirm("Eliminar compra?")) await eliminarCompra(id); cargarCompras(); }

onMounted(cargarCompras);
</script>
