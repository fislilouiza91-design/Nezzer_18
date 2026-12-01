package tl;

import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    void a(LoginErrorInfo loginErrorInfo);

    void b(SnsLoginInfo snsLoginInfo);

    void onLoginCancel();
}
