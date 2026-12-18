/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.util;

import java.security.SecureRandom;

/**
 *
 * @author Ray Wishnu
 */
public class OtpGenerator {

    public static String generateOtp() {
        SecureRandom random = new SecureRandom();

        int otp = random.nextInt(1000000);

        return String.format("%06d", otp);
    }
}
