package uk.gov.justice.digital.hmpps.katas.components

import io.swagger.v3.oas.annotations.Operation
import org.springframework.stereotype.Component
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController


@RestController
class MessageController {
  @Operation(
    summary = "Public endpoint",
    security = []
  )
  @GetMapping("/test")
  fun index(@RequestParam("name") name: String) = "Hello, $name!"
}