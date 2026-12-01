package mr0;

import android.text.TextUtils;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1319103018")) {
            return (String) iSurgeon.surgeon$dispatch("1319103018", new Object[0]);
        }
        try {
            LoginInfo loginInfoC = j61.a.b().c();
            return (loginInfoC == null || TextUtils.isEmpty(loginInfoC.aliId)) ? "" : loginInfoC.aliId;
        } catch (Exception e12) {
            l.d("LoginUtil", e12, new Object[0]);
            kp1.a.n("LoginUtil", "getLoginIdentify", e12);
            return "";
        }
    }

    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1736438459") ? (String) iSurgeon.surgeon$dispatch("-1736438459", new Object[0]) : "guest";
    }

    public static String c() {
        LoginInfo loginInfoC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130595670")) {
            return (String) iSurgeon.surgeon$dispatch("130595670", new Object[0]);
        }
        try {
            if (j61.a.b().k() && (loginInfoC = j61.a.b().c()) != null) {
                String str = loginInfoC.accountId;
                return str == null ? "" : str;
            }
        } catch (Exception e12) {
            l.d("LoginUtil", e12, new Object[0]);
            kp1.a.n("LoginUtil", "getLoginIdentify", e12);
        }
        return b();
    }

    public static String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1455938907") ? (String) iSurgeon.surgeon$dispatch("1455938907", new Object[0]) : c();
    }

    public static boolean e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718219728")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1718219728", new Object[]{str})).booleanValue();
        }
        if (b().equals(str)) {
            return false;
        }
        return j61.a.b().k();
    }
}
