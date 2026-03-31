/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asg2_java.utills;

import java.util.Random;

/**
 *
 * @author root
 */
public class captchUtility {
    public static String generateCaptcha(){
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random r = new Random();
        StringBuilder captcha = new StringBuilder();
        for(int i=0;i<5;i++){
             captcha.append(chars.charAt(r.nextInt(chars.length())));
        }
        return captcha.toString();
    }
}
