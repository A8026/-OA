package com.example.studentapp.service;

import com.example.studentapp.vo.CaptchaVO;

public interface AuthService {

    CaptchaVO generateCaptcha(String uuid);

    boolean verifyCaptcha(String uuid, String captcha);

    void saveLoginToken(Long userId, String token);

    void removeLoginToken(Long userId);
}
