package com.elipeixoto.praticandoInterface.diamond_problem;

public interface Mother {

    void teste();

    default String upper(String s) {
        return "Tchau!!!  " + s;
    }
}
