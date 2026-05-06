package com.example.navigationpractice


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.navigationpractice.databinding.FragmentFirstBinding

class FirstFragment : Fragment() {

    private lateinit var binding: FragmentFirstBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Navegacion al Tercer Fragmento
        binding.btnToThird.setOnClickListener {
            findNavController().navigate(R.id.action_firstFragment_to_thirdFragment2)
        }

        // Navegacion al Segundo Fragmento
        binding.btnToSecond.setOnClickListener {
            findNavController().navigate(R.id.action_firstFragment_to_secondFragment)
        }

        // Navegacion a ActionsActivity
        binding.btnToActions.setOnClickListener {
            findNavController().navigate(R.id.action_firstFragment_to_actionsActivity)
        }
    }
}