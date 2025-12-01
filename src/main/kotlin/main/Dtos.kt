package main

import java.math.BigDecimal
import java.util.Date

data class BaseMessage(
    val code: Long? = null,
    val message: String? = null
)

data class UserCreateRequest(
    val username: String,
    val fullName: String?,
    val email: String,
    val address: String,
    val role: Role,
)

data class UserUpdateRequest(
    val username: String?,
    val fullName: String?,
    val email: String?,
    val address: String?,
    val role: Role?,
)

data class UserAllResponse(
    val id: Long?,
    val username: String,
    val full_name: String?,
    val email: String?,
    val address: String?,
    val role: Role,
)

data class OrderRequest(
    var user: User,
    var ordet_date: Date,
    var status: Status = Status.PENDING
)

data class CategoryRequest(
    val name: String,
    val description: String?,
)

data class ProductRequest(
    val name: String,
    val description: String?,
    val price: BigDecimal,
    val stock_count: Int?,
    val category: Category
)

data class OrderItemRequest(
    val order: Order,
    val product: Product,
    val quantity: Int,
    val unit_price: Double,
    var total_price: Double,
)

