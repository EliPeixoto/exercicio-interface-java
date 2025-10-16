package exercicios.ImplementandoFormasLogin.impl;

import com.elipeixoto.praticandoInterface.exercicios.implementando_formas_login.AcessoAuthInterface;

public class LoginStringEspecificaImpl implements AcessoAuthInterface {

   private final String USERNAME = "user";
   private  final String PASSWORD = "pass";

    @Override
    public boolean login(String username, String password) {
        return username.equals(USERNAME) && password.equals(PASSWORD);
    }
}
