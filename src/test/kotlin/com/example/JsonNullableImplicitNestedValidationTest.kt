package com.example

import io.micronaut.core.annotation.Introspected
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Inject
import jakarta.validation.Valid
import jakarta.validation.Validator
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.openapitools.jackson.nullable.JsonNullable

data class TestData(
    @field:NotBlank
    val testString: String
)


@MicronautTest
class JsonNullableImplicitNestedValidationTest {

    @Introspected
    data class TestContainer(
        @get:Valid
        @get:Size(min = 1)
        val data: JsonNullable<List<TestData>> = JsonNullable.undefined()
    )

    @Inject
    lateinit var validator: Validator

    @Nested
    inner class SizeAnnotationTests {

        @Test
        fun `empty list should violate size constraint`() {
            val container = TestContainer(data = JsonNullable.of(emptyList()))
            val violations = validator.validate(container)
            assertEquals(1, violations.size)
        }

        @Test
        fun `non-empty list should be valid`() {
            val container = TestContainer(data = JsonNullable.of(listOf(TestData("valid"))))
            val violations = validator.validate(container)
            assertTrue(violations.isEmpty())
        }
    }

    @Nested
    inner class NestedObjectValidationTests {

        @Test
        fun `nested object with blank string should fail`() {
            val container = TestContainer(data = JsonNullable.of(listOf(TestData(""))))
            val violations = validator.validate(container)
            assertEquals(1, violations.size)
            assertTrue(violations.any { it.propertyPath.toString().contains("testString") })
        }
    }
}
