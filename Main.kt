package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.lang.NumberFormatException
import java.util.Scanner

open class Item(
    val nombre: String,
    val valorEnOro: Int,
    var cantidad: Int
) {
    open fun descripcion(): String = "Item básico."
}

class Arma(nombre: String, valorEnOro: Int, cantidad: Int) : Item(nombre, valorEnOro, cantidad) {
    override fun descripcion() = "Arma utilizada para el combate."
}

class Pocion(nombre: String, valorEnOro: Int, cantidad: Int) : Item(nombre, valorEnOro, cantidad) {
    override fun descripcion() = "Poción que otorga beneficios mágicos."
}

fun main() {
    val scanner = Scanner(System.`in`)
    val inventario = mutableListOf<Item>()

    while (true) {
        println("\n--- Menú de Inventario ---")
        println("1. Añadir ítem")
        println("2. Mostrar inventario")
        println("3. Salir")
        print("Elige una opción: ")

        when (scanner.nextLine()) {
            "1" -> {
                try {
                    print("Nombre del ítem: ")
                    val nombre = scanner.nextLine()

                    print("Tipo (arma/pocion): ")
                    val tipo = scanner.nextLine().lowercase()

                    print("Valor en oro (>0): ")
                    val valorEnOro = scanner.nextLine().toInt()
                    if (valorEnOro <= 0) {
                        println("El valor en oro debe ser mayor que 0.")
                        continue
                    }

                    print("Cantidad (>=0): ")
                    val cantidad = scanner.nextLine().toInt()
                    if (cantidad < 0) {
                        println("La cantidad no puede ser negativa.")
                        continue
                    }

                    val item = when (tipo) {
                        "arma" -> Arma(nombre, valorEnOro, cantidad)
                        "pocion" -> Pocion(nombre, valorEnOro, cantidad)
                        else -> {
                            println("Tipo de ítem no válido, se creará un ítem básico.")
                            Item(nombre, valorEnOro, cantidad)
                        }
                    }

                    inventario.add(item)
                    println("Ítem agregado al inventario.")

                } catch (e: NumberFormatException) {
                    println("Error: Debes ingresar un número válido para valor y cantidad.")
                }
            }

            "2" -> {
                if (inventario.isEmpty()) {
                    println("El inventario está vacío.")
                } else {
                    println("\n--- Inventario ---")
                    for (item in inventario) {
                        println("${item.nombre} | Valor: ${item.valorEnOro} oro | Cantidad: ${item.cantidad} | ${item.descripcion()}")
                    }
                }
            }

            "3" -> {
                println("¡Hasta luego!")
                break
            }

            else -> println("Opción no válida.")
        }
    }
}
