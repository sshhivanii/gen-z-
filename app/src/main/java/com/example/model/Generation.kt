package com.example.model

import androidx.compose.ui.graphics.Color

data class Generation(
    val id: String,
    val name: String,
    val era: String,
    val description: String,
    val majorProblemTitle: String,
    val majorProblemDesc: String,
    val characteristics: List<String>,
    val slangList: List<SlangTerm>,
    val color: Color
)

data class SlangTerm(
    val term: String,
    val meaning: String,
    val example: String
)

object GenerationData {
    val generations = listOf(
        Generation(
            id = "alpha",
            name = "Gen Alpha",
            era = "2013 - Present",
            description = "The first generation born entirely in the 21st century. Growing up alongside artificial intelligence, smart tech, and streaming content from infancy.",
            majorProblemTitle = "Screen-Time & Digital Development",
            majorProblemDesc = "Often dubbed 'iPad Kids,' Gen Alpha's biggest struggle is hyper-exposure to rapid-fire short-form videos and digital algorithms, affecting attention spans, social development, and physical active play. Parental guidance on screen time vs real-world interaction is a critical contemporary issue.",
            characteristics = listOf(
                "AI-Native (voice assistants and chatbots as friends)",
                "Fluid digital play (gaming platforms like Roblox/Minecraft)",
                "Visual & video-first learners",
                "High cultural and geographical diversity"
            ),
            slangList = listOf(
                SlangTerm("Skibidi", "Cool, good, or bad depending on context (originally from meme culture)", "That's so skibidi!"),
                SlangTerm("Rizz", "Charisma or ability to attract someone", "He has infinite rizz."),
                SlangTerm("Sigma", "An independent, cool leader or lone wolf", "He's a true sigma male."),
                SlangTerm("Gyatt", "An exclamation of surprise or excitement", "Gyatt! Look at that!"),
                SlangTerm("Fanum Tax", "The act of stealing food from a friend", "Give me a fry, that's Fanum Tax!")
            ),
            color = Color(0xFFFF8A80) // Playful Red-Coral
        ),
        Generation(
            id = "z",
            name = "Gen Z",
            era = "1997 - 2012",
            description = "Digital natives who grew up during the rise of smartphones, social media, and global climate anxiety. Highly progressive, self-aware, and expressive.",
            majorProblemTitle = "Loneliness Epidemic & Mental Health",
            majorProblemDesc = "Gen Z reports the highest rates of anxiety, depression, and loneliness of any generation. Despite being hyper-connected online, they face high social isolation, the impact of cancel culture, a highly volatile job market, and overwhelming climate-related stress.",
            characteristics = listOf(
                "Mobile-first, heavily reliant on short-form communication (TikTok, Snapchat)",
                "Deep value placed on authenticity and social justice",
                "High mental-health awareness and destigmatization",
                "Meme-centric humor (often highly absurd or self-deprecating)"
            ),
            slangList = listOf(
                SlangTerm("No Cap", "No lie, completely serious, for real", "I actually finished the whole assignment, no cap."),
                SlangTerm("Cooked", "In trouble, ruined, or extremely tired", "I stayed up all night, I'm absolutely cooked."),
                SlangTerm("Bet", "Agreed, okay, or 'bring it on'", "A: Let's grab lunch. B: Bet, see you there!"),
                SlangTerm("Delulu", "Delusional, having unrealistic expectations (usually in a fun way)", "Being delulu is the only way to stay sane."),
                SlangTerm("Slay", "To do something exceptionally well or look amazing", "You slayed that presentation!")
            ),
            color = Color(0xFF80D8FF) // Neon Blue
        ),
        Generation(
            id = "millennial",
            name = "Millennials",
            era = "1981 - 1996",
            description = "The bridge generation who remember the analog world but fully adopted the digital revolution. Shaped by economic recessions, student debt, and the gig economy.",
            majorProblemTitle = "Financial Burnout & Delayed Milestones",
            majorProblemDesc = "Millennials face massive structural economic hurdles: soaring housing costs, high student debt, and multiple recessions. This has led to chronic workplace burnout and a delay of traditional life milestones like buying a home, marrying, or having children.",
            characteristics = listOf(
                "Tech-savvy adaptors (witnessed dial-up transition to high-speed internet)",
                "Strong preference for experiences and travel over physical possessions",
                "Value workspace flexibility, work-life integration, and purpose-driven work",
                "Cultured in early internet forums, texting, and professional social media"
            ),
            slangList = listOf(
                SlangTerm("Adulting", "Doing mundane but necessary grown-up tasks (chores, bills, insurance)", "I did my laundry and paid taxes today. Adulting is hard."),
                SlangTerm("Doggo / Pupper", "Affectionate slang for a dog", "My doggo is sleeping on my lap."),
                SlangTerm("Salty", "Bitter, annoyed, or holding a grudge", "She is still salty about losing the game."),
                SlangTerm("Guacamole is extra", "A humorous metaphor for financial awareness and treating oneself", "I know guacamole is extra, but I'm worth it."),
                SlangTerm("FOMO", "Fear Of Missing Out", "I went to the party just because of FOMO.")
            ),
            color = Color(0xFFB9F6CA) // Mint Green
        ),
        Generation(
            id = "x",
            name = "Gen X",
            era = "1965 - 1980",
            description = "The 'latchkey generation' who grew up with minimal adult supervision, fostering high independence, self-reliance, and a healthy skepticism toward institutions.",
            majorProblemTitle = "The Sandwich Generation Squeeze",
            majorProblemDesc = "Gen X is currently caught in the stressful 'sandwich' squeeze—simultaneously supporting their growing young-adult children and caring for aging Baby Boomer parents, while trying to secure their own retirement funds in a changing economy.",
            characteristics = listOf(
                "Extremely independent and self-reliant pragmatists",
                "Successfully bridged the analog-to-digital gap professionally",
                "Inventor of the modern 'work-life balance' concept",
                "Grown up on MTV, grunge rock, and classic physical arcades"
            ),
            slangList = listOf(
                SlangTerm("Whatever", "An expression of dismissive indifference or cool sarcasm", "You don't like my music? Whatever."),
                SlangTerm("Radical", "Awesome, cool, or revolutionary", "That skateboard trick was totally radical!"),
                SlangTerm("Take a chill pill", "Calm down, don't worry about it", "You are stressing too much, take a chill pill."),
                SlangTerm("Gnarly", "Extreme, challenging, or awesome (from surf/skate culture)", "The traffic was pretty gnarly today."),
                SlangTerm("As if", "I don't believe you, or no way", "You think you can beat me? As if!")
            ),
            color = Color(0xFFFFD180) // Warm Tangerine
        ),
        Generation(
            id = "boomer",
            name = "Baby Boomers",
            era = "1946 - 1964",
            description = "Born during the post-WWII baby boom, they witnessed tremendous economic growth, civil rights movements, and monumental social shifts.",
            majorProblemTitle = "Digital Exclusion & Healthcare Transitions",
            majorProblemDesc = "As society goes 100% digital, Baby Boomers face digital exclusion and vulnerability to online scams, alongside managing aging health concerns, navigating retirement, and trying to stay connected with younger generations who communicate differently.",
            characteristics = listOf(
                "Value physical presence, phone calls, and structured face-to-face contact",
                "Strong work ethic centered around company loyalty and career longevity",
                "High trust in traditional institutions, newspapers, and cable TV",
                "Shaped by the space race, cold war, and traditional suburban lifestyle"
            ),
            slangList = listOf(
                SlangTerm("Cool bean", "A friendly way of saying okay, cool, or fine", "I'll meet you at 5. Cool bean!"),
                SlangTerm("Groovy", "Excellent, fashionable, or exciting", "That record player is groovy."),
                SlangTerm("Dig it", "To understand, appreciate, or like something", "I really dig your new house layout."),
                SlangTerm("Back in my day", "A preface to explaining how things were simpler or tougher in the past", "Back in my day, we walked to school in the snow."),
                SlangTerm("Right on", "Exactly, correct, or in full agreement", "You support that policy? Right on!")
            ),
            color = Color(0xFFEA80FC) // Classic Lavender-Orchid
        )
    )
}
