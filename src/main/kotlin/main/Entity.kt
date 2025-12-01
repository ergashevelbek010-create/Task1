package main

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.math.BigDecimal
import java.util.*



@MappedSuperclass
@EntityListeners(AuditingEntityListener::class)
open class BaseEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,
    @CreatedDate @Temporal(TemporalType.TIMESTAMP) var createdDate: Date? = null,
    @LastModifiedDate @Temporal(TemporalType.TIMESTAMP) var modifiedDate: Date? = null,
    @CreatedBy var createdBy: Long? = null,
    @LastModifiedBy var lastModifiedBy: Long? = null,
    @Column(nullable = false) @ColumnDefault(value = "false") var deleted: Boolean = false
)

@Entity
@Table(name = "users")
class User(
    @Column(nullable = false, unique = true, length = 50) var username: String,
    @Column(length = 100) var full_name: String?,
    @Column(nullable = false, length = 100) var email: String,
    @Column(nullable = false, columnDefinition = "TEXT") var address: String,
    @Column(nullable = false, length = 32) var role: Role
) : BaseEntity()

@Entity
@Table(name = "orders")
class Order(
    @OneToOne(cascade = [CascadeType.ALL]) var user: User,
    @Column(nullable = false)var order_date: Date,
    @Column(length = 20) var status: Status,
    @Column(nullable = false, columnDefinition = "NUMERIC(10,2)" )
    var total_amount: BigDecimal = BigDecimal("0.00"),
) : BaseEntity()


@Entity
class Payment(
    @OneToOne(cascade = [CascadeType.ALL]) var user: User,
    @Column(nullable = false, length = 20) var payment_method: String,
    @Column(nullable = false, columnDefinition = "NUMERIC(10,2)" ) var amount: BigDecimal = BigDecimal("0.00"),
    @Column(nullable = false) var payment_date: Date,
    @Column(nullable = false, length = 32) var status: String
) : BaseEntity()

@Entity
class OrderItem(
    @OneToOne(cascade = [CascadeType.ALL]) var order: Order,
    @OneToOne(cascade = [CascadeType.ALL]) var product: Product,
    var quantity: Int,
    @Column(nullable = false, columnDefinition = "NUMERIC(10,2)" ) var unit_price: BigDecimal = BigDecimal("0.00"),
    @Column(nullable = false, columnDefinition = "NUMERIC(10,2)" ) var totel_price: BigDecimal = BigDecimal("0.00"),
) : BaseEntity()


@Entity
class Product(
    @Column(nullable = false, unique = true, length = 100)var name: String,
    @Column( columnDefinition = "TEXT") var description: String?,
    @Column(nullable = false, columnDefinition = "NUMERIC(10,2)" ) var price: BigDecimal = BigDecimal("0.00"),
    var stock_count: Int?,
    @ManyToOne(cascade = [CascadeType.ALL]) var category: Category,
) : BaseEntity()


@Entity
class Category(
    @Column(nullable = false, unique = true, length = 50) var name: String,
    @Column(nullable = false, columnDefinition = "TEXT") var description: String,
) : BaseEntity()




















