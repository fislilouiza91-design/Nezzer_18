package yl;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile q d;
    public final byte[] a = new byte[0];
    public boolean b = false;
    public boolean c = false;

    public static void a(q qVar, String str, String str2, int i, p.a aVar) {
        qVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1300598339")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1300598339", new Object[]{qVar, str, str2, Integer.valueOf(i), aVar})).getClass();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if ((InstrumentAPI.support(iSurgeon2, "913251756") ? ((Boolean) iSurgeon2.surgeon$dispatch("913251756", new Object[]{qVar})).booleanValue() : true) && !com.aliexpress.service.utils.u.a(com.aidc.immortal.a.a)) {
            aVar.b(4, "other error");
            return;
        }
        com.aliexpress.service.utils.l.e("AeTokenApi", "refreshAccessTokenImpl begin", new Object[0]);
        int i2 = i > 0 ? i : 1;
        RefreshTokenInfo refreshTokenInfo = null;
        Exception exc = null;
        for (int i3 = 0; i3 < i2; i3++) {
            try {
                com.aliexpress.service.utils.l.e("AeTokenApi", "refreshToken try " + (i3 + 1) + " time", new Object[0]);
                bm.f fVar = new bm.f();
                fVar.b(y51.c.b().c().c());
                fVar.c(str);
                fVar.setMemberSeq(str2);
                refreshTokenInfo = (RefreshTokenInfo) fVar.request();
                exc = null;
            } catch (GdmBaseException e) {
                e = e;
                dm.j.a("AeTokenApi_refreshAccessToken_Request_Error", e);
                exc = e;
                refreshTokenInfo = null;
            } catch (Exception e2) {
                e = e2;
                dm.j.a("AeTokenApi_refreshAccessToken_Request_Error", e);
                exc = e;
                refreshTokenInfo = null;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1953213581") ? ((Boolean) iSurgeon3.surgeon$dispatch("1953213581", new Object[]{refreshTokenInfo})).booleanValue() : refreshTokenInfo != null && com.alibaba.sky.util.e.a(refreshTokenInfo.accessToken) && com.alibaba.sky.util.e.a(refreshTokenInfo.refreshToken) && refreshTokenInfo.accessTokenTimeOut > 0) {
                com.aliexpress.service.utils.l.e("AeTokenApi", "refreshToken try " + (i3 + 1) + " time, refreshToken success", new Object[0]);
            } else if (exc != null) {
                com.aliexpress.service.utils.l.c("AeTokenApi", "refreshToken try " + (i3 + 1) + " time, refreshToken failed, exception: " + exc.toString(), new Object[0]);
            } else if (refreshTokenInfo != null) {
                com.aliexpress.service.utils.l.c("AeTokenApi", "refreshToken try " + (i3 + 1) + " time, refreshToken failed, refreshToken is invalid, refreshTokenInfo: " + refreshTokenInfo.toString(), new Object[0]);
            } else {
                com.aliexpress.service.utils.l.c("AeTokenApi", "refreshToken try " + (i3 + 1) + " time, refreshToken failed, refreshTokenInfo is null", new Object[0]);
            }
            if (refreshTokenInfo != null) {
                break;
            }
        }
        if (refreshTokenInfo != null) {
            if (com.alibaba.sky.util.e.a(refreshTokenInfo.accessToken) && com.alibaba.sky.util.e.a(refreshTokenInfo.refreshToken) && refreshTokenInfo.accessTokenTimeOut > 0) {
                com.aliexpress.service.utils.l.e("AeTokenApi", "refreshAccessTokenImpl success, refreshTokenInfo: " + refreshTokenInfo, new Object[0]);
                aVar.a(refreshTokenInfo);
                return;
            }
            com.aliexpress.service.utils.l.c("AeTokenApi", "refreshAccessTokenImpl failed, refreshToken invalid, refreshTokenInfo: " + refreshTokenInfo, new Object[0]);
            aVar.b(1, "refreshToken is invalid");
            return;
        }
        com.aliexpress.service.utils.l.c("AeTokenApi", a8.a.a("refreshAccessTokenImpl failed, refreshTokenInfo is null, exception: ", exc), new Object[0]);
        if (exc == null) {
            aVar.b(4, "other error");
            return;
        }
        if (exc instanceof GdmServerStatusException) {
            aVar.b(4, "other error");
            return;
        }
        if (exc instanceof GdmRequestException) {
            aVar.b(3, "network error");
        } else if (exc instanceof GdmOceanServerHeaderException) {
            aVar.b(4, "other error");
        } else {
            aVar.b(4, "other error");
        }
    }

    public static q b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115463614")) {
            return (q) iSurgeon.surgeon$dispatch("-115463614", new Object[0]);
        }
        if (d == null) {
            synchronized (q.class) {
                try {
                    if (d == null) {
                        d = new q();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public final boolean c(String str, String str2, int i, zl.g gVar) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-566782415")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-566782415", new Object[]{this, str, str2, Integer.valueOf(i), gVar})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "952119677")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("952119677", new Object[]{this, str, str2, Integer.valueOf(i), gVar})).booleanValue();
        }
        com.aliexpress.service.utils.l.e("AeTokenApi", String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()).concat(", refreshAccessToken"), new Object[0]);
        synchronized (this.a) {
            try {
                if (!this.b) {
                    this.b = true;
                    new Thread(new p(this, str, str2, i, gVar)).start();
                }
                while (this.b) {
                    try {
                        com.aliexpress.service.utils.l.e("AeTokenApi", String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()) + ", refreshAccessToken wait for another thread refresh token finished", new Object[0]);
                        this.a.wait();
                    } catch (InterruptedException e) {
                        dm.j.a("AeTokenApi_refreshAccessToken_wait_error", e);
                        e.printStackTrace();
                    }
                }
                com.aliexpress.service.utils.l.e("AeTokenApi", String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()) + ", refreshAccessToken wait finished, refreshSuccess: " + this.c, new Object[0]);
                z = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
