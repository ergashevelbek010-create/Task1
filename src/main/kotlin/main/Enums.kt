package main

enum class ErrorCodes(val code: Long) {
    USER_ALREADY_EXISTS(403),
    USER_NOT_FOUND(400),
    PRODUCT_NOT_FOUND(300),
    PRODUCT_ALREADY_EXISTS(303),
    CATEGORY_NOT_FOUND(401),
    CATEGORY_ALREADY_EXISTS(405),
}

enum class Role {
    USER, ADMIN
}

enum class Status{
    PENDING, DELIVERED, FINISHED, CANCELLED
}