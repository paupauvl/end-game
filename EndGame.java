/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package com.mycompany.endgame;


public class EndGame {

    public static void main(String[] args) {
        heroe blackPanter=new heroe("Black Panter","Ser el rey de todo wakanda","Garras de Vibranium");
        villano galactus=new villano("Galactus","devorar mundos","Usa de Chalan a Silver Surfer");
        avenger ironMan=new avenger("Tony Stark","Genio,filantropo,multimillonario,playboy","Mark 42","Prime");
        thanos thanos=new thanos("thanos","El titan loco","EjercitoC Chitaury","Gemas del infinito");
        
        //aplicando polimorfismo
        
        personaje[]personajes={blackPanter,galactus,ironMan,thanos};
        for(personaje personaje:personajes){
            personaje.atacar();
        }
        
        //metodo especifico de avenger
        ((avenger)ironMan).reunirse();
        
        //ejemplo metodo especifico de thanos
        thanos.chasquearDedos();
        
    }
}