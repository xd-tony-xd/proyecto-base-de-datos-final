import { createRouter, createWebHistory } from 'vue-router'

import Dashboard from '../views/Dashboard.vue'
import CategoriasView from '../views/CategoriasView.vue'
import ProductosView from '../views/ProductosView.vue'
import ClientesView from '../views/ClientesView.vue'
import ProveedoresView from '../views/ProveedoresView.vue'
import RolesView from '../views/RolesView.vue'
import UsuariosView from '../views/UsuariosView.vue'
import ComprasView from '../views/ComprasView.vue'
import VentasView from '../views/VentasView.vue'
import DetallesVentaView from '../views/DetallesVentaView.vue'

const routes = [
  {
    path: '/',
    component: Dashboard,
    children: [
      { path: '', redirect: 'categorias' },
      { path: 'categorias', component: CategoriasView },
      { path: 'productos', component: ProductosView },
      { path: 'clientes', component: ClientesView },
      { path: 'proveedores', component: ProveedoresView },
      { path: 'roles', component: RolesView },
      { path: 'usuarios', component: UsuariosView },
      { path: 'compras', component: ComprasView },
      { path: 'ventas', component: VentasView },
      { path: 'detalles-venta', component: DetallesVentaView },
    ]
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

export default router
