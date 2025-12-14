package dam.pmdm.pikmin


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import dam.pmdm.pikminapp.R
import dam.pmdm.pikminapp.databinding.CaracterItemBinding

class Adaptador(
    private val caracterList: List<CaracterPikmin>,
    private val onClick: (CaracterPikmin) -> Unit
) : RecyclerView.Adapter<Adaptador.MyViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        val binding =
            CaracterItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MyViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MyViewHolder,
        position: Int
    ) {
        holder.bin(caracter = caracterList[position])
    }

    override fun getItemCount(): Int {
        return caracterList.size
    }

    inner class MyViewHolder(private val binding: CaracterItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bin(caracter: CaracterPikmin) {
            binding.caracterNombre.text = caracter.name
            binding.caracterImagen.setImageResource(caracter.getImage())
            when (caracter.name) {
                "Pikmin Rojo" -> binding.caracterImagen.setImageResource(R.drawable.red_pikmin)
                "Pikmin Amarillo" -> binding.caracterImagen.setImageResource(R.drawable.yellow_pikmin)
                "Pikmin Azul" -> binding.caracterImagen.setImageResource(R.drawable.blue_pikmin)
                "Pikmin Blanco" -> binding.caracterImagen.setImageResource(R.drawable.white_pikmin)
                "Pikmin Morado" -> binding.caracterImagen.setImageResource(R.drawable.purple_pikmin)
                "Pikmin Rock" -> binding.caracterImagen.setImageResource(R.drawable.rock_pikmin)
                "Pikmin Alado" -> binding.caracterImagen.setImageResource(R.drawable.winged_pikmin)
                "Pikmin Gélido" -> binding.caracterImagen.setImageResource(R.drawable.ice_pikmin)
                else -> binding.caracterImagen.setImageResource(R.drawable.glow_pikmin)
            }

            binding.root.setOnClickListener {
                onClick(caracter)
            }
        }
    }
}