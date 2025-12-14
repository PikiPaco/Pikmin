package dam.pmdm.pikmin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dam.pmdm.pikminapp.R
import dam.pmdm.pikminapp.databinding.FragmentListBinding
import java.io.BufferedReader


class ListFragment : Fragment() {

    private lateinit var binding: FragmentListBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.pikminRecyclerview.layoutManager = LinearLayoutManager(requireContext())
        Adaptador(loadCaracteresdeJson()) { selectedCaracter ->
            Toast.makeText(
                requireContext(),
                "caracter = ${selectedCaracter.name}",
                Toast.LENGTH_SHORT
            ).show()
            val bundle = Bundle()
            bundle.putString("name", selectedCaracter.name)
            bundle.putString("description", selectedCaracter.description)
            bundle.putInt("image", selectedCaracter.getImage())
            findNavController().navigate(R.id.detailsFragment, bundle)
        }
    }

    private fun loadCaracteresdeJson(): List<CaracterPikmin> {
        val inputStream = resources.openRawResource(R.raw.personajes)
        val jsonString = inputStream.bufferedReader().use(BufferedReader::readText)
        val ListType = object : TypeToken<List<CaracterPikmin>>() {}.type
        return Gson().fromJson(jsonString, ListType)

    }
}
