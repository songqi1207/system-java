<template>
    <div class="student-list">
        <div class="actions">
            <el-button type="primary" @click="$router.push('/student/add')">添加学生</el-button>
        </div>

        <el-table :data="students" border style="width: 100%">
            <el-table-column prop="studentNumber" label="学号" width="120" />
            <el-table-column prop="name" label="姓名" width="120" />
            <el-table-column prop="gender" label="性别" width="80" />
            <el-table-column prop="className" label="班级" width="120" />
            <el-table-column prop="phone" label="电话" width="120" />
            <el-table-column prop="email" label="邮箱" width="180" />
            <el-table-column label="操作" width="180">
                <template #default="scope">
                    <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
                    <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
                </template>
            </el-table-column>
        </el-table>

        <div class="pagination">
            <el-pagination v-model:currentPage="currentPage" v-model:pageSize="pageSize" :total="total"
                :page-sizes="[10, 20, 50, 100]" layout="total, sizes, prev, pager, next" @size-change="handleSizeChange"
                @current-change="handleCurrentChange" />
        </div>
    </div>
</template>

<script>
import axios from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus'

export default {
    name: 'StudentList',
    data() {
        return {
            students: [],
            currentPage: 1,
            pageSize: 10,
            total: 0
        }
    },
    created() {
        this.fetchStudents()
    },
    methods: {
        async fetchStudents() {
            try {
                const response = await axios.get(`http://localhost:8080/api/students?page=${this.currentPage - 1}&size=${this.pageSize}`)
                this.students = response.data.content
                this.total = response.data.totalElements
            } catch (error) {
                ElMessage.error('获取学生列表失败')
            }
        },
        handleEdit(row) {
            this.$router.push(`/student/edit/${row.id}`)
        },
        async handleDelete(row) {
            try {
                await ElMessageBox.confirm('确定要删除这个学生吗？', '提示', {
                    type: 'warning'
                })
                await axios.delete(`http://localhost:8080/api/students/${row.id}`)
                ElMessage.success('删除成功')
                this.fetchStudents()
            } catch (error) {
                if (error !== 'cancel') {
                    ElMessage.error('删除失败')
                }
            }
        },
        handleSizeChange(val) {
            this.pageSize = val
            this.fetchStudents()
        },
        handleCurrentChange(val) {
            this.currentPage = val
            this.fetchStudents()
        }
    }
}
</script>

<style scoped>
.student-list {
    padding: 20px;
}

.actions {
    margin-bottom: 20px;
}

.pagination {
    margin-top: 20px;
    text-align: right;
}
</style>