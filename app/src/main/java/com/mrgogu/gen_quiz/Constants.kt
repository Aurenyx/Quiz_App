package com.mrgogu.gen_quiz

import androidx.annotation.StyleRes

object Constants {
    const val USER_NAME : String = "user_name"
    const val TOTAL_QUESTIONS: String = "total_questions"
    const val CORRECT_ANSWERS: String = "correct_answers"

    fun getQuestions(): ArrayList<Question>{

        val questionList = ArrayList<Question>()

        val q1 = Question(
            1, "Guess the Country!" , R.drawable.afghanistan, "Tajikistan" , "Afghanistan", "Bulgaria" , "Hungary", 2)
        val q2 = Question(
            2, "Guess the Country!" , R.drawable.france, "France" , "Netherlands", "Romania" , "Luxembourg", 1)
        val q3 = Question(
            3, "Guess the Country!" , R.drawable.greece, "Ukraine" , "Greece", "United States" , "Saint Lucia", 2)
        val q4 = Question(
            4, "Guess the Country!" , R.drawable.colombia, "Venezuela" , "Ecuador", "Colombia" , "Hungary", 3)
        val q5 = Question(
            5, "Guess the Country!" , R.drawable.egypt, "Egypt" , "Iraq", "Yemen" , "Sudan", 1)
        val q6 = Question(
            6, "Guess the Country!" , R.drawable.syria, "Uruguay" , "Cuba", "Iraq" , "Syria", 4)
        val q7 = Question(
            7, "Guess the Country!" , R.drawable.vietnam, "European Union" , "China", "Vietnam" , "Scotland", 3)
        val q8 = Question(
            8, "Guess the Country!" , R.drawable.canada, "Peru" , "Indonesia", "Monaco" , "Canada", 4)
        val q9 = Question(
            1, "Guess the Country!" , R.drawable.palestine, "Palestine" , "United Arab Emirates", "Jordan" , "Sudan", 1)

        questionList.add(q1)
        questionList.add(q2)
        questionList.add(q3)
        questionList.add(q4)
        questionList.add(q5)
        questionList.add(q6)
        questionList.add(q7)
        questionList.add(q8)
        questionList.add(q9)

        return questionList

    }
}