package com.example.bibliothequeapp


// Fichier: AdapterLivres.kt
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class AdapterLivres(private val listeLivres: MutableList<Livre>) :
    RecyclerView.Adapter<AdapterLivres.LivreViewHolder>() {

    // Pour gérer le clic (utilisé à la Q5)
    var onItemClick: ((Livre) -> Unit)? = null

    inner class LivreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageCouverture: ImageView = itemView.findViewById(R.id.imageViewCouverture)
        val titreLivre: TextView = itemView.findViewById(R.id.textViewTitre)
        val prixLivre: TextView = itemView.findViewById(R.id.textViewPrix)
        val checkDisponible: CheckBox = itemView.findViewById(R.id.checkBoxDisponible)

        init {
            // Définit le listener sur l'item entier
            itemView.setOnClickListener {
                onItemClick?.invoke(listeLivres[adapterPosition])
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LivreViewHolder {
        // Crée la vue de l'item à partir de notre XML
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.livre_item, parent, false)
        return LivreViewHolder(view)
    }

    override fun onBindViewHolder(holder: LivreViewHolder, position: Int) {
        // Récupère le livre à cette position
        val livre = listeLivres[position]

        // Lie les données aux vues
        holder.titreLivre.text = livre.titre
        holder.prixLivre.text = "Prix: ${livre.prix} DH"
        holder.checkDisponible.isChecked = livre.disponible

        // Utiliser Glide pour charger l'image depuis l'URL
        Glide.with(holder.itemView.context)
            .load(livre.image)
            .placeholder(R.mipmap.ic_launcher) // Image par défaut
            .error(R.mipmap.ic_launcher_round) // Image en cas d'erreur
            .into(holder.imageCouverture)
    }

    override fun getItemCount(): Int {
        return listeLivres.size
    }
}