package dam.pmdm.pikmin

import dam.pmdm.pikminapp.R

data class CaracterPikmin (
        val name: String,
        val description: String,
        val color: String
) {
    fun getImage(): Int {
        return when (name) {
            "Pikmin Rojo" -> R.drawable.red_pikmin
            "Pikmin Amarillo" -> R.drawable.yellow_pikmin
            "Pikmin Azul" -> R.drawable.blue_pikmin
            "Pikmin Blanco" -> R.drawable.white_pikmin
            "Pikmin Morado" -> R.drawable.purple_pikmin
            "Pikmin Rock" -> R.drawable.rock_pikmin
            "Pikmin Alado" -> R.drawable.winged_pikmin
            "Pikmin Gélido" -> R.drawable.ice_pikmin
            else -> R.drawable.glow_pikmin
        }
    }
}

