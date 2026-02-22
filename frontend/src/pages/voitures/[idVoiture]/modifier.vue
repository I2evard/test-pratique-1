<template>
  <v-card class="ma-3 pa-3" style="max-width: 600px">
    <EditionVoiture v-if="id" :id-voiture="id" />
  </v-card>
</template>

<script setup>
  import { onMounted, ref } from 'vue'
  import { useRoute, useRouter } from 'vue-router'
  import EditionVoiture from '@/components/EditionVoiture.vue'

  const router = useRouter()
  const route = useRoute()

  const id = ref(null)

  onMounted(() => {
    try {
      id.value = Number.parseInt(route.params.idVoiture)
    } catch (error) {
      console.error(error)
      router.replace('/')
    }
  })
</script>
