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


class SegonFragment : Fragment(R.layout.segonfragment) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Recupero la informació acadèmica rebuda del MainActivity
        val titol1 = arguments?.getString("titol1") ?: "Sense títol"
        val centre1 = arguments?.getString("centre1") ?: "Sense centre"
        val periode1 = arguments?.getString("periode1") ?: "Sense període"

        val titol2 = arguments?.getString("titol2") ?: "Sense títol"
        val centre2 = arguments?.getString("centre2") ?: "Sense centre"
        val periode2 = arguments?.getString("periode2") ?: "Sense període"

        // Referència al TextView del layout fragment_segon.xml
        val txtAcademica = view.findViewById<TextView>(R.id.txtAcademica)

        // Construeixo el text que es veura
        val textAcademica = """
            Títol: $titol1
            Centre: $centre1
            Període: $periode1
            
            Títol: $titol2
            Centre: $centre2
            Període: $periode2
        """.trimIndent()

        txtAcademica.text = textAcademica
    }
}