package com.nexus.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.nexus.app.MainActivity
import com.nexus.app.R

class AvatarFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_simple_list, container, false)
        val state = (activity as MainActivity).userState

        view.findViewById<TextView>(R.id.title).text = "Ton avatar"
        view.findViewById<TextView>(R.id.subtitle).text = "Évolue avec ta progression"
        view.findViewById<TextView>(R.id.content).text = """
            Confiance : ${state.traits.confiance}%
            Stabilité : ${state.traits.stabilite}%
            Clarté : ${state.traits.clarte}%
            Action : ${state.traits.action}%
            Énergie : ${state.traits.energie}%
            
            (Upload photo et génération d’avatar à venir dans la prochaine itération)
        """.trimIndent()
        return view
    }
}
