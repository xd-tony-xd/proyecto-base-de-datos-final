<template>
  <div>
    <h1>Productos</h1>
    <form @submit.prevent="guardar">
      <input v-model="nombre" placeholder="Nombre" />
      <input v-model="descripcion" placeholder="Descripción" />
      <input v-model="imagen" placeholder="URL Imagen" />
      <input v-model.number="precio_compra" placeholder="Precio Compra" type="number" />
      <input v-model.number="precio_venta" placeholder="Precio Venta" type="number" />
      <input v-model.number="stock" placeholder="Stock" type="number" />
      <input v-model.number="id_categoria" placeholder="ID Categoría" type="number" />
      <button type="submit">Agregar</button>
    </form>

    <ul>
      <li v-for="prod in productos" :key="prod.id_producto">
        {{ prod.nombre }} - {{ prod.descripcion }} - Stock: {{ prod.stock }}
        <button @click="editar(prod)">Editar</button>
        <button @click="eliminar(prod.id_producto)">Eliminar</button>
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { getProductos, agregarProducto, editarProducto, eliminarProducto } from "../api/productos";

const productos = ref([]);
const nombre = ref("");
const descripcion = ref("");
const imagen = ref("");
const precio_compra = ref(0);
const precio_venta = ref(0);
const stock = ref(0);
const id_categoria = ref(0);

const cargarProductos = async () => productos.value = await getProductos();

const guardar = async () => {
  await agregarProducto({ nombre: nombre.value, descripcion: descripcion.value, imagen: imagen.value, precio_compra: precio_compra.value, precio_venta: precio_venta.value, stock: stock.value, id_categoria: id_categoria.value });
  nombre.value=""; descripcion.value=""; imagen.value=""; precio_compra.value=0; precio_venta.value=0; stock.value=0; id_categoria.value=0;
  cargarProductos();
};

const editar = async (prod) => {
  const nuevoNombre = prompt("Nombre", prod.nombre);
  const nuevaDescripcion = prompt("Descripción", prod.descripcion);
  if (nuevoNombre) await editarProducto(prod.id_producto, { ...prod, nombre: nuevoNombre, descripcion: nuevaDescripcion });
  cargarProductos();
};

const eliminar = async (id) => { if(confirm("Eliminar producto?")) await eliminarProducto(id); cargarProductos(); }

onMounted(cargarProductos);
</script>
