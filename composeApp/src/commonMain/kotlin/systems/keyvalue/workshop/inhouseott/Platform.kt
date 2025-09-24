package systems.keyvalue.workshop.inhouseott

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform