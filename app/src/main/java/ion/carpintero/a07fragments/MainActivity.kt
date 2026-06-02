package ion.carpintero.a07fragments

import android.os.Bundle
import android.text.TextUtils.replace
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.commit
import androidx.fragment.app.replace
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var navigation: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referència al menú inferior definit a activity_main.xml
        navigation = findViewById(R.id.navMenu)

        // aqui gestiono què passa quan l'usuari prem cada opció del menú
        navigation.setOnItemSelectedListener { item ->

            when (item.itemId) {

                R.id.itemFragment1 -> {
                    mostrarPrimerFragment()
                    true
                }

                R.id.itemFragment2 -> {
                    mostrarSegonFragment()
                    true
                }

                R.id.itemFragment3 -> {
                    mostrarTercerFragment()
                    true
                }

                else -> false
            }
        }

        // Carrego el primer fragment només quan s'obre l'app per primer cop
        // Aixi evito que es dupliqui el fragment quan es gira la pantalla
        if (savedInstanceState == null) {
            mostrarPrimerFragment()
        }
    }

    private fun mostrarPrimerFragment() {
        // Bundle amb les dades personals
        val bundle = bundleOf(
            "nom" to "Johnny",
            "cognoms" to "Carpenter",
            "dataNaixement" to "19/05/2002",
            "llocNaixement" to "Girona"
        )

        // Carrego el PrimerFragment a dintre del FragmentContainerView
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            replace<PrimerFragment>(
                containerViewId = R.id.fragmentContainer,
                args = bundle
            )
        }
    }

    private fun mostrarSegonFragment() {
        val bundle = bundleOf(
            "titol1" to "CFGM Sistemes Microinformàtics i Xarxes",
            "centre1" to "Institut Galavador Estiure",
            "periode1" to "2021 - 2023",

            "titol2" to "CFGS Desenvolupament d’Aplicacions Multiplataforma",
            "centre2" to "Instituti Raffa SpawnCamper",
            "periode2" to "2024 - 2027"
        )

        // Carrego el SegonFragment
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            replace<SegonFragment>(
                containerViewId = R.id.fragmentContainer,
                args = bundle
            )
        }
    }

    private fun mostrarTercerFragment() {
        // Bundle amb la informació laboral
        val bundle = bundleOf(
            "feina1" to "Tecnic de sistemes Informatics i xarxes en practiques",
            "empresa1" to "Botiga Informatica amb poc capital",
            "periode1" to "Març 2025 - Juny 2025",

            "feina2" to "Tècnic informàtic",
            "empresa2" to "Parafarmacia E-Commerce",
            "periode2" to "Estiu 2024"
        )

        // Carrego el TercerFragment
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            replace<TercerFragment>(
                containerViewId = R.id.fragmentContainer,
                args = bundle
            )
        }
    }
}