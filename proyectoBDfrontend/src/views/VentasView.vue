<template>
  <div>
    <h1>Ventas</h1>
    <form @submit.prevent="guardar">
      <input type="date" v-model="fecha" />
      <input v-model.number="id_cliente" placeholder="ID Cliente" type="number" />
      <input v-model.number="id_usuario" placeholder="ID Usuario" type="number" />
      <input v-model.number="monto_total" placeholder="Monto total" type="number" />
      <button type="submit">Agregar</button>
    </form>

    <ul>
      <li v-for="v in ventas" :key="v.id_venta">
        {{ v.id_venta }} - {{ v.fecha }} - Cliente: {{ v.id_cliente }} - Total: {{ v.monto_total }}
        <button @click="eliminar(v.id_venta)">Eliminar</button>
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { getVentas, agregarVenta, eliminarVenta } from "../api/ventas";

const ventas = ref([]);
const fecha = ref("");
const id_cliente = ref(0);
const id_usuario = ref(0);
const monto_total = ref(0);

const cargarVentas = async () => ventas.value = await getVentas();

const guardar = async () => {
  await agregarVenta({ fecha: fecha.value, id_cliente: id_cliente.value, id_usuario: id_usuario.value, monto_total: monto_total.value });
  fecha.value=""; id_cliente.value=0; id_usuario.value=0; monto_total.value=0;
  cargarVentas();
};

const eliminar = async (id) => { if(confirm("Eliminar venta?")) await eliminarVenta(id); cargarVentas(); }

onMounted(cargarVentas);
</script>
