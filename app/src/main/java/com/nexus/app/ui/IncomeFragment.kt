package com.nexus.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.nexus.app.R

class IncomeFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_simple_list, container, false)
        view.findViewById<TextView>(R.id.title).text = "Revenus complémentaires"
        view.findViewById<TextView>(R.id.subtitle).text = "Missions locales adaptées (démonstration)"
        view.findViewById<TextView>(R.id.content).text = """
            • Aide déménagement (3h) — 45-60 €
            • Cours de soutien maths — 18 €/h
            • Distribution flyers — 12 €/h
            • Garde d’animaux — 25-40 €/jour
        """.trimIndent()
        return view
    }
}
