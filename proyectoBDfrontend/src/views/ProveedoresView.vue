<template>
  <div>
    <h1>Proveedores</h1>
    <form @submit.prevent="guardar">
      <input v-model="razon_social" placeholder="Razón social" />
      <input v-model="contacto" placeholder="Contacto" />
      <input v-model="telefono" placeholder="Teléfono" />
      <input v-model="direccion" placeholder="Dirección" />
      <button type="submit">Agregar</button>
    </form>

    <ul>
      <li v-for="p in proveedores" :key="p.id_proveedor">
        {{ p.razon_social }} - {{ p.contacto }} - {{ p.telefono }}
        <button @click="editar(p)">Editar</button>
        <button @click="eliminar(p.id_proveedor)">Eliminar</button>
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { getProveedores, agregarProveedor, editarProveedor, eliminarProveedor } from "../api/proveedores";

const proveedores = ref([]);
const razon_social = ref("");
const contacto = ref("");
const telefono = ref("");
const direccion = ref("");

const cargarProveedores = async () => proveedores.value = await getProveedores();

const guardar = async () => {
  await agregarProveedor({ razon_social: razon_social.value, contacto: contacto.value, telefono: telefono.value, direccion: direccion.value });
  razon_social.value=""; contacto.value=""; telefono.value=""; direccion.value="";
  cargarProveedores();
};

const editar = async (p) => {
  const nuevoNombre = prompt("Razón social", p.razon_social);
  if (nuevoNombre) await editarProveedor(p.id_proveedor, { ...p, razon_social: nuevoNombre });
  cargarProveedores();
};

const eliminar = async (id) => { if(confirm("Eliminar proveedor?")) await eliminarProveedor(id); cargarProveedores(); }

onMounted(cargarProveedores);
</script>
