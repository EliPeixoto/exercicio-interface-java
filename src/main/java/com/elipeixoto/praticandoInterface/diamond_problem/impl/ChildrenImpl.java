package com.elipeixoto.praticandoInterface.diamond_problem.impl;

import com.elipeixoto.praticandoInterface.diamond_problem.Mother;
import com.elipeixoto.praticandoInterface.diamond_problem.Father;

public class ChildrenImpl implements Mother, Father {


    @Override
    public void teste() {

    }

    @Override
    public String upper(String s) {
        // Aqui resolve a ambiguidade mostrando qual Interface queremos chamar
        //Chamando a Interface Mother aqui
        return Mother.super.upper(s);
    }

}
