package com.example.exp3

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment

class FragmentTwo : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {

        return inflater.inflate(R.layout.fragment_two, container, false)
    }
}
