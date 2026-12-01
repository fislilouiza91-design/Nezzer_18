package my1;

import com.taobao.tao.remotebusiness.IRequestManager;
import com.taobao.tao.remotebusiness.RequestService;
import com.taobao.tao.remotebusiness.login.LoginHandler;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements IRequestManager {
    public static volatile a a;

    public static a a() {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        a aVar = new a();
                        aVar.a = new HashMap();
                        aVar.b = new ReentrantLock();
                        RequestService.registerRequestManager(new b());
                        a = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    @Override // com.taobao.tao.remotebusiness.IRequestManager
    public final void doLoginStatus(int i, Mtop mtop) {
        switch (i) {
            case LoginHandler.LOGIN_SUCCESS /* 911101 */:
                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.d("ssr.SsrRequestPoolManager", null, "login success");
                }
                a().c(mtop);
                break;
            case LoginHandler.LOGIN_FAILED /* 911102 */:
                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.d("ssr.SsrRequestPoolManager", null, "login failed");
                }
                a().b(mtop, "SSRE_LOGIN_FAIL", "登录失败");
                break;
            case LoginHandler.LOGIN_CANCEL /* 911103 */:
                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.d("ssr.SsrRequestPoolManager", null, "login cancel");
                }
                a().b(mtop, "SSRE_LOGIN_CANCEL", "登录被取消");
                break;
            case LoginHandler.LOGIN_TIMEOUT /* 911104 */:
                TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.ErrorEnable;
                if (TBSdkLog.h(logEnable)) {
                    TBSdkLog.d("ssr.SsrRequestPoolManager", null, "login timeout");
                }
                if (RemoteLogin.isSessionValid(mtop, null)) {
                    if (TBSdkLog.h(logEnable)) {
                        TBSdkLog.d("ssr.SsrRequestPoolManager", null, "Session valid, Broadcast may missed!");
                    }
                    a().c(mtop);
                }
                break;
        }
    }
}
