<script setup>
import { ref, onMounted } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import axiosInstance from '@/api/axiosInstance';

const clients = ref([]);
const form = ref({
  id: undefined,
  firstName: '',
  lastName: '',
  phone: '',
  country: '',
});
const loading = ref(false);
const searchQuery = ref('');
const tableData = ref([]);

const fetchClients = async () => {
  try {
    loading.value = true;
    const response = await axiosInstance.get('/clients');
    clients.value = response.data.data;
    tableData.value = response.data.data;
  } catch (error) {
    ElMessage.error('Failed to load clients');
  } finally {
    loading.value = false;
  }
};

const handleAdd = async () => {
  if (!form.value.firstName || !form.value.lastName) {
    ElMessage.warning('First Name and Last Name are required');
    return;
  }

  loading.value = true;
  try {
    const response = await axiosInstance.post('/clients', form.value);
    clients.value.push(response.data.data);
    tableData.value = [...clients.value];
    form.value = {
      id: undefined,
      firstName: '',
      lastName: '',
      phone: '',
      country: '',
    };
    ElMessage.success('Client added successfully');
  } catch (error) {
    const message = error.response?.data?.message || 'Failed to add client';
    ElMessage.error(message);
  } finally {
    loading.value = false;
  }
};

const handleEdit = async () => {
  if (!form.value.id) {
    ElMessage.warning('Please select a client to edit');
    return;
  }

  loading.value = true;
  try {
    const response = await axiosInstance.put(
      `/clients/${form.value.id}`,
      form.value,
    );
    const index = clients.value.findIndex((c) => c.id === form.value.id);
    if (index !== -1) {
      clients.value[index] = response.data.data;
      tableData.value = [...clients.value];
    }
    ElMessage.success('Client updated successfully');
  } catch (error) {
    const message = error.response?.data?.message || 'Failed to update client';
    ElMessage.error(message);
  } finally {
    loading.value = false;
  }
};

const handleRemove = async () => {
  if (!form.value.id) {
    ElMessage.warning('Please select a client to remove');
    return;
  }

  try {
    await ElMessageBox.confirm(
      'Are you sure you want to delete this client?',
      'Warning',
      {
        confirmButtonText: 'OK',
        cancelButtonText: 'Cancel',
        type: 'warning',
      },
    );
    await axiosInstance.delete(`/clients/${form.value.id}`);
    clients.value = clients.value.filter((c) => c.id !== form.value.id);
    tableData.value = [...clients.value];
    form.value = {
      id: undefined,
      firstName: '',
      lastName: '',
      phone: '',
      country: '',
    };
    ElMessage.success('Client deleted successfully');
  } catch (error) {
    if (error !== 'cancel') {
      const message =
        error.response?.data?.message || 'Failed to delete client';
      ElMessage.error(message);
    }
  }
};

const handleClearFields = () => {
  form.value = {
    id: undefined,
    firstName: '',
    lastName: '',
    phone: '',
    country: '',
  };
  searchQuery.value = '';
  tableData.value = [...clients.value];
};

const handleCellClick = (row) => {
  form.value = {
    id: row.id,
    firstName: row.firstName,
    lastName: row.lastName,
    phone: row.phone,
    country: row.country,
  };
};

const handleSearch = () => {
  if (!searchQuery.value.trim()) {
    tableData.value = [...clients.value];
    return;
  }
  const query = searchQuery.value.toLowerCase();
  tableData.value = clients.value.filter(
    (client) =>
      client.firstName?.toLowerCase().includes(query) ||
      client.lastName?.toLowerCase().includes(query) ||
      client.phone?.toLowerCase().includes(query) ||
      client.country?.toLowerCase().includes(query),
  );
};

onMounted(() => {
  fetchClients();
});
</script>

<template>
  <div class="manage-clients">
    <el-card class="dashboard-card">
      <template #header>
        <div class="card-header">
          <div class="header-title">
            <el-icon class="header-icon"><User /></el-icon>
            Manage Clients
          </div>
          <div class="header-subtitle">Client Management Dashboard</div>
        </div>
      </template>

      <!-- 입력 폼 영역 -->
      <div class="form-section">
        <el-row :gutter="24">
          <el-col :xs="24" :sm="24" :md="24" class="button-row-wrapper">
            <div class="button-row">
              <el-button
                type="primary"
                @click="handleAdd"
                :loading="loading"
                size="default"
              >
                <el-icon class="button-icon"><Plus /></el-icon>
                Add Client
              </el-button>
              <el-button
                @click="handleEdit"
                :loading="loading"
                size="default"
                class="btn-purple"
              >
                <el-icon class="button-icon"><Edit /></el-icon>
                Edit
              </el-button>
              <el-button type="danger" @click="handleRemove" size="default">
                <el-icon class="button-icon"><Delete /></el-icon>
                Remove
              </el-button>
              <el-button
                type="info"
                plain
                @click="handleClearFields"
                size="default"
              >
                <el-icon class="button-icon"><Refresh /></el-icon>
                Clear Fields
              </el-button>
            </div>
          </el-col>
        </el-row>

        <div class="input-rows">
          <el-row :gutter="24">
            <el-col :xs="24" :sm="12" :md="6">
              <el-form-item label="ID">
                <el-input
                  v-model="form.id"
                  disabled
                  placeholder="Auto-generated"
                  class="form-input"
                >
                  <template #prefix>
                    <el-icon class="input-icon"><Key /></el-icon>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="6">
              <el-form-item label="First Name">
                <el-input
                  v-model="form.firstName"
                  placeholder="Enter first name"
                  class="form-input"
                >
                  <template #prefix>
                    <el-icon class="input-icon"><User /></el-icon>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="6">
              <el-form-item label="Last Name">
                <el-input
                  v-model="form.lastName"
                  placeholder="Enter last name"
                  class="form-input"
                >
                  <template #prefix>
                    <el-icon class="input-icon"><User /></el-icon>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="24">
            <el-col :xs="24" :sm="12" :md="6">
              <el-form-item label="Phone">
                <el-input
                  v-model="form.phone"
                  placeholder="010-0000-0000"
                  class="form-input"
                >
                  <template #prefix>
                    <el-icon class="input-icon"><Phone /></el-icon>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :xs="24" :sm="12" :md="6">
              <el-form-item label="Country">
                <el-input
                  v-model="form.country"
                  placeholder="Enter country"
                  class="form-input"
                >
                  <template #prefix>
                    <el-icon class="input-icon"><Location /></el-icon>
                  </template>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </div>
      </div>

      <!-- 테이블 영역 -->
      <div class="table-section">
        <div class="table-toolbar">
          <div class="toolbar-inner">
            <el-button type="primary" @click="handleSearch" size="default">
              <el-icon class="button-icon"><Search /></el-icon>
              Search
            </el-button>
            <el-input
              v-model="searchQuery"
              placeholder="Search by name, phone, or country..."
              class="search-input"
              clearable
              @keyup.enter="handleSearch"
            >
              <template #prefix>
                <el-icon class="search-icon"><Search /></el-icon>
              </template>
            </el-input>
          </div>
        </div>

        <el-table
          :data="tableData"
          style="width: 100%"
          stripe
          highlight-current-row
          border
          :header-cell-style="tableHeaderStyle"
          :cell-style="tableCellStyle"
          @row-click="handleCellClick"
        >
          <el-table-column
            prop="id"
            label="ID"
            width="80"
            align="center"
            sortable
          />
          <el-table-column
            prop="firstName"
            label="First Name"
            min-width="120"
            show-overflow-tooltip
            sortable
          />
          <el-table-column
            prop="lastName"
            label="Last Name"
            min-width="120"
            show-overflow-tooltip
            sortable
          />
          <el-table-column
            prop="phone"
            label="Phone No"
            min-width="140"
            show-overflow-tooltip
            sortable
          />
          <el-table-column
            prop="country"
            label="Country"
            min-width="120"
            show-overflow-tooltip
            sortable
          />
        </el-table>

        <div class="table-footer">
          <el-pagination
            v-model:current-page="currentPage"
            :page-size="pageSize"
            :total="tableData.length"
            layout="total, sizes, prev, pager, next, jumper"
            :page-sizes="[10, 20, 50, 100]"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
          />
        </div>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  data() {
    return {
      currentPage: 1,
      pageSize: 10,
    };
  },
  methods: {
    handleSizeChange(val) {
      this.pageSize = val;
    },
    handleCurrentChange(val) {
      this.currentPage = val;
    },
    tableHeaderStyle() {
      return {
        background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
        color: '#ffffff',
        fontWeight: '600',
        fontSize: '14px',
      };
    },
    tableCellStyle() {
      return {
        padding: '12px 0',
      };
    },
  },
};
</script>

<style scoped>
.manage-clients {
  padding: 24px;
  background: linear-gradient(135deg, #f5f7fa 0%, #e9ecef 100%);
  min-height: 100vh;
}

.dashboard-card {
  border: none;
  border-radius: 16px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.08);
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0;
}

.header-title {
  font-size: 24px;
  font-weight: 700;
  color: #2d3748;
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px 0;
}

.header-icon {
  font-size: 28px;
  color: #667eea;
}

.header-subtitle {
  font-size: 14px;
  color: #718096;
  font-weight: 400;
}

.form-section {
  padding: 32px;
  background: linear-gradient(135deg, #f8f9ff 0%, #f0f2ff 100%);
  border-radius: 12px;
  margin-bottom: 24px;
  border: 1px solid #e2e8f0;
}

.form-section .el-form-item {
  margin-bottom: 20px;
}

.form-section .el-form-item__label {
  font-weight: 600;
  color: #4a5568;
  font-size: 14px;
}

.form-input {
  width: 100%;
}

.input-icon {
  color: #a0aec0;
  font-size: 16px;
  transition: color 0.3s ease;
}

.form-input:focus-within .input-icon {
  color: #667eea;
}

.button-row {
  display: flex;
  align-items: center;
  gap: 12px;
  padding-top: 8px;
  margin-bottom: 12px;
}

.input-rows {
  margin-top: 0;
}

.table-section {
  padding: 0 8px;
}

.table-toolbar {
  display: flex;
  justify-content: flex-start;
  align-items: center;
  margin-bottom: 20px;
  gap: 16px;
}

.toolbar-inner {
  display: flex;
  align-items: center;
  gap: 12px;
  width: 100%;
}

.search-input {
  flex: 1;
  max-width: none;
}

.search-icon {
  color: #a0aec0;
  font-size: 16px;
}

.button-icon {
  margin-right: 6px;
  font-size: 16px;
}

/* Custom button styles */
.btn-purple {
  background-color: #d8b4fe;
  border-color: #c084fc;
  color: #4c1d95;
}

.btn-purple:hover {
  background-color: #c084fc;
  border-color: #a855f7;
  color: #4c1d95;
}

.btn-purple:active {
  background-color: #a855f7;
  border-color: #9333ea;
  color: #ffffff;
}

:deep(.el-button--info.is-plain) {
  background-color: #f3f4f6;
  border-color: #d1d5db;
  color: #374151;
}

:deep(.el-button--info.is-plain:hover) {
  background-color: #e5e7eb;
  border-color: #9ca3af;
  color: #111827;
}
</style>
