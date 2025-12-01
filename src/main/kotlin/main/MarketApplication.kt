package main
import dev.pdp.main.main.BaseRepositoryImpl
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaRepositories

@SpringBootApplication
@EnableJpaRepositories(repositoryBaseClass = BaseRepositoryImpl::class)
class DemoUserUniversityApplication

fun main(args: Array<String>) {
    runApplication<DemoUserUniversityApplication>(*args)
}
