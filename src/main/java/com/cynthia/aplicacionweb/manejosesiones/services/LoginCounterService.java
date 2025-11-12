package com.cynthia.aplicacionweb.manejosesiones.services;

import com.cynthia.aplicacionweb.manejosesiones.models.LoginCounter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public class LoginCounterService {

    private static final String COUNTER_ATTR = "loginCounter";

    public LoginCounter getLoginCounter(HttpServletRequest request) {
        HttpSession session = request.getSession();
        LoginCounter counter = (LoginCounter) session.getServletContext().getAttribute(COUNTER_ATTR);
        
        if (counter == null) {
            counter = new LoginCounter(0);
            session.getServletContext().setAttribute(COUNTER_ATTR, counter);
        }
        
        return counter;
    }

    public void incrementarContador(HttpServletRequest request) {
        LoginCounter counter = getLoginCounter(request);
        counter.incrementar();
    }

    public int obtenerContador(HttpServletRequest request) {
        return getLoginCounter(request).getContador();
    }
}
