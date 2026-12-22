package com.nexus.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.nexus.app.R

class HousingFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_simple_list, container, false)
        view.findViewById<TextView>(R.id.title).text = "Cohabitation"
        view.findViewById<TextView>(R.id.subtitle).text = "Profils compatibles près de toi (données de démonstration)"
        view.findViewById<TextView>(R.id.content).text = """
            • Léa, 24 ans — Étudiante • Budget 450-550 €
            • Hugo, 27 ans — Développeur freelance
            • Sara & Mehdi — Maison avec jardin
        """.trimIndent()
        return view
    }
}
