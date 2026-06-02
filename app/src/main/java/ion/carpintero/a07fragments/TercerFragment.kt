package ion.carpintero.a07fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class TercerFragment : Fragment(R.layout.tercerfragment) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Recupero la informació laboral rebuda del MainActivity
        val feina1 = arguments?.getString("feina1") ?: "Sense feina"
        val empresa1 = arguments?.getString("empresa1") ?: "Sense empresa"
        val periode1 = arguments?.getString("periode1") ?: "Sense període"

        val feina2 = arguments?.getString("feina2") ?: "Sense feina"
        val empresa2 = arguments?.getString("empresa2") ?: "Sense empresa"
        val periode2 = arguments?.getString("periode2") ?: "Sense període"

        // Referència al TextView del layout fragment_tercer.xml
        val txtLaboral = view.findViewById<TextView>(R.id.txtLaboral)

        // Construeixo el text que es veura
        val textLaboral = """
            Feina: $feina1
            Empresa: $empresa1
            Període: $periode1
            
            Feina: $feina2
            Empresa: $empresa2
            Període: $periode2
        """.trimIndent()

        txtLaboral.text = textLaboral
    }
}