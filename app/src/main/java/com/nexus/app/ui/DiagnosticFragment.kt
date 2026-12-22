package com.nexus.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.nexus.app.MainActivity
import com.nexus.app.R
import com.nexus.app.data.DiagnosticEngine

class DiagnosticFragment : Fragment() {

    private var currentStep = 0
    private val answers = mutableMapOf<String, String>()

    private lateinit var progressBar: ProgressBar
    private lateinit var questionText: TextView
    private lateinit var choicesContainer: LinearLayout

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_diagnostic, container, false)

        progressBar = view.findViewById(R.id.progress)
        questionText = view.findViewById(R.id.question)
        choicesContainer = view.findViewById(R.id.choices_container)

        renderStep()
        return view
    }

    private fun renderStep() {
        val steps = DiagnosticEngine.steps
        if (currentStep >= steps.size) {
            finish()
            return
        }

        val step = steps[currentStep]
        progressBar.progress = (currentStep * 100) / steps.size
        questionText.text = step.question
        choicesContainer.removeAllViews()

        if (step.isScale) {
            for (i in 0..10) {
                val btn = MaterialButton(requireContext()).apply {
                    text = i.toString()
                    setOnClickListener {
                        answers[step.id] = i.toString()
                        currentStep++
                        renderStep()
                    }
                }
                choicesContainer.addView(btn)
            }
        } else {
            step.choices?.forEach { choice ->
                val btn = MaterialButton(requireContext()).apply {
                    text = choice.label
                    setOnClickListener {
                        answers[step.id] = choice.value
                        currentStep++
                        renderStep()
                    }
                }
                choicesContainer.addView(btn)
            }
        }
    }

    private fun finish() {
        val newState = DiagnosticEngine.compute(answers)
        (activity as? MainActivity)?.onDiagnosticFinished(newState)
    }
}
