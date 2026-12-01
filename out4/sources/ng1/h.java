package ng1;

import com.alibaba.sky.auth.user.pojo.PasskeyDeleteResult;
import com.facebook.appevents.AccessTokenAppIdPair;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AccessTokenAppIdPair accessTokenAppIdPair = (AccessTokenAppIdPair) this.b;
                s sVar = (s) this.c;
                if (!dh1.a.b(i.class)) {
                    try {
                        j.a(accessTokenAppIdPair, sVar);
                    } catch (Throwable th) {
                        dh1.a.a(i.class, th);
                        return;
                    }
                    break;
                }
                break;
            default:
                g0.J((z61.a.C0149a.C0150a) this.b, (PasskeyDeleteResult) this.c);
                break;
        }
    }
}
