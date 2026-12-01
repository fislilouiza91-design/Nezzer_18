package g3;

import anet.channel.util.ALog;
import com.facebook.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C0121a f13433a = new C0121a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile b f13434b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f13435c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f13436d = false;

    /* JADX INFO: renamed from: g3.a$a, reason: collision with other inner class name */
    public static class C0121a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x2.a f13437a;

        public C0121a(x2.a aVar) {
            this.f13437a = aVar;
            a.f13435c = true;
        }

        public final c a() {
            x2.a aVar;
            if (a.f13435c && (aVar = this.f13437a) != null) {
                try {
                    return aVar.b();
                } catch (Throwable th2) {
                    a.f13435c = false;
                    ALog.d("anet.AnalysisFactory", "getSceneInfo fail", null, th2, new Object[0]);
                }
            }
            return null;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x2.b f13438a;

        public b(x2.b bVar) {
            this.f13438a = bVar;
            a.f13436d = true;
        }

        public final void a(g3.b bVar, String str, String str2) {
            x2.b bVar2;
            if (a.f13436d && (bVar2 = this.f13438a) != null) {
                try {
                    if (bVar2.f16856a && bVar != null) {
                        ((x2.b.a) bVar).f16859a.releaseLog(m.c("module=network,stage=", str, ",content=", str2));
                    }
                } catch (Throwable unused) {
                    a.f13436d = false;
                    ALog.e("anet.AnalysisFactory", "log fail.", null, new Object[0]);
                }
            }
        }

        public final void b(String str, String str2) {
            x2.b bVar;
            if (a.f13436d && (bVar = this.f13438a) != null) {
                try {
                    bVar.b(str, str2);
                } catch (Throwable unused) {
                    a.f13436d = false;
                    ALog.e("anet.AnalysisFactory", "recordAppStatus fail.", null, new Object[0]);
                }
            }
        }
    }
}
