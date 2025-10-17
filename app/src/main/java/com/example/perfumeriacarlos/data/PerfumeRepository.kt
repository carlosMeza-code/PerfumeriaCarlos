package com.example.perfumeriacarlos.data

object PerfumeRepository {

    private val perfumes = listOf(
        Perfume(
            name = "Brisa Mediterránea",
            olfactoryFamily = "Cítrica",
            notes = "bergamota, romero, sal marina",
            price = "${'$'}55.000",
            audience = Perfume.Audience.UNISEX
        ),
        Perfume(
            name = "Noches de Azahar",
            olfactoryFamily = "Floral",
            notes = "azahar, jazmín, almizcle blanco",
            price = "${'$'}62.000",
            audience = Perfume.Audience.FEMININE
        ),
        Perfume(
            name = "Bosque Intenso",
            olfactoryFamily = "Amaderada",
            notes = "cedro, vetiver, ámbar",
            price = "${'$'}68.500",
            audience = Perfume.Audience.MASCULINE
        ),
        Perfume(
            name = "Amanecer Andino",
            olfactoryFamily = "Aromática",
            notes = "lavanda, menta, pino",
            price = "${'$'}59.900",
            audience = Perfume.Audience.MASCULINE
        ),
        Perfume(
            name = "Dulce Magnolia",
            olfactoryFamily = "Gourmand",
            notes = "vainilla, magnolia, caramelo",
            price = "${'$'}64.200",
            audience = Perfume.Audience.FEMININE
        ),
        Perfume(
            name = "Lluvia Tropical",
            olfactoryFamily = "Frutal",
            notes = "maracuyá, mango, flor de tiaré",
            price = "${'$'}57.800",
            audience = Perfume.Audience.UNISEX
        )
    )

    fun getAll(): List<Perfume> = perfumes

    fun findByName(name: String): Perfume? = perfumes.firstOrNull { it.name == name }
}
