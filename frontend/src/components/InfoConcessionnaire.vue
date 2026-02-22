<template>
  <h1>{{ concessionnaire.nom }}</h1>
  <v-btn color="success" text="Créer une voiture" :to="`/concessionnaires/${props.idConcessionnaire}/voitures/creer`" />
  <v-data-iterator class="mt-3" :items="voitures">
    <template #default="{ items }">
      <template
        v-for="(item, i) in items"
        :key="i"
      >
        <v-card v-bind="item.raw">
          <v-card-title>{{ item.raw.marque }} {{ item.raw.modele }} {{ item.raw.annee }} {{ item.raw.prix }}$</v-card-title>
          <v-card-actions>
            <v-btn icon="mdi-pencil" :to="`/voitures/${item.raw.id}/modifier`" />
            <v-btn icon="mdi-delete" @click="supprimerVoiture(item.raw.id)" />
          </v-card-actions>
        </v-card>

        <br>
      </template>
    </template>
  </v-data-iterator>
</template>

<script setup>

  import { defineProps, onMounted, ref } from 'vue'
  import { useRoute, useRouter } from 'vue-router'

  const router = useRouter()
  const route = useRoute()

  const props = defineProps({
    idConcessionnaire: { type: Number, required: true },
  })

  const concessionnaire = ref({})
  const voitures = ref([])

  onMounted(async () => {
    await Promise.all([
      chargerConcessionnaire(),
      chargerVoitures(),
    ])
  })

  async function chargerConcessionnaire () {
    const res = await fetch(`/api/concessionnaires/${route.params.idConcessionnaire}`)
    if (!res.ok) return router.replace('/')

    concessionnaire.value = await res.json()
  }

  async function chargerVoitures () {
    const res = await fetch(`/api/concessionnaires/${route.params.idConcessionnaire}/voitures`)
    if (!res.ok) return router.replace('/')

    voitures.value = await res.json()
  }

  async function supprimerVoiture (id) {
    if (!confirm('Supprimer cette voiture ?')) return
    await fetch(`/api/voitures/${id}`, { method: 'DELETE' })
    await chargerVoitures();
  }
</script>
