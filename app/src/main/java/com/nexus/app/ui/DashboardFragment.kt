package com.nexus.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.nexus.app.MainActivity
import com.nexus.app.R

class DashboardFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_dashboard, container, false)
        val state = (activity as MainActivity).userState

        view.findViewById<TextView>(R.id.score_global).text =
            "Score global : ${state.scores.global}/100"

        view.findViewById<TextView>(R.id.score_logement).text = state.scores.logement.toString()
        view.findViewById<TextView>(R.id.score_revenus).text = state.scores.revenus.toString()
        view.findViewById<TextView>(R.id.score_reseau).text = state.scores.reseau.toString()
        view.findViewById<TextView>(R.id.score_action).text = state.scores.capacite.toString()

        val actionsContainer = view.findViewById<LinearLayout>(R.id.actions_container)
        state.actions.forEachIndexed { index, action ->
            val tv = TextView(requireContext()).apply {
                text = "${index + 1}. $action"
                setTextColor(resources.getColor(R.color.text, null))
                textSize = 15f
                setPadding(0, 12, 0, 12)
            }
            actionsContainer.addView(tv)
        }

        return view
    }
}
