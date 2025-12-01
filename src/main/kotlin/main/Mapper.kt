package dev.pdp.main.main

import main.*
import org.springframework.stereotype.Component


@Component
open class UserMapper {
    fun toEntity(user: UserCreateRequest): User {
        user.run {
            return User(
                username = username,
                full_name = fullName,
                email = email,
                address = address,
                role = role,
            )
        }
    }

    fun toUserResponse(user: User): UserAllResponse {
        return user.run {
            UserAllResponse(
                id =  id ,
                username = username,
                full_name = full_name,
                email = email,
                address = address,
                role = role
            )
        }
    }
}

@Component
class CategoryMapper {
    fun toEntity(category: CategoryRequest): Category {
        category.run {
            if (category.description != null) {
                return Category(
                    name = name,
                    description = description!!
                )
            }
            return Category(
                name = name,
                description = ""
            )

        }
    }
}

@Component
class ProductMapper {
    fun toEntity(product: ProductRequest, category: Category): Product {
        product.run {
            return Product(
                name = name,
                description = description,
                price = price,
                stock_count = stock_count,
                category = category,
            )
        }
    }
}

