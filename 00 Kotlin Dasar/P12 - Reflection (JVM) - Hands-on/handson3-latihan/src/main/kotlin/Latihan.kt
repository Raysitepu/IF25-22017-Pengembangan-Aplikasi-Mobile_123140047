import kotlin.reflect.full.memberProperties
import kotlin.reflect.jvm.javaField

@Target(AnnotationTarget.FIELD)
@Retention(AnnotationRetention.RUNTIME)
annotation class Required

data class RegistrasiForm(
    @Required val nama: String,
    @Required val email: String,
    val alamat: String?
)

fun validate(obj: Any): List<String> {
    val gagal = mutableListOf<String>()
    for (property in obj::class.memberProperties) {
        if (property.javaField?.getAnnotation(Required::class.java) != null) {
            val value = property.getter.call(obj)
            if (value == null || (value is String && value.isBlank())) {
                gagal.add(property.name)
            }
        }
    }
    return gagal
}

fun main() {
    println("Form valid -> gagal: ${validate(RegistrasiForm("Siti", "siti@mail.com", null))}")
    println("Form invalid -> gagal: ${validate(RegistrasiForm("", "budi@mail.com", "Jl. Merdeka"))}")
}
