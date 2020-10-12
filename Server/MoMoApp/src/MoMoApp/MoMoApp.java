/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MoMoApp;

import Utils.Common.Email;
import Utils.Common.StringExtension;
import Utils.Encrypt.TripleDES;
import Utils.Env.Const;

import java.util.UUID;

/**
 *
 * @author nguyen huu duc
 */
public class MoMoApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        Email email = new Email.Builder(Const.EMAIL_SENDER, "nguyenhuuduc458@gmail.com", Const.PASSWORD)
                .setContent(StringExtension.getOTPTemplate("nguyenhuuduc458@gmail.com".split("@")[0], StringExtension.generateOTP(4)))
                .setSubject("MoMo game email to register your account")
                .build();
        email.start();
        System.out.println(UUID.randomUUID());
        byte [] list = new TripleDES().encrypt("nguyen");
    }
    
}
