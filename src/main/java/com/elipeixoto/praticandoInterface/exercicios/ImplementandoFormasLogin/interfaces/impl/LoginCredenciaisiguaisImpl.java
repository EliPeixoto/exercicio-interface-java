package com.elipeixoto.praticandoInterface.exercicios.ImplementandoFormasLogin.interfaces.impl;

import com.elipeixoto.praticandoInterface.exercicios.ImplementandoFormasLogin.interfaces.AcessoAuthInterface;

public class LoginCredenciaisiguaisImpl implements AcessoAuthInterface {
    @Override
    public boolean login(String username, String password) {
        return username.equals(password);
    }
}
