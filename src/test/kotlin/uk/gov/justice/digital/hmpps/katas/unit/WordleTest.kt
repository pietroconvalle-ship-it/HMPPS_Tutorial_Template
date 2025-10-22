package uk.gov.justice.digital.hmpps.katas.unit

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import uk.gov.justice.digital.hmpps.katas.Wordle

class WordleTest {
  @Test
  fun `No letters match`(){
    val wordle = Wordle("ropes")
    val result = wordle.guess("child")
    assertEquals(result, "00000")
  }

  @Test
  fun `Characters match in correct positions`(){
    var wordle = Wordle("alert")
    var result = wordle.guess("alkrm")
    assertEquals(result, "22020")

    wordle = Wordle("stale")
    result = wordle.guess("stark")
    assertEquals(result, "22200")
  }

  @Test
  fun `Guess is correct if all characters match`() {
    var wordle = Wordle("alert")
    var result = wordle.guess("alert")
    assertEquals(result, "22222")
  }

  @Test
  fun `Characters in wrong position`() {
    var wordle = Wordle("stair")
    var result = wordle.guess("chore")
    assertEquals(result, "00010")

    wordle = Wordle("stage")
    result = wordle.guess("cakes")
    assertEquals(result, "01011")
  }
}