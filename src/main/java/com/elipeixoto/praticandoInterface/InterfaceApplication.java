package com.elipeixoto.praticandoInterface;

import com.elipeixoto.praticandoInterface.diamond_problem.impl.ChildrenImpl;
import com.elipeixoto.praticandoInterface.exercicios.implementando_formas_login.impl.LoginCredenciaisiguaisImpl;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InterfaceApplication {

    public static void main(String[] args) {

        System.out.println(" ---------> LOGIN 1");
        LoginCredenciaisiguaisImpl login1 = new LoginCredenciaisiguaisImpl();
        System.out.println(login1.login("admin", "admin"));


        System.out.println("-------> LOGIN 2");
        exercicios.ImplementandoFormasLogin.impl.LoginStringEspecificaImpl login2 = new exercicios.ImplementandoFormasLogin.impl.LoginStringEspecificaImpl();
        System.out.println(login2.login("user", "pass"));


        System.out.println("------------------------------------------------------------------");
        System.out.println(" ------------------------ Diamond Problem -------------------------");

        ChildrenImpl children = new ChildrenImpl();
        System.out.println(children.upper("Eliane!!"));


    }

}
