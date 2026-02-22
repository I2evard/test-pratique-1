<template>
  <v-text-field v-model="marque" label="Marque" />
  <v-text-field v-model="modele" label="Modèle" />
  <v-text-field v-model="annee" label="Année" type="number" />
  <v-text-field v-model="prix" label="Prix" type="number" />
  <v-btn color="success" text="Sauvegarder" @click="onSauvegarder" />
</template>

<script setup>
  import { onMounted, ref } from 'vue'
  import { useRouter } from 'vue-router'

  const router = useRouter()

  const props = defineProps({
    idConcessionnaire: { type: Number, default: null },
    idVoiture: { type: Number, default: null },
  })

  let pIdConcessionnaire = null

  const marque = ref('')
  const modele = ref('')
  const annee = ref(null)
  const prix = ref(null)

  onMounted(async () => {
    if (props.idVoiture) {
      await chargerVoiture()
    } else {
      pIdConcessionnaire = props.idConcessionnaire
    }
  })

  async function chargerVoiture () {
    const res = await fetch(`/api/voitures/${props.idVoiture}`)
    const data = await res.json()
    marque.value = data.marque
    modele.value = data.modele
    annee.value = data.annee
    prix.value = data.prix
    pIdConcessionnaire = data.idConcessionnaire
  }

  async function onSauvegarder () {
    let apiUrl = `/api/concessionnaires/${pIdConcessionnaire}/voitures`
    let apiMethod = 'POST'
    if (props.idVoiture) {
      apiUrl = `/api/voitures/${props.idVoiture}`
      apiMethod = 'PUT'
    }
    const data = {
      marque: marque.value,
      modele: modele.value,
      annee: annee.value,
      prix: prix.value,
    }
    const res = await fetch(apiUrl, {
      method: apiMethod,
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(data),
    })
    if (!res.ok) {
      alert('Erreur lors de la sauvegarde')
    }
    await router.replace(`/concessionnaires/${pIdConcessionnaire}`)
  }
</script>
