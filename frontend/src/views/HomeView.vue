<script setup>
import { ref } from 'vue';
import { testApi } from '@/api/test';

const message = ref('尚未连接后端')

const handleTest = async () => {
  try {
    const res = await testApi()
    message.value = res.data
  } catch (error){
    message.value = '后端连接失败'
    console.error(error)
  }
}
</script>

<template>
<div>
<h1>MindBase-AI</h1>

<el-button type="primary" @click="handleTest">
  测试后端连接
</el-button>
<p>{{ message }}</p>
</div>
</template>
