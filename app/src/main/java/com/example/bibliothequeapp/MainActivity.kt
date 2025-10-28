package com.example.bibliothequeapp

import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.SpannableStringBuilder
import android.text.style.ForegroundColorSpan
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.bibliothequeapp.databinding.ActivityMainBinding // Import auto-généré

class MainActivity : AppCompatActivity() {

    // Variable pour le View Binding
    private lateinit var binding: ActivityMainBinding

    // Notre liste de livres et notre adaptateur
    private val listeLivres = mutableListOf<Livre>()
    private lateinit var adapterLivres: AdapterLivres

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialiser le View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Initialiser le RecyclerView
        setupRecyclerView()

        // 2. Gérer le clic sur le bouton "Ajouter" (Question 7)
        setupAjouterButton()

        // 3. Gérer le clic sur un item de la liste (Question 5)
        setupItemClickListener()

        // 4. Gérer le switch Dark Mode (Question 6)
        setupDarkModeSwitch()
    }

    private fun setupRecyclerView() {
        // Ajouter quelques exemples de livres au démarrage
        listeLivres.add(Livre("L'Étranger", 150.0, "https://m.media-amazon.com/images/I/71Fe8cl8+ZL._AC_UF1000,1000_QL80_.jpg", true))
        listeLivres.add(Livre("1984", 180.0, "https://m.media-amazon.com/images/I/71rpaJliKXL._AC_UF1000,1000_QL80_.jpg", false))

        adapterLivres = AdapterLivres(listeLivres)
        binding.recyclerViewLivres.adapter = adapterLivres
        // Le LayoutManager est déjà défini dans le XML, mais c'est bien de le confirmer.
        // binding.recyclerViewLivres.layoutManager = LinearLayoutManager(this)
    }

    private fun setupAjouterButton() {
        // Q7: Logique du bouton "Ajouter"
        binding.buttonAjouter.setOnClickListener {
            // Récupérer les données des champs
            val titre = binding.editTextTitre.text.toString()
            val prixStr = binding.editTextPrix.text.toString()
            val imageUrl = binding.editTextImageUrl.text.toString()
            val disponible = binding.checkBoxDisponibleForm.isChecked

            // Q7: Condition 1 - Vérifier que les champs ne sont pas vides
            if (titre.isBlank() || prixStr.isBlank() || imageUrl.isBlank()) {
                Toast.makeText(this, "Tous les champs doivent être remplis", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val prix = prixStr.toDoubleOrNull()

            // Q7: Condition 2 - Vérifier que le prix est supérieur à 0
            if (prix == null || prix <= 0) {
                Toast.makeText(this, "Le prix doit être un nombre supérieur à 0", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Si tout est valide, créer et ajouter le livre
            val nouveauLivre = Livre(titre, prix, imageUrl, disponible)
            listeLivres.add(nouveauLivre)

            // Notifier l'adaptateur qu'un nouvel item a été inséré à la fin
            adapterLivres.notifyItemInserted(listeLivres.size - 1)

            // Vider les champs
            binding.editTextTitre.text.clear()
            binding.editTextPrix.text.clear()
            binding.editTextImageUrl.text.clear()
            binding.checkBoxDisponibleForm.isChecked = false
        }
    }

    private fun setupItemClickListener() {
        // Q5: Action de clic sur un livre
        adapterLivres.onItemClick = { livre ->
            // Déterminer le texte et la couleur pour la disponibilité
            val (texteDispo, couleur) = if (livre.disponible) {
                "Disponible" to Color.GREEN
            } else {
                "Non disponible" to Color.RED
            }

            // Créer un SpannableString pour colorer le texte
            val spannableDispo = SpannableString(texteDispo).apply {
                setSpan(ForegroundColorSpan(couleur), 0, length, 0)
            }

            // Construire le message de la boîte de dialogue
            val message = "Titre : ${livre.titre}\n" +
                    "Prix : ${livre.prix} DH\n" +
                    "Disponibilité : "


            val combinedMessage = SpannableStringBuilder(message)
            combinedMessage.append(spannableDispo)
            // Afficher la boîte de dialogue (AlertDialog)
            AlertDialog.Builder(this)
                .setTitle("Détails du Livre")
                .setMessage(combinedMessage)
                .setPositiveButton("OK", null)
                .show()
        }
    }

    private fun setupDarkModeSwitch() {
        // Q6: Logique du mode sombre
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Activer le mode sombre
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                // Activer le mode clair
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }
}