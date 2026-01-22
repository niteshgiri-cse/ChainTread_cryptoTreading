package com.nitesh.CryptoTreading.controller;

import com.nitesh.CryptoTreading.request.ForgotPasswordTokenRequest;
import com.nitesh.CryptoTreading.domain.VerificationType;
import com.nitesh.CryptoTreading.modal.ForgotPasswordToken;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.modal.VerificationCode;
import com.nitesh.CryptoTreading.request.RestPasswordRequest;
import com.nitesh.CryptoTreading.response.ApiResponse;
import com.nitesh.CryptoTreading.response.AuthResponse;
import com.nitesh.CryptoTreading.service.EmailService;
import com.nitesh.CryptoTreading.service.ForgetPasswordService;
import com.nitesh.CryptoTreading.service.UserService;
import com.nitesh.CryptoTreading.service.VerificationCodeService;
import com.nitesh.CryptoTreading.utils.OtpUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private EmailService emailService;
    @Autowired
    private VerificationCodeService verificationCodeService;
    @Autowired
    private ForgetPasswordService forgetPasswordService;
    @GetMapping("/api/users/profile")
    public ResponseEntity<User> getUserProfile(@RequestHeader("Authorization")String jwt) throws Exception {
        User user=userService.findUserProfileByJwt(jwt);
        return new ResponseEntity<>(user, HttpStatus.OK);

    }
    @PatchMapping("/api/users/verification/{verificationType}/send-otp")
    public ResponseEntity<String > sendVerificationOtp(@RequestHeader("Authorization")String jwt,
                                                       @PathVariable VerificationType verificationType) throws Exception {

         User user=userService.findUserProfileByJwt(jwt);
        VerificationCode verificationCode=verificationCodeService.getVerificationCodeByUser(user.getId());
        if (verificationCode==null){
            verificationCode=verificationCodeService.sendVerificationCode(user,verificationType);
        }
        if(verificationType.equals(verificationType.EMAIL)){
            emailService.sendVerificationOtpEmail(user.getEmail(),verificationCode.getOtp());

        }
        return new ResponseEntity<>("verification otp sent Successfully", HttpStatus.OK);

    }


    @PatchMapping("/api/users/enable-two-factor/verify-otp/{otp}")
    public ResponseEntity<User> enableTwoFactorAuthentication(
            @PathVariable String otp,
            @RequestHeader("Authorization")String jwt) throws Exception {
        User user=userService.findUserProfileByJwt(jwt);
        VerificationCode verificationCode=verificationCodeService.getVerificationCodeByUser(user.getId());
        String sendTo= String.valueOf(verificationCode.getVerificationType().equals(VerificationType.EMAIL));
        boolean isVerified=verificationCode.getOtp().equals(otp);
        if(isVerified){
            User updateUser=userService.enableTwoFactorAuthentication(verificationCode.getVerificationType(),sendTo,user);
            verificationCodeService.deleteVerificationById(verificationCode);
            return new ResponseEntity<>(updateUser,HttpStatus.OK);
        }

        throw new Exception("wrong otp");

    }

    @PostMapping("/auth/users/rest-password/send-otp")
    public ResponseEntity<AuthResponse > sendForgetPasswordOtp(@RequestBody ForgotPasswordTokenRequest req) throws Exception {
        User user=userService.findUserByEmail(req.getSendTo());
        String otp= OtpUtils.generateOTP();
        UUID uuid=UUID.randomUUID();
        String id=uuid.toString();
        ForgotPasswordToken token=forgetPasswordService.findByUserId(user.getId());

        if(token==null){
            token=forgetPasswordService.createToken(user,id,otp,req.getVerificationType(), req.getSendTo());
        }
        if(req.getVerificationType().equals(VerificationType.EMAIL)){
            emailService.sendVerificationOtpEmail(
                    user.getEmail(),
                    token.getOtp());
        }
        AuthResponse response=new AuthResponse();
        response.setSession(token.getId());
        response.setMessage("Password reset otp send successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PatchMapping("/auth/users/reset-password/verify-otp")
    public ResponseEntity<ApiResponse > resetPassword(
            @RequestParam String id,
            @RequestBody RestPasswordRequest req,
            @RequestHeader("Authorization")String jwt
         ) throws Exception {
        ForgotPasswordToken forgotPasswordToken=forgetPasswordService.findById(id);
        boolean isVerified=forgotPasswordToken.getOtp().equals(req.getOtp());
        if(isVerified){
            userService.updatePassword(forgotPasswordToken.getUser(),req.getPassword());
            ApiResponse res=new ApiResponse();
            res.setMessage("Password update Successfully");
            return new ResponseEntity<>(res,HttpStatus.ACCEPTED);
        }
        throw new Exception("Wrong otp");

    }

}
