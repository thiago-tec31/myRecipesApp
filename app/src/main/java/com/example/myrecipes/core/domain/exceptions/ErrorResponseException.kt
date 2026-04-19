package com.example.myrecipes.core.domain.exceptions

import com.example.myrecipes.core.data.remote.responses.http.ErrorResponse

class ErrorResponseException(val error: ErrorResponse) : RuntimeException()