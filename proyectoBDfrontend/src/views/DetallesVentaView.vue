<template>
  <div>
    <h1>Detalles de Venta</h1>
    <form @submit.prevent="guardar">
      <input v-model.number="id_venta" placeholder="ID Venta" type="number" />
      <input v-model.number="id_producto" placeholder="ID Producto" type="number" />
      <input v-model.number="cantidad" placeholder="Cantidad" type="number" />
      <input v-model.number="precio_unitario" placeholder="Precio Unitario" type="number" />
      <button type="submit">Agregar</button>
    </form>

    <ul>
      <li v-for="d in detalles" :key="d.id_detalle">
        Venta: {{ d.id_venta }} - Producto: {{ d.id_producto }} - Cantidad: {{ d.cantidad }} - Subtotal: {{ d.subtotal }}
        <button @click="eliminar(d.id_detalle)">Eliminar</button>
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { getDetallesVenta, agregarDetalleVenta, eliminarDetalleVenta } from "../api/detallesVenta";

const detalles = ref([]);
const id_venta = ref(0);
const id_producto = ref(0);
const cantidad = ref(0);
const precio_unitario = ref(0);

const cargarDetalles = async () => detalles.value = await getDetallesVenta();

const guardar = async () => {
  await agregarDetalleVenta({ id_venta: id_venta.value, id_producto: id_producto.value, cantidad: cantidad.value, precio_unitario: precio_unitario.value });
  id_venta.value=0; id_producto.value=0; cantidad.value=0; precio_unitario.value=0;
  cargarDetalles();
};

const eliminar = async (id) => { if(confirm("Eliminar detalle?")) await eliminarDetalleVenta(id); cargarDetalles(); }

onMounted(cargarDetalles);
</script>
