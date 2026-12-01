package m61;

import androidx.annotation.NonNull;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface d {
    void autoGetPhoneNumber(n61.a aVar);

    void onEmailAliLoginSuccess(@Nullable LoginInfo loginInfo);

    void onLoginRegisterCloseBtnClick();

    void onLoginRegisterFragmentSnsLoginSuccess(@NonNull SnsLoginInfo snsLoginInfo);

    void onPasskeyLoginSuccess(@Nullable LoginInfo loginInfo);

    void onPhoneAliLoginSuccess(@Nullable LoginInfo loginInfo);

    void onPhoneRegisterSuccess(LoginInfo loginInfo);

    void onRegisterEmailFragmentRegisterSuccess(LoginInfo loginInfo);

    void onSmsLoginVerifySuccess(@Nullable LoginInfo loginInfo);

    void onSmsRadioClicked(boolean z12);
}
