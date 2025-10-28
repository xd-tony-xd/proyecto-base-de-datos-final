<template>
  <div class="flex h-screen bg-gray-100 text-gray-800">
    <!-- Sidebar -->
    <aside class="w-64 bg-blue-900 text-white flex flex-col">
      <!-- Logo -->
      <div class="flex items-center justify-center h-16 border-b border-blue-800">
        <span class="text-lg font-semibold tracking-wide">Admin Dashboard</span>
      </div>

      <!-- Menú -->
      <nav class="flex-1 mt-6 space-y-1">
        <router-link
          v-for="item in menu"
          :key="item.name"
          :to="item.path"
          class="w-full flex items-center gap-3 px-6 py-3 text-sm font-medium transition-all duration-150
                 hover:bg-blue-800 focus:bg-blue-700"
          :class="{ 'bg-blue-800': isActive(item.path) }"
        >
          <span class="text-lg">{{ item.icon }}</span>
          <span>{{ item.name }}</span>
        </router-link>
      </nav>

      <!-- Footer -->
      <div class="p-4 border-t border-blue-800 text-center text-sm text-blue-200">
        ⚙️ Settings
      </div>
    </aside>

    <!-- Main area -->
    <div class="flex-1 flex flex-col">
      <!-- Navbar -->
      <header class="h-16 bg-white border-b border-gray-200 flex items-center justify-between px-6 shadow-sm">
        <div class="flex items-center gap-3 w-1/2">
          <input
            type="text"
            placeholder="Buscar..."
            class="w-full border border-gray-300 rounded-md px-3 py-1.5 text-sm focus:ring-2 focus:ring-blue-500 focus:outline-none"
          />
        </div>
        <div class="flex items-center gap-3">
          <img
            src="https://i.pravatar.cc/40"
            alt="User avatar"
            class="w-8 h-8 rounded-full"
          />
          <span class="text-sm font-medium text-gray-700">Admin User</span>
        </div>
      </header>

      <!-- Contenido dinámico -->
      <main class="flex-1 p-6 overflow-y-auto">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup>
import { useRoute } from "vue-router";

const route = useRoute();

const menu = [
  { name: "Categorías", path: "/categorias", icon: "📂" },
  { name: "Productos", path: "/productos", icon: "🛒" },
  { name: "Clientes", path: "/clientes", icon: "👤" },
  { name: "Proveedores", path: "/proveedores", icon: "🏭" },
  { name: "Usuarios", path: "/usuarios", icon: "🧑‍💻" },
  { name: "Roles", path: "/roles", icon: "🔑" },
  { name: "Compras", path: "/compras", icon: "💳" },
  { name: "Ventas", path: "/ventas", icon: "💰" },
  { name: "Detalles Venta", path: "/detalles-venta", icon: "📄" },
];

const isActive = (path) => route.path === path;
</script>

<style scoped>
/* Scroll del sidebar más elegante */
aside nav::-webkit-scrollbar {
  width: 6px;
}
aside nav::-webkit-scrollbar-thumb {
  background-color: rgba(255, 255, 255, 0.3);
  border-radius: 3px;
}
aside nav::-webkit-scrollbar-thumb:hover {
  background-color: rgba(255, 255, 255, 0.5);
}
</style>
