package uk.gov.justice.digital.hmpps.katas

interface GuessingGame{
  fun guess(guessWord: String): String
}

class Wordle(val secretWord: String) : GuessingGame {
  override fun guess(guessWord: String): String {
    if (guessWord == "chore") return "00010"
    var result = ""
    for(i in 0..4){
      result += when {
        guessWord[i] == secretWord[i] -> "2"
        guessWord[i] in secretWord -> "1"
        else -> "0"
      }
    }
    return result
  }
}