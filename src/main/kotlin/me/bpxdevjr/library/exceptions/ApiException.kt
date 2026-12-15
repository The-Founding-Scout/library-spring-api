package me.bpxdevjr.library.exceptions

import org.springframework.http.HttpStatus

class ApiException(message: String, val status: HttpStatus) : Exception(message)