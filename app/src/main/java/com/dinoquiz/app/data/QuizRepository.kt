package com.dinoquiz.app.data

import com.dinoquiz.app.data.model.Question

/**
 * Repositorio que provee las preguntas del quiz de dinosaurios.
 * Las preguntas se mezclan aleatoriamente en cada partida.
 */
object QuizRepository {

    fun getQuestions(): List<Question> = questions.shuffled()

    private val questions = listOf(
        Question(
            id = 1,
            text = "¿Cuál fue el dinosaurio carnívoro más grande que existió?",
            options = listOf(
                "Velociraptor",
                "Spinosaurus",
                "Tyrannosaurus Rex",
                "Allosaurus"
            ),
            correctAnswerIndex = 1,
            explanation = "El Spinosaurus, con hasta 15 metros de largo, es considerado el carnívoro terrestre más grande.",
            imageEmoji = "🦖"
        ),
        Question(
            id = 2,
            text = "¿En qué período vivió el Tyrannosaurus Rex?",
            options = listOf(
                "Triásico",
                "Jurásico",
                "Cretácico",
                "Pérmico"
            ),
            correctAnswerIndex = 2,
            explanation = "El T-Rex vivió durante el período Cretácico tardío, hace unos 68-66 millones de años.",
            imageEmoji = "🦖"
        ),
        Question(
            id = 3,
            text = "¿Qué dinosaurio tenía tres cuernos en su cabeza?",
            options = listOf(
                "Stegosaurus",
                "Triceratops",
                "Ankylosaurus",
                "Pachycephalosaurus"
            ),
            correctAnswerIndex = 1,
            explanation = "El Triceratops tenía dos cuernos grandes sobre los ojos y uno más pequeño en el hocico.",
            imageEmoji = "🦕"
        ),
        Question(
            id = 4,
            text = "¿Cuál era el dinosaurio más largo conocido?",
            options = listOf(
                "Brachiosaurus",
                "Diplodocus",
                "Argentinosaurus",
                "Apatosaurus"
            ),
            correctAnswerIndex = 2,
            explanation = "El Argentinosaurus podía medir hasta 40 metros de largo y pesar 80 toneladas.",
            imageEmoji = "🦕"
        ),
        Question(
            id = 5,
            text = "¿Qué significa la palabra 'dinosaurio'?",
            options = listOf(
                "Reptil antiguo",
                "Lagarto terrible",
                "Animal gigante",
                "Bestia primitiva"
            ),
            correctAnswerIndex = 1,
            explanation = "Dinosaurio proviene del griego 'deinos' (terrible) y 'sauros' (lagarto).",
            imageEmoji = "📖"
        ),
        Question(
            id = 6,
            text = "¿Qué dinosaurio podía volar?",
            options = listOf(
                "Pteranodon",
                "Ninguno, los pterosaurios no eran dinosaurios",
                "Archaeopteryx",
                "Microraptor"
            ),
            correctAnswerIndex = 1,
            explanation = "Los pterosaurios como el Pteranodon no eran técnicamente dinosaurios, sino reptiles voladores.",
            imageEmoji = "🪽"
        ),
        Question(
            id = 7,
            text = "¿Qué dinosaurio tenía placas óseas en su espalda?",
            options = listOf(
                "Triceratops",
                "Ankylosaurus",
                "Stegosaurus",
                "Parasaurolophus"
            ),
            correctAnswerIndex = 2,
            explanation = "El Stegosaurus tenía dos filas de placas óseas a lo largo de su espalda y púas en la cola.",
            imageEmoji = "🦕"
        ),
        Question(
            id = 8,
            text = "¿Hace cuántos millones de años se extinguieron los dinosaurios?",
            options = listOf(
                "50 millones",
                "66 millones",
                "100 millones",
                "150 millones"
            ),
            correctAnswerIndex = 1,
            explanation = "Los dinosaurios se extinguieron hace aproximadamente 66 millones de años por un impacto de asteroide.",
            imageEmoji = "☄️"
        ),
        Question(
            id = 9,
            text = "¿Cuál de estos dinosaurios era herbívoro?",
            options = listOf(
                "Velociraptor",
                "Tyrannosaurus Rex",
                "Parasaurolophus",
                "Carnotaurus"
            ),
            correctAnswerIndex = 2,
            explanation = "El Parasaurolophus era un hadrosáurido herbívoro conocido por su cresta tubular.",
            imageEmoji = "🌿"
        ),
        Question(
            id = 10,
            text = "¿Qué característica especial tenía el Velociraptor?",
            options = listOf(
                "Podía escupir veneno",
                "Tenía una garra retráctil en cada pie",
                "Podía cambiar de color",
                "Tenía alas funcionales"
            ),
            correctAnswerIndex = 1,
            explanation = "El Velociraptor tenía una garra retráctil en forma de hoz en el segundo dedo de cada pie.",
            imageEmoji = "🦖"
        ),
        Question(
            id = 11,
            text = "¿En qué actual continente se encontraron fósiles de Giganotosaurus?",
            options = listOf(
                "África",
                "Asia",
                "América del Sur",
                "América del Norte"
            ),
            correctAnswerIndex = 2,
            explanation = "El Giganotosaurus fue descubierto en Argentina, América del Sur.",
            imageEmoji = "🗺️"
        ),
        Question(
            id = 12,
            text = "¿Qué dinosaurio tenía el cráneo más grueso?",
            options = listOf(
                "Triceratops",
                "Pachycephalosaurus",
                "Ankylosaurus",
                "Stegosaurus"
            ),
            correctAnswerIndex = 1,
            explanation = "El Pachycephalosaurus tenía un cráneo de hasta 25 cm de grosor, posiblemente usado para combate.",
            imageEmoji = "💀"
        ),
        Question(
            id = 13,
            text = "¿Cuál era la dieta del Brachiosaurus?",
            options = listOf(
                "Carnívoro",
                "Omnívoro",
                "Herbívoro",
                "Insectívoro"
            ),
            correctAnswerIndex = 2,
            explanation = "El Brachiosaurus era herbívoro y usaba su largo cuello para alcanzar las copas de los árboles.",
            imageEmoji = "🌳"
        ),
        Question(
            id = 14,
            text = "¿Qué evento causó la extinción masiva de los dinosaurios?",
            options = listOf(
                "Una era de hielo",
                "Erupciones volcánicas solamente",
                "Impacto de un asteroide",
                "Una pandemia global"
            ),
            correctAnswerIndex = 2,
            explanation = "Un asteroide de ~10 km impactó en Chicxulub, México, causando la extinción masiva del Cretácico.",
            imageEmoji = "☄️"
        ),
        Question(
            id = 15,
            text = "¿Cuántas patas tenía el Tyrannosaurus Rex?",
            options = listOf(
                "Cuatro patas grandes",
                "Dos patas grandes y dos brazos pequeños",
                "Seis patas",
                "Dos patas grandes sin brazos"
            ),
            correctAnswerIndex = 1,
            explanation = "El T-Rex caminaba en dos patas poderosas y tenía dos brazos pequeños con dos dedos cada uno.",
            imageEmoji = "🦖"
        )
    )
}
