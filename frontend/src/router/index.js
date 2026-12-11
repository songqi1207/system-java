import { createRouter, createWebHistory } from 'vue-router'
import StudentList from '../views/StudentList.vue'
import StudentForm from '../views/StudentForm.vue'

const routes = [
    {
        path: '/',
        name: 'StudentList',
        component: StudentList
    },
    {
        path: '/student/add',
        name: 'AddStudent',
        component: StudentForm
    },
    {
        path: '/student/edit/:id',
        name: 'EditStudent',
        component: StudentForm,
        props: true
    }
]

const router = createRouter({
    history: createWebHistory(process.env.BASE_URL),
    routes
})

export default router 