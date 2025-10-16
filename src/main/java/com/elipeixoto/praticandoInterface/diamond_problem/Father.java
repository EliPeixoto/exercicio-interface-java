package com.elipeixoto.praticandoInterface.diamond_problem;

public interface Father {


    default String upper(String s) {
        return  "Oiiiiii!!  " + s;
    }
}
