<template>
  <div>
    <h1>Usuarios</h1>
    <form @submit.prevent="guardar">
      <input v-model="nombre" placeholder="Nombre" />
      <input v-model="correo" placeholder="Correo" />
      <input v-model="contraseña" placeholder="Contraseña" type="password" />
      <input v-model.number="id_rol" placeholder="ID Rol" type="number" />
      <button type="submit">Agregar</button>
    </form>

    <ul>
      <li v-for="u in usuarios" :key="u.id_usuario">
        {{ u.nombre }} - {{ u.correo }} - Rol: {{ u.id_rol }}
        <button @click="editar(u)">Editar</button>
        <button @click="eliminar(u.id_usuario)">Eliminar</button>
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { getUsuarios, agregarUsuario, editarUsuario, eliminarUsuario } from "../api/usuarios";

const usuarios = ref([]);
const nombre = ref("");
const correo = ref("");
const contraseña = ref("");
const id_rol = ref(0);

const cargarUsuarios = async () => usuarios.value = await getUsuarios();

const guardar = async () => {
  await agregarUsuario({ nombre: nombre.value, correo: correo.value, contraseña: contraseña.value, id_rol: id_rol.value });
  nombre.value=""; correo.value=""; contraseña.value=""; id_rol.value=0;
  cargarUsuarios();
};

const editar = async (u) => {
  const nuevoNombre = prompt("Nombre", u.nombre);
  if (nuevoNombre) await editarUsuario(u.id_usuario, { ...u, nombre: nuevoNombre });
  cargarUsuarios();
};

const eliminar = async (id) => { if(confirm("Eliminar usuario?")) await eliminarUsuario(id); cargarUsuarios(); }

onMounted(cargarUsuarios);
</script>
