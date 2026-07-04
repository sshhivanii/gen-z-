package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api.GeminiClient
import com.example.model.Generation
import com.example.model.GenerationData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class QuizQuestion(
    val id: Int,
    val text: String,
    val options: List<QuizOption>
)

data class QuizOption(
    val text: String,
    val scores: Map<String, Int> // maps generation id (boomer, x, millennial, z, alpha) to points
)

class GenerationViewModel : ViewModel() {

    // --- Tab Selection ---
    private val _currentTab = MutableStateFlow(0)
    val currentTab: StateFlow<Int> = _currentTab.asStateFlow()

    fun selectTab(tabIndex: Int) {
        _currentTab.value = tabIndex
    }

    // --- Overview Screen State ---
    private val _selectedGeneration = MutableStateFlow<Generation>(GenerationData.generations[1]) // Default to Gen Z
    val selectedGeneration: StateFlow<Generation> = _selectedGeneration.asStateFlow()

    fun selectGeneration(generation: Generation) {
        _selectedGeneration.value = generation
    }

    // --- Translator Screen State ---
    private val _translatorInput = MutableStateFlow("")
    val translatorInput: StateFlow<String> = _translatorInput.asStateFlow()

    private val _translatorSourceGen = MutableStateFlow("Standard English")
    val translatorSourceGen: StateFlow<String> = _translatorSourceGen.asStateFlow()

    private val _translatorTargetGen = MutableStateFlow("Gen Z")
    val translatorTargetGen: StateFlow<String> = _translatorTargetGen.asStateFlow()

    private val _translatedResult = MutableStateFlow("")
    val translatedResult: StateFlow<String> = _translatedResult.asStateFlow()

    private val _isTranslating = MutableStateFlow(false)
    val isTranslating: StateFlow<Boolean> = _isTranslating.asStateFlow()

    fun updateTranslatorInput(input: String) {
        _translatorInput.value = input
    }

    fun setTranslatorSource(genName: String) {
        _translatorSourceGen.value = genName
    }

    fun setTranslatorTarget(genName: String) {
        _translatorTargetGen.value = genName
    }

    fun swapTranslatorGenders() {
        val temp = _translatorSourceGen.value
        _translatorSourceGen.value = _translatorTargetGen.value
        _translatorTargetGen.value = temp
    }

    fun translateText() {
        val input = _translatorInput.value.trim()
        if (input.isEmpty()) return

        _isTranslating.value = true
        _translatedResult.value = ""

        viewModelScope.launch {
            val systemInstruction = """
                You are a master of human languages and generational dialects. Your task is to translate the user's input from the source generation's dialect to the target generation's dialect.
                Keep the core message and emotional undertone exactly the same, but translate all slang, idioms, tone, capitalization, and sentence structures to perfectly match the target generation's everyday vernacular.
                
                For example:
                - Gen Alpha: heavy use of skibidi, rizz, gyatt, sigma, fanum tax, ipad kids terms, playful, dramatic.
                - Gen Z: lowercase, casual, slang like cooked, no cap, fr fr, bet, slay, delulu, aesthetic emojis.
                - Millennials: enthusiastic punctuation, terms like adulting, doggo, salty, FOMO, structured early internet vibe.
                - Gen X: cool indifference, sarcastic/pragmatic tone, phrases like whatever, chill pill, radical, gnarly.
                - Baby Boomers: formal capitalization, polite standard English, friendly sign-offs, retro slang like cool bean, groovy, dig it.
                
                Output ONLY the direct translated text. Do not write introductory sentences, metadata, quote marks, or explanations.
            """.trimIndent()

            val prompt = """
                Translate the following text:
                Source Generation/Dialect: ${_translatorSourceGen.value}
                Target Generation/Dialect: ${_translatorTargetGen.value}
                Text to translate: "$input"
            """.trimIndent()

            val response = GeminiClient.generateResponse(prompt, systemInstruction)
            _translatedResult.value = response
            _isTranslating.value = false
        }
    }

    // --- AI Advisor Screen State ---
    private val _advisorSourceGen = MutableStateFlow("Millennials")
    val advisorSourceGen: StateFlow<String> = _advisorSourceGen.asStateFlow()

    private val _advisorTargetGen = MutableStateFlow("Baby Boomers")
    val advisorTargetGen: StateFlow<String> = _advisorTargetGen.asStateFlow()

    private val _advisorScenario = MutableStateFlow("")
    val advisorScenario: StateFlow<String> = _advisorScenario.asStateFlow()

    private val _adviceResult = MutableStateFlow("")
    val adviceResult: StateFlow<String> = _adviceResult.asStateFlow()

    private val _isGeneratingAdvice = MutableStateFlow(false)
    val isGeneratingAdvice: StateFlow<Boolean> = _isGeneratingAdvice.asStateFlow()

    fun setAdvisorSource(genName: String) {
        _advisorSourceGen.value = genName
    }

    fun setAdvisorTarget(genName: String) {
        _advisorTargetGen.value = genName
    }

    fun updateAdvisorScenario(scenario: String) {
        _advisorScenario.value = scenario
    }

    fun generateAdvice() {
        val scenario = _advisorScenario.value.trim()
        if (scenario.isEmpty()) return

        _isGeneratingAdvice.value = true
        _adviceResult.value = ""

        viewModelScope.launch {
            val systemInstruction = """
                You are an expert sociologist and empathetic counselor specialized in bridging generational gaps (Baby Boomers, Gen X, Millennials, Gen Z, and Gen Alpha).
                Your task is to provide practical, action-oriented, and highly specific communication advice for a given scenario.
                Keep the tone warm, insightful, constructive, and highly readable.
            """.trimIndent()

            val prompt = """
                I want communication advice for a generational gap situation:
                Sender's Generation: ${_advisorSourceGen.value}
                Receiver's Generation: ${_advisorTargetGen.value}
                Scenario/Goal: "$scenario"
                
                Please structure your response with:
                1. A brief analysis (1-2 sentences) of the conflict in communication styles or values between these two specific generations in this context.
                2. Three concrete, bulleted tips on how the sender can adapt their tone, platform choice (e.g. text vs email vs face-to-face), or wording to get the best response and avoid misunderstandings.
                3. A short example of what to say or write.
            """.trimIndent()

            val response = GeminiClient.generateResponse(prompt, systemInstruction)
            _adviceResult.value = response
            _isGeneratingAdvice.value = false
        }
    }

    // --- Mindset Quiz State ---
    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _selectedAnswers = MutableStateFlow<Map<Int, Int>>(emptyMap()) // Question ID -> Selected Option Index
    val selectedAnswers: StateFlow<Map<Int, Int>> = _selectedAnswers.asStateFlow()

    private val _isQuizCompleted = MutableStateFlow(false)
    val isQuizCompleted: StateFlow<Boolean> = _isQuizCompleted.asStateFlow()

    private val _quizScores = MutableStateFlow<Map<String, Double>>(emptyMap()) // Gen ID -> Percentage
    val quizScores: StateFlow<Map<String, Double>> = _quizScores.asStateFlow()

    val quizQuestions = listOf(
        QuizQuestion(
            id = 1,
            text = "When you encounter a new app, device, or online trend, you...",
            options = listOf(
                QuizOption("Ignore it completely, or wait and ask someone else to figure it out.", mapOf("boomer" to 10, "x" to 5)),
                QuizOption("Read up on it, try it out when stable, but set firm boundaries to keep my offline life.", mapOf("x" to 10, "millennial" to 5)),
                QuizOption("Adapt quickly, learn how to use it, but occasionally feel overwhelmed by digital noise.", mapOf("millennial" to 10, "z" to 5)),
                QuizOption("Download it instantly, use it natively, and integrate it into my daily communication.", mapOf("z" to 10, "alpha" to 10))
            )
        ),
        QuizQuestion(
            id = 2,
            text = "Your preferred way to communicate an important decision is...",
            options = listOf(
                QuizOption("A formal phone call or a structured face-to-face meet-up.", mapOf("boomer" to 10, "x" to 5)),
                QuizOption("A structured, well-thought-out email with clear details.", mapOf("x" to 10, "millennial" to 5)),
                QuizOption("A quick text message, a voice note, or an instant message thread.", mapOf("millennial" to 10, "z" to 5)),
                QuizOption("A video clip, custom meme, or a post inside a game server.", mapOf("z" to 5, "alpha" to 10))
            )
        ),
        QuizQuestion(
            id = 3,
            text = "When thinking about a career and workplace culture, you prioritize...",
            options = listOf(
                QuizOption("Company loyalty, professional tenure, and reliable corporate structure.", mapOf("boomer" to 10, "x" to 3)),
                QuizOption("Work-life boundaries, financial independence, and self-reliance.", mapOf("x" to 10, "millennial" to 5)),
                QuizOption("Hybrid flexibility, personal purpose, and constructive feedback.", mapOf("millennial" to 10, "z" to 5)),
                QuizOption("Total freelance autonomy, creative monetization of hobbies, or digital entrepreneurship.", mapOf("z" to 10, "alpha" to 5))
            )
        ),
        QuizQuestion(
            id = 4,
            text = "How do you feel about social media and sharing your life online?",
            options = listOf(
                QuizOption("I rarely use it, or view it as a distraction and a privacy risk.", mapOf("boomer" to 10, "x" to 5)),
                QuizOption("I check it to keep up with friends/family, but rarely post personal details.", mapOf("x" to 10, "millennial" to 5)),
                QuizOption("I post curated highlights of trips, family, and professional achievements.", mapOf("millennial" to 10, "z" to 3)),
                QuizOption("I share uncurated, highly authentic snippets, memes, and daily thoughts.", mapOf("z" to 10, "alpha" to 8))
            )
        ),
        QuizQuestion(
            id = 5,
            text = "If you hear words like 'Rizz', 'Sigma', or 'Skibidi', you...",
            options = listOf(
                QuizOption("Are completely baffled and feel slightly annoyed by it.", mapOf("boomer" to 10, "x" to 8)),
                QuizOption("Recognize it as modern slang, but find it rather silly or cringeworthy.", mapOf("millennial" to 10, "x" to 5)),
                QuizOption("Understand the meaning and might use it jokingly or ironically.", mapOf("z" to 10, "millennial" to 5)),
                QuizOption("Naturally include it in casual conversations; it is just part of my vocabulary.", mapOf("alpha" to 10, "z" to 5))
            )
        )
    )

    fun answerQuestion(questionId: Int, optionIndex: Int) {
        val updated = _selectedAnswers.value.toMutableMap()
        updated[questionId] = optionIndex
        _selectedAnswers.value = updated
    }

    fun nextQuestion() {
        if (_currentQuestionIndex.value < quizQuestions.size - 1) {
            _currentQuestionIndex.value += 1
        } else {
            calculateQuizResults()
        }
    }

    fun previousQuestion() {
        if (_currentQuestionIndex.value > 0) {
            _currentQuestionIndex.value -= 1
        }
    }

    private fun calculateQuizResults() {
        val totalPointsByGen = mutableMapOf(
            "alpha" to 0,
            "z" to 0,
            "millennial" to 0,
            "x" to 0,
            "boomer" to 0
        )

        for (question in quizQuestions) {
            val selectedOptionIndex = _selectedAnswers.value[question.id] ?: continue
            val option = question.options[selectedOptionIndex]
            for ((gen, pts) in option.scores) {
                totalPointsByGen[gen] = (totalPointsByGen[gen] ?: 0) + pts
            }
        }

        val overallSum = totalPointsByGen.values.sum().toDouble()
        val percentages = if (overallSum > 0) {
            totalPointsByGen.mapValues { (_, score) ->
                (score.toDouble() / overallSum) * 100.0
            }
        } else {
            totalPointsByGen.mapValues { 0.0 }
        }

        _quizScores.value = percentages
        _isQuizCompleted.value = true
    }

    fun restartQuiz() {
        _selectedAnswers.value = emptyMap()
        _currentQuestionIndex.value = 0
        _isQuizCompleted.value = false
        _quizScores.value = emptyMap()
    }
}
