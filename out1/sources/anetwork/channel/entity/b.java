package anetwork.channel.entity;

import anet.channel.util.ALog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f4291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e.a f4292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f4293c;

    public class a implements v6.a {
        public a() {
        }

        @Override // v6.a
        public final void b(com.aidc.netdetect.g gVar, String str) {
            StringBuilder sb2 = new StringBuilder("[TCP Ping探测完成] target: ");
            b bVar = b.this;
            ALog.e("anet.ProbeTaskInfo", b.b.a(bVar.f4291a, ", result: ", str, sb2), null, new Object[0]);
            e.a aVar = bVar.f4292b;
            aVar.f4305e = str;
            e.a(aVar);
        }
    }

    /* JADX INFO: renamed from: anetwork.channel.entity.b$b, reason: collision with other inner class name */
    public class C0042b implements v6.a {
        public C0042b() {
        }

        @Override // v6.a
        public final void b(com.aidc.netdetect.g gVar, String str) {
            ALog.e("anet.ProbeTaskInfo", android.taobao.windvane.embed.a.c("[TCP Ping探测完成] googleDns: 8.8.8.8:53, result: ", str), null, new Object[0]);
            e.a aVar = b.this.f4292b;
            aVar.f4306f = str;
            e.a(aVar);
        }
    }

    public class c implements v6.a {
        public c() {
        }

        @Override // v6.a
        public final void b(com.aidc.netdetect.g gVar, String str) {
            ALog.e("anet.ProbeTaskInfo", android.taobao.windvane.embed.a.c("[TCP Ping探测完成] googleWebsite: www.google.com, result: ", str), null, new Object[0]);
            e.a aVar = b.this.f4292b;
            aVar.f4307g = str;
            e.a(aVar);
        }
    }

    public b(String str, e.a aVar, String str2) {
        this.f4291a = str;
        this.f4292b = aVar;
        this.f4293c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f4291a;
        try {
            com.aidc.netdetect.a aVarA = com.aidc.netdetect.a.a();
            a aVar = new a();
            aVarA.getClass();
            com.aidc.netdetect.a.c(str, 443, aVar);
            com.aidc.netdetect.a.c("8.8.8.8", 53, new C0042b());
            com.aidc.netdetect.a.c("www.google.com", 80, new c());
            e.b(str, this.f4293c);
        } catch (Throwable th2) {
            ALog.e("anet.ProbeTaskInfo", i.a.a(th2, new StringBuilder("[startProbeTask] error: ")), String.valueOf(th2), new Object[0]);
            e.a aVar2 = this.f4292b;
            ALog.e("anet.ProbeTaskInfo", "[handleProbeTaskFinished] 探测任务完成", null, new Object[0]);
            aVar2.f4302b.countDown();
            e.c(aVar2);
        }
    }
}
