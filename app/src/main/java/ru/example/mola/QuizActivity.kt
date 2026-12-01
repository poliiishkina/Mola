package ru.example.mola

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

data class CoffeeQuestion(
    val questionText: String,
    val options: List<String>,
    val correctIndex: Int
)

class QuizActivity : AppCompatActivity() {

    private val questions = listOf(
        CoffeeQuestion(
            questionText = "Что взбивается вместе с эспрессо при приготовлении классического Рафа в «Мола Мола»?",
            options = listOf(
                "Сливки и ванильный сахар",
                "Тоник и лёд",
                "Апельсиновый сок",
                "Взбитые белки"
            ),
            correctIndex = 0
        ),
        CoffeeQuestion(
            questionText = "Какой сок сочетают с эспрессо в кофейном бамбле?",
            options = listOf(
                "Яблочный",
                "Апельсиновый",
                "Вишнёвый",
                "Гранатовый"
            ),
            correctIndex = 1
        ),
        CoffeeQuestion(
            questionText = "Из чего состоит классический Флэт Уайт?",
            options = listOf(
                "Эспрессо и горячая вода",
                "Двойной эспрессо и тонкий слой молочной пены",
                "Холодный кофе и сливки",
                "Эспрессо и сгущённое молоко"
            ),
            correctIndex = 1
        ),
        CoffeeQuestion(
            questionText = "Что добавляют в Моккачино, чтобы получить шоколадный вкус?",
            options = listOf(
                "Шоколадный сироп или какао",
                "Мятный сироп",
                "Карамельный соус",
                "Корицу и кардамон"
            ),
            correctIndex = 0
        ),
        CoffeeQuestion(
            questionText = "Какие два главных ингредиента у напитка Эспрессо-тоник?",
            options = listOf(
                "Эспрессо и молоко",
                "Американо и сливки",
                "Эспрессо и тоник",
                "Матча и эспрессо"
            ),
            correctIndex = 2
        )
    )

    private var currentIndex = 0
    private var score = 0

    private lateinit var tvQuestionProgress: TextView
    private lateinit var tvQuestion: TextView
    private lateinit var answerButtons: List<Button>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        tvQuestionProgress = findViewById(R.id.tvQuestionProgress)
        tvQuestion = findViewById(R.id.tvQuestion)
        answerButtons = listOf(
            findViewById(R.id.btnAnswer1),
            findViewById(R.id.btnAnswer2),
            findViewById(R.id.btnAnswer3),
            findViewById(R.id.btnAnswer4)
        )

        showQuestion()

        answerButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                handleAnswer(index)
            }
        }
    }

    private fun showQuestion() {
        val item = questions[currentIndex]
        tvQuestionProgress.text = "Вопрос ${currentIndex + 1} из ${questions.size}"
        tvQuestion.text = item.questionText
        answerButtons.forEachIndexed { index, button ->
            button.text = item.options[index]
        }
    }

    private fun handleAnswer(selectedIndex: Int) {
        val currentQuestion = questions[currentIndex]
        if (selectedIndex == currentQuestion.correctIndex) {
            score++
            Toast.makeText(this, "Верно!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Неверно", Toast.LENGTH_SHORT).show()
        }

        currentIndex++
        if (currentIndex < questions.size) {
            showQuestion()
        } else {
            Toast.makeText(
                this,
                "Викторина завершена! Счёт: $score из ${questions.size}",
                Toast.LENGTH_LONG
            ).show()
            finish()
        }
    }
}