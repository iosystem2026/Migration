import { createRouter, createWebHistory } from 'vue-router';

const routes = [
  {
    path: '/',
    redirect: '/manage-clients',
  },
  {
    path: '/manage-clients',
    name: 'ManageClients',
    component: () => import('@/views/ManageClients.vue'),
  },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

export default router;
