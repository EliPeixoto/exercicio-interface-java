package com.elipeixoto.praticandoInterface.exercicios.ImplementandoFormasLogin.interfaces.impl;

import com.elipeixoto.praticandoInterface.exercicios.ImplementandoFormasLogin.interfaces.AcessoAuthInterface;

public class LoginStringEspecificaImpl implements AcessoAuthInterface {

   private final String USERNAME = "user";
   private  final String PASSWORD = "pass";

    @Override
    public boolean login(String username, String password) {
        return username.equals(USERNAME) && password.equals(PASSWORD);
    }
}
