package am;

import android.app.Application;
import android.os.Build;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import dm.j;
import yl.n0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static String c;
    public Application a;
    public cm.a b;

    public final void a(LoginInfo loginInfo) {
        cm.a aVar = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1102726719")) {
            iSurgeon.surgeon$dispatch("1102726719", new Object[]{this, 3, loginInfo});
            return;
        }
        l.e("TokenManger", "tryToRefreshToken begin", new Object[0]);
        try {
            if (loginInfo == null) {
                l.e("TokenManger", "tryToRefreshToken user not logged in, No need to refresh Token", new Object[0]);
                return;
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = loginInfo.authorizedTimeLocal;
                long j2 = loginInfo.accessTokenTimeOut;
                long j3 = (1000 * j2) + j;
                try {
                    l.e("TokenManger", "tryToRefreshToken currentTime: " + jCurrentTimeMillis + ", date: " + com.aliexpress.service.utils.e.b(jCurrentTimeMillis), new Object[0]);
                    l.e("TokenManger", "tryToRefreshToken authorizedTimeLocal: " + j + ", date: " + com.aliexpress.service.utils.e.b(j), new Object[0]);
                    l.e("TokenManger", "tryToRefreshToken accessToken valid time: Seconds: " + j2 + ", Hours: " + (j2 / 3600) + ", Days: " + (j2 / 86400), new Object[0]);
                    StringBuilder sb = new StringBuilder("tryToRefreshToken expireTime: ");
                    sb.append(j3);
                    sb.append(", date: ");
                    sb.append(com.aliexpress.service.utils.e.b(j3));
                    l.e("TokenManger", sb.toString(), new Object[0]);
                    aVar.p();
                    String str = loginInfo.refreshToken;
                    String strValueOf = String.valueOf(loginInfo.memberSeq);
                    if (jCurrentTimeMillis <= j) {
                        l.e("TokenManger", "tryToRefreshToken User modified the system time,currentTime less than authorizedTime,forced to refresh Token", new Object[0]);
                        aVar.l();
                        aVar.i();
                        n0.i().p(str, strValueOf, new a(this));
                        return;
                    }
                    if (jCurrentTimeMillis >= j3) {
                        l.e("TokenManger", "tryToRefreshToken User modified the system time or Token is invalid,currentTime more than expireTime,forced to refresh Token", new Object[0]);
                        aVar.n();
                        aVar.i();
                        n0.i().p(str, strValueOf, new b(this));
                        return;
                    }
                    aVar.m();
                    if (jCurrentTimeMillis <= j3 - 7200000) {
                        l.e("TokenManger", "tryToRefreshToken Token is still valid,No need to refresh Token", new Object[0]);
                        return;
                    }
                    l.e("TokenManger", "tryToRefreshToken accessToken will expire soon, so we need to refresh token now", new Object[0]);
                    aVar.o(j3 - jCurrentTimeMillis);
                    aVar.i();
                    n0.i().p(str, strValueOf, new c(this));
                } catch (Exception e) {
                    e = e;
                    j.a("tryToRefreshToken", e);
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final String b(String str) throws Exception {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1220731798")) {
            return (String) iSurgeon.surgeon$dispatch("1220731798", new Object[]{this, str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-349881250")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("-349881250", new Object[]{this});
        } else {
            String str3 = c;
            if (str3 != null) {
                str2 = str3;
            } else {
                Application application = this.a;
                if (application == null) {
                    str2 = "4khm4sddhre!34%#";
                } else {
                    if (Build.VERSION.SDK_INT >= 23) {
                        c = ne.a.c(application);
                    } else {
                        c = ne.a.a(application);
                    }
                    if (c.equals("null")) {
                        c = "4khm4sddhre!34%#";
                    }
                    if (c.length() > 16) {
                        c = c.substring(0, 16);
                    } else if (c.length() < 16) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(c);
                        sb.append(String.format("%1$0" + (16 - c.length()) + "d", 0));
                        c = sb.toString();
                    }
                    str2 = c;
                }
            }
        }
        return android.taobao.windvane.embed.a.c("$token1$", je.a.a(str, str2));
    }
}
