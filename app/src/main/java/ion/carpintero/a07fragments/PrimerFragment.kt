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


class PrimerFragment : Fragment(R.layout.primerfragment) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Recupero les dades enviades des del MainActivity
        val nom = arguments?.getString("nom")
        val cognoms = arguments?.getString("cognoms")
        val dataNaixement = arguments?.getString("dataNaixement")
        val llocNaixement = arguments?.getString("llocNaixement")

        // Referències als TextView del layout fragment_primer.xml
        val txtNom = view.findViewById<TextView>(R.id.txtNom)
        val txtCognoms = view.findViewById<TextView>(R.id.txtCognoms)
        val txtDataNaixement = view.findViewById<TextView>(R.id.txtDataNaixement)
        val txtLlocNaixement = view.findViewById<TextView>(R.id.txtLlocNaixement)

        // Mostro les dades a la pantalla
        txtNom.text = "Nom: $nom"
        txtCognoms.text = "Cognoms: $cognoms"
        txtDataNaixement.text = "Data de naixement: $dataNaixement"
        txtLlocNaixement.text = "Lloc de naixement: $llocNaixement"
    }
}