package br.ufes.inf.hellospring;

import java.time.LocalDateTime;

public class Greeting {
    private String name;
    private LocalDateTime dateTime;
    private String greeting;

    public Greeting(Settings settings, LocalDateTime dateTime) {
        this.name = settings.name();
        this.dateTime = dateTime;
        int hour = dateTime.getHour();
        if (settings.ptBR()) {
            greeting = (hour < 6) ? "Vai dormir!" :
                    (hour < 12) ? "Bom dia!" :
                            (hour < 18) ? "Boa tarde!" : "Boa noite!";
        }
        else {
            greeting = (hour < 6) ? "Good night!" :
                    (hour < 12) ? "Good morning!" :
                            (hour < 18) ? "Good afternoon!"
                                    : "Good evening!";
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getGreeting() {
        return greeting;
    }

    public void setGreeting(String greeting) {
        this.greeting = greeting;
    }
}
