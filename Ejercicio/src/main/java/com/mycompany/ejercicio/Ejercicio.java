/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio;
import java.util.UUID;

/**
 *
 * @author brandon-ochoa
 */
public class Ejercicio {

    private final UUID id;
    private String title;
    private int hoursPlayed;
    private boolean completed;
    
    public Ejercicio(String title, int hoursPlayer, boolean completed){
        this.id = UUID.randomUUID();
        this.title = title;
        this.hoursPlayed = hoursPlayer;
        this.completed = completed;
    }
    
    @Override
    public String toString(){
        return "";
    }
}
