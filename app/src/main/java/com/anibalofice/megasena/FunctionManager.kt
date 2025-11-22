package com.anibalofice.megasena

import java.util.Random

class FunctionManager {
    fun validateInput(inputFormated: String): String{
        var filterCharacter = inputFormated.filter { characterInput ->
            characterInput  in "0123456789"
        }
        return  filterCharacter
    }

    fun validateTextField(text:String): Boolean{
        if(text.isEmpty()){
            return false
        }
        val qtd = text.toInt()
        if (qtd<6 || qtd> 15){
            return false
        }
        return true
    }

    fun numberGenerator( qtd:Int): String{
        val numbers = mutableSetOf<Int>()

        while (true){
            val n = Random().nextInt(60)
            numbers.add(n+1)

            if (numbers.size == qtd){
                break
            }
        }

        return numbers.joinToString(" ")
    }
}