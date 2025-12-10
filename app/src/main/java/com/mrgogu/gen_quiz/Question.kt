package com.mrgogu.gen_quiz

data class Question(
    val id : Int,
    val question : String,
    val image: Int,// Int bcz the location of image is of number format
    val optionOne : String,
    val optionTwo : String,
    val optionThree : String,
    val optionFour : String,
    val correctAnswer : Int
)
