package com.nexus.app.data

object DiagnosticEngine {

    val steps = listOf(
        DiagnosticStep(
            id = "logement",
            question = "Quelle est ta situation de logement actuelle ?",
            choices = listOf(
                Choice("parents", "Chez mes parents / famille"),
                Choice("colocation", "En colocation"),
                Choice("seul", "Seul(e) en location"),
                Choice("autre", "Autre (foyer, temporaire…)")
            )
        ),
        DiagnosticStep(
            id = "revenus",
            question = "Quels sont tes revenus mensuels nets approximatifs ?",
            choices = listOf(
                Choice("0-400", "Moins de 400 €"),
                Choice("400-800", "400 – 800 €"),
                Choice("800-1300", "800 – 1 300 €"),
                Choice("1300+", "Plus de 1 300 €")
            )
        ),
        DiagnosticStep(
            id = "frein",
            question = "Qu’est-ce qui te bloque le plus aujourd’hui pour être autonome ?",
            choices = listOf(
                Choice("logement", "Le coût / l’accès au logement"),
                Choice("revenus", "Revenus insuffisants ou instables"),
                Choice("peur", "Peur de ne pas y arriver / manque de confiance"),
                Choice("reseau", "Manque de réseau ou d’entraide"),
                Choice("charge", "Charge mentale / saturation")
            )
        ),
        DiagnosticStep(
            id = "intensite",
            question = "Sur une échelle de 0 à 10, à quel point ce blocage te pèse au quotidien ?",
            isScale = true
        )
    )

    fun compute(answers: Map<String, String>): UserState {
        var logement = 40
        var revenus = 40
        var reseau = 50
        var capacite = 45

        when (answers["logement"]) {
            "parents" -> logement = 25
            "seul" -> logement = 70
            "colocation" -> logement = 55
        }

        when (answers["revenus"]) {
            "0-400" -> revenus = 15
            "400-800" -> revenus = 35
            "800-1300" -> revenus = 60
            "1300+" -> revenus = 80
        }

        when (answers["frein"]) {
            "peur", "charge" -> capacite = 30
            "reseau" -> reseau = 30
            "logement" -> logement = minOf(logement, 30)
            "revenus" -> revenus = minOf(revenus, 30)
        }

        val intensite = answers["intensite"]?.toIntOrNull() ?: 5
        capacite = maxOf(10, capacite - intensite * 3)

        val scores = Scores(
            logement = logement,
            revenus = revenus,
            reseau = reseau,
            capacite = capacite,
            global = (logement + revenus + reseau + capacite) / 4
        )

        val sorted = listOf(
            "Logement" to logement,
            "Revenus" to revenus,
            "Réseau utile" to reseau,
            "Capacité d'action" to capacite
        ).sortedBy { it.second }

        val freins = sorted.take(3).map { it.first }

        val actions = when (answers["frein"]) {
            "logement" -> listOf(
                "Regarde 3 colocations compatibles cette semaine",
                "Calcule ton budget logement réaliste max",
                "Contacte au moins 1 profil de cohabitation"
            )
            "revenus" -> listOf(
                "Accepte 1 micro-mission locale cette semaine",
                "Liste 3 compétences que tu peux monétiser",
                "Fixe un objectif de revenu complémentaire sur 30 jours"
            )
            "peur", "charge" -> listOf(
                "Fais une seule micro-action aujourd’hui (15 min max)",
                "Note ce qui s’est bien passé cette semaine",
                "Parle à 1 personne de ton objectif d’autonomie"
            )
            else -> listOf(
                "Rejoins un groupe local d’entraide",
                "Propose ton aide à quelqu’un cette semaine",
                "Identifie 2 personnes ressources près de toi"
            )
        }

        val traits = Traits(
            confiance = minOf(90, 20 + capacite / 2),
            stabilite = minOf(90, (logement + revenus) / 2),
            clarte = minOf(90, 30 + (10 - intensite) * 4),
            action = minOf(90, capacite),
            energie = minOf(90, 60 - intensite * 2)
        )

        return UserState(
            diagnosticCompleted = true,
            answers = answers.toMutableMap(),
            scores = scores,
            freins = freins,
            actions = actions,
            traits = traits
        )
    }
}
