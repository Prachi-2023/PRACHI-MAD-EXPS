package com.example.exp3

import android.os.Bundle
import android.view.*
import android.widget.Button
import androidx.fragment.app.Fragment

class FragmentOne : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {

        val view = inflater.inflate(R.layout.fragment_one, container, false)

        val btnNext = view.findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, FragmentTwo())
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}
