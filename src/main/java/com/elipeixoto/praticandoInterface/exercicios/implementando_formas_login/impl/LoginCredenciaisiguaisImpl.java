package com.elipeixoto.praticandoInterface.exercicios.implementando_formas_login.impl;

import com.elipeixoto.praticandoInterface.exercicios.implementando_formas_login.AcessoAuthInterface;

public class LoginCredenciaisiguaisImpl implements AcessoAuthInterface {
    @Override
    public boolean login(String username, String password) {
        return username.equals(password);
    }
}
