package dev.pdp.main.main

import main.BaseEntity
import jakarta.persistence.EntityManager
import jakarta.transaction.Transactional
import main.Category
import main.Product
import main.User
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.domain.Specification
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.jpa.repository.Query
import org.springframework.data.jpa.repository.support.JpaEntityInformation
import org.springframework.data.jpa.repository.support.SimpleJpaRepository
import org.springframework.data.repository.NoRepositoryBean
import org.springframework.data.repository.findByIdOrNull
//@NoRepositoryBean
//interface BaseRepository<T : BaseEntity> : JpaRepository<T, Long>, JpaSpecificationExecutor<T> {
//    fun findByIdAndDeletedFalse(id: Long): T?
//    fun trash(id: Long): T?
//    fun trashList(ids: List<Long>): List<T?>
//    fun findAllNotDeleted(): List<T>
//    fun findAllNotDeletedForPageable(pageable: Pageable): Page<T>
//    fun saveAndRefresh(t: T): T
//}
//
//class BaseRepositoryImpl<T : BaseEntity>(
//    entityInformation: JpaEntityInformation<T, Long>,
//    private val entityManager: EntityManager
//) : SimpleJpaRepository<T, Long>(entityInformation, entityManager), BaseRepository<T> {
//
//    val isNotDeletedSpecification = Specification<T> { root, _, cb -> cb.equal(root.get<Boolean>("deleted"), false) }
//
//    override fun findByIdAndDeletedFalse(id: Long) = findByIdOrNull(id)?.run { if (deleted) null else this }
//
//    @Transactional
//    override fun trash(id: Long): T? = findByIdOrNull(id)?.run {
//        deleted = true
//        save(this)
//    }
//
//    override fun findAllNotDeleted(): List<T> = findAll(isNotDeletedSpecification)
//    override fun findAllNotDeletedForPageable(pageable: Pageable): Page<T> =
//        findAll(isNotDeletedSpecification, pageable)
//
//    override fun trashList(ids: List<Long>): List<T?> = ids.map { trash(it) }
//
//    @Transactional
//    override fun saveAndRefresh(t: T): T {
//        return save(t).apply { entityManager.refresh(this) }
//    }
//}


@NoRepositoryBean
interface BaseRepository<T : BaseEntity> :JpaRepository<T,Long>, JpaSpecificationExecutor<T> {
    fun findByIdAndDeletedFalse(id: Long): T?
    fun trash(id: Long): T?
    fun trashList(ids: List<Long>): List<T?>
    fun findAllNotDeleted(): List<T>
    fun findAllNotDeletedForPageable(pageable: Pageable): Page<T>
    fun saveAndRefresh(t: T): T
}

class BaseRepositoryImpl<T : BaseEntity>(
    entityInformation: JpaEntityInformation<T, Long>,
    private val entityManager: EntityManager
) : SimpleJpaRepository<T, Long>(entityInformation, entityManager), BaseRepository<T> {

    val isNotDeletedSpecification = Specification<T> { root, _, cb -> cb.equal(root.get<Boolean>("deleted"), false) }

    override fun findByIdAndDeletedFalse(id: Long) = findByIdOrNull(id)?.run { if (deleted) null else this }

    @Transactional
    override fun trash(id: Long): T? = findByIdOrNull(id)?.run {
        deleted = true
        save(this)
    }

    override fun findAllNotDeleted(): List<T> = findAll(isNotDeletedSpecification)
    override fun findAllNotDeletedForPageable(pageable: Pageable): Page<T> =
        findAll(isNotDeletedSpecification, pageable)

    override fun trashList(ids: List<Long>): List<T?> = ids.map { trash(it) }
    @Transactional
    override fun saveAndRefresh(t: T): T {
        return save(t).apply { entityManager.refresh(this) }
    }

}
interface UserRepository: BaseRepository<User> {
    @Query("""
        select u from User u where u.username = :username
    """)
    fun findByUsername(username: String): User?
    @Query(
        """
        select u from User u
        where u.id != :id and u.username = :username
    """
    )
    fun checkUsername(id: Long, username: String): User?
}

interface CategoryRepository: BaseRepository<Category> {
    @Query("""
         select u from Category u where u.name = :name
    """)
    fun findByCategoryName(categoryName: String): Category?
    @Query(
        """
        select c from Category c
        where c.id != :id and c.name = :categoryName
    """
    )
    fun checkCategoryName(id: Long, categoryName: String): Category?
}

interface ProductRepository: BaseRepository<Product>{
    @Query("""
        select p from Product p where p.name = :name
    """)
    fun findByName(name: String): Product?
    @Query(
        """
        select p from Product p
        where p.id != :id and p.name = :productName
    """
    )
    fun checkProductName(id: Long, productName: String): Product?
}