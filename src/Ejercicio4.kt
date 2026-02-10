


fun main(){
    val rol ="admin"
    when (rol) {
        in listOf("admin")->println("Acceso total")
        "user"->println("Acceso limitado")
        "invitado"->println("Solo lectura")
        else->println("Rol desconosido")
    }
    println(rol)

}