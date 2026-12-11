<template>
    <div class="student-form">
        <h2>{{ isEdit ? '编辑学生' : '添加学生' }}</h2>
        <el-form ref="form" :model="formData" :rules="rules" label-width="100px">
            <el-form-item label="学号" prop="studentNumber">
                <el-input v-model="formData.studentNumber" />
            </el-form-item>
            <el-form-item label="姓名" prop="name">
                <el-input v-model="formData.name" />
            </el-form-item>
            <el-form-item label="性别" prop="gender">
                <el-select v-model="formData.gender" placeholder="请选择性别">
                    <el-option label="男" value="男" />
                    <el-option label="女" value="女" />
                </el-select>
            </el-form-item>
            <el-form-item label="出生日期" prop="dateOfBirth">
                <el-date-picker v-model="formData.dateOfBirth" type="date" placeholder="选择日期" format="YYYY-MM-DD"
                    value-format="YYYY-MM-DD" />
            </el-form-item>
            <el-form-item label="班级" prop="className">
                <el-input v-model="formData.className" />
            </el-form-item>
            <el-form-item label="电话" prop="phone">
                <el-input v-model="formData.phone" />
            </el-form-item>
            <el-form-item label="邮箱" prop="email">
                <el-input v-model="formData.email" />
            </el-form-item>
            <el-form-item label="地址" prop="address">
                <el-input v-model="formData.address" type="textarea" />
            </el-form-item>
            <el-form-item label="备注" prop="remarks">
                <el-input v-model="formData.remarks" type="textarea" />
            </el-form-item>
            <el-form-item>
                <el-button type="primary" @click="handleSubmit">保存</el-button>
                <el-button @click="$router.push('/')">取消</el-button>
            </el-form-item>
        </el-form>
    </div>
</template>

<script>
import axios from 'axios'
import { ElMessage } from 'element-plus'

export default {
    name: 'StudentForm',
    props: {
        id: {
            type: String,
            default: ''
        }
    },
    data() {
        return {
            isEdit: false,
            formData: {
                studentNumber: '',
                name: '',
                gender: '',
                dateOfBirth: '',
                className: '',
                phone: '',
                email: '',
                address: '',
                remarks: ''
            },
            rules: {
                studentNumber: [
                    { required: true, message: '请输入学号', trigger: 'blur' }
                ],
                name: [
                    { required: true, message: '请输入姓名', trigger: 'blur' }
                ],
                className: [
                    { required: true, message: '请输入班级', trigger: 'blur' }
                ]
            }
        }
    },
    created() {
        if (this.id) {
            this.isEdit = true
            this.fetchStudent()
        }
    },
    methods: {
        async fetchStudent() {
            try {
                const response = await axios.get(`http://localhost:8080/api/students/${this.id}`)
                this.formData = response.data
            } catch (error) {
                ElMessage.error('获取学生信息失败')
                this.$router.push('/')
            }
        },
        async handleSubmit() {
            try {
                await this.$refs.form.validate()
                if (this.isEdit) {
                    await axios.put(`http://localhost:8080/api/students/${this.id}`, this.formData)
                } else {
                    await axios.post('http://localhost:8080/api/students', this.formData)
                }
                ElMessage.success('保存成功')
                this.$router.push('/')
            } catch (error) {
                if (error.response) {
                    ElMessage.error(error.response.data.message || '保存失败')
                }
            }
        }
    }
}
</script>

<style scoped>
.student-form {
    max-width: 600px;
    margin: 0 auto;
    padding: 20px;
}
</style>