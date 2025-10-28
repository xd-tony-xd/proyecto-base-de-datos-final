<template>
  <div>
    <h1>Roles</h1>
    <form @submit.prevent="guardar">
      <input v-model="nombre" placeholder="Nombre" />
      <input v-model="descripcion" placeholder="Descripción" />
      <button type="submit">Agregar</button>
    </form>

    <ul>
      <li v-for="rol in roles" :key="rol.id_rol">
        {{ rol.nombre }} - {{ rol.descripcion }}
        <button @click="editar(rol)">Editar</button>
        <button @click="eliminar(rol.id_rol)">Eliminar</button>
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { getRoles, agregarRol, editarRol, eliminarRol } from "../api/roles";

const roles = ref([]);
const nombre = ref("");
const descripcion = ref("");

const cargarRoles = async () => roles.value = await getRoles();

const guardar = async () => {
  await agregarRol({ nombre: nombre.value, descripcion: descripcion.value });
  nombre.value=""; descripcion.value="";
  cargarRoles();
};

const editar = async (rol) => {
  const nuevoNombre = prompt("Nombre", rol.nombre);
  const nuevaDescripcion = prompt("Descripción", rol.descripcion);
  if (nuevoNombre) await editarRol(rol.id_rol, { ...rol, nombre: nuevoNombre, descripcion: nuevaDescripcion });
  cargarRoles();
};

const eliminar = async (id) => { if(confirm("Eliminar rol?")) await eliminarRol(id); cargarRoles(); }

onMounted(cargarRoles);
</script>
