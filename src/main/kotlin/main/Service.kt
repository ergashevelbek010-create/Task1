package main

import dev.pdp.main.main.UserMapper
import dev.pdp.main.main.UserRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service


interface UserService {
    fun create(body: UserCreateRequest)
    fun getAll(): List<UserAllResponse>
    fun getAllPaginated(pageable: Pageable): Page<UserAllResponse>
    fun getOne(id: Long): User
    fun update(id: Long, body: UserUpdateRequest)
    fun delete(id: Long)
}

@Service
class UserServiceImpl(
    private val userRepository: UserRepository,
    private val userMapper: UserMapper
) : UserService {
    override fun create(body: UserCreateRequest) {
        body.run {
            userRepository.findByUsername(username)?.let {
                throw UserNameAlreadyExistsException()
            } ?: run {
                userRepository.save(userMapper.toEntity(body))
            }
        }
    }

    override fun getAll(): List<UserAllResponse> {
        TODO("Not yet implemented")
    }

    override fun getAllPaginated(pageable: Pageable): Page<UserAllResponse> {
        TODO("Not yet implemented")
    }

    override fun getOne(id: Long): User {
        TODO("Not yet implemented")
    }

    override fun update(id: Long, body: UserUpdateRequest) {
        TODO("Not yet implemented")
    }

    override fun delete(id: Long) {
        TODO("Not yet implemented")
    }
}

