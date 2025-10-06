package com.example

import io.micronaut.context.annotation.Context
import io.micronaut.validation.validator.DefaultValidatorConfiguration
import jakarta.annotation.PostConstruct
import org.openapitools.jackson.nullable.JsonNullableJakartaValueExtractor

@Context
@Suppress("unused")
class JsonNullableValueExtractorRegistrar(private val config: DefaultValidatorConfiguration) {
    @PostConstruct
    fun registerJsonNullableValueExtractor() {
        config.addValueExtractor(JsonNullableJakartaValueExtractor())
    }
}
