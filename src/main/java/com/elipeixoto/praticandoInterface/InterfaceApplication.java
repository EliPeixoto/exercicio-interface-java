package com.elipeixoto.praticandoInterface;

import com.elipeixoto.praticandoInterface.exercicios.ImplementandoFormasLogin.interfaces.impl.LoginCredenciaisiguaisImpl;
import com.elipeixoto.praticandoInterface.exercicios.ImplementandoFormasLogin.interfaces.impl.LoginStringEspecificaImpl;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InterfaceApplication {

    public static void main(String[] args) {

        System.out.println(" ---------> LOGIN 1");
        LoginCredenciaisiguaisImpl login1 = new LoginCredenciaisiguaisImpl();
        System.out.println(login1.login("admin", "admin"));


        System.out.println("-------> LOGIN 2");
        LoginStringEspecificaImpl login2 = new LoginStringEspecificaImpl();
        System.out.println(login2.login("user", "pass"))
        ;


    }

}
