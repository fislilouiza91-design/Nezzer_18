package rm0;

import com.alibaba.sky.auth.user.pojo.LoginInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f67542a;

    public final String a() {
        LoginInfo loginInfoC;
        try {
            if (!j61.a.b().k() || (loginInfoC = j61.a.b().c()) == null) {
                return "anonymous";
            }
            long j12 = loginInfoC.memberSeq;
            return j12 > 0 ? String.valueOf(j12) : "anonymous";
        } catch (Throwable unused) {
            return "anonymous";
        }
    }
}
