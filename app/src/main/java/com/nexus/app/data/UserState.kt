package com.nexus.app.data

data class UserState(
    var diagnosticCompleted: Boolean = false,
    var answers: MutableMap<String, String> = mutableMapOf(),
    var scores: Scores = Scores(),
    var freins: List<String> = emptyList(),
    var actions: List<String> = emptyList(),
    var avatarUri: String? = null,
    var traits: Traits = Traits()
)

data class Scores(
    var logement: Int = 0,
    var revenus: Int = 0,
    var reseau: Int = 0,
    var capacite: Int = 0,
    var global: Int = 0
)

data class Traits(
    var confiance: Int = 30,
    var stabilite: Int = 25,
    var clarte: Int = 40,
    var action: Int = 20,
    var energie: Int = 50
)

data class DiagnosticStep(
    val id: String,
    val question: String,
    val choices: List<Choice>? = null,
    val isScale: Boolean = false
)

data class Choice(
    val value: String,
    val label: String
)
