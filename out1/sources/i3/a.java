package i3;

import anet.channel.util.ALog;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements ALog.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f13866a = false;

    /* JADX INFO: renamed from: i3.a$a, reason: collision with other inner class name */
    public class RunnableC0135a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f13867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f13868b;

        public RunnableC0135a(String str, String str2) {
            this.f13867a = str;
            this.f13868b = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdapterForTLog.logd(this.f13867a, this.f13868b);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f13869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f13870b;

        public b(String str, String str2) {
            this.f13869a = str;
            this.f13870b = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdapterForTLog.logi(this.f13869a, this.f13870b);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f13871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f13872b;

        public c(String str, String str2) {
            this.f13871a = str;
            this.f13872b = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdapterForTLog.logw(this.f13871a, this.f13872b);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f13873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f13874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Throwable f13875c;

        public d(String str, String str2, Throwable th2) {
            this.f13873a = str;
            this.f13874b = str2;
            this.f13875c = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdapterForTLog.logw(this.f13873a, this.f13874b, this.f13875c);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f13876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f13877b;

        public e(String str, String str2) {
            this.f13876a = str;
            this.f13877b = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdapterForTLog.loge(this.f13876a, this.f13877b);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f13878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f13879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Throwable f13880c;

        public f(String str, String str2, Throwable th2) {
            this.f13878a = str;
            this.f13879b = str2;
            this.f13880c = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdapterForTLog.loge(this.f13878a, this.f13879b, this.f13880c);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    public static void b(String str, String str2, String str3) {
        byte b10;
        if (f13866a) {
            return;
        }
        try {
            if (anet.channel.b.s1()) {
                int iHashCode = str.hashCode();
                if (iHashCode != 100) {
                    if (iHashCode != 101) {
                        if (iHashCode != 105) {
                            if (iHashCode == 119 && str.equals(AHESnapshotModel.KEY_W)) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                        } else if (str.equals("i")) {
                            b10 = 1;
                        } else {
                            b10 = -1;
                        }
                    } else if (str.equals("e")) {
                        b10 = 3;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals("d")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
                if (b10 == 0) {
                    System.out.println("[D] " + str2 + " " + str3);
                    return;
                }
                if (b10 == 1) {
                    System.out.println("[I] " + str2 + " " + str3);
                    return;
                }
                if (b10 == 2) {
                    System.out.println("[W] " + str2 + " " + str3);
                    return;
                }
                if (b10 != 3) {
                    return;
                }
                System.out.println("[E] " + str2 + " " + str3);
            }
        } catch (Throwable unused) {
            f13866a = true;
        }
    }

    @Override // anet.channel.util.ALog.a
    public final void a(String str, String str2, Throwable th2) {
        b(AHESnapshotModel.KEY_W, str, str2);
        if (anet.channel.b.Z()) {
            return;
        }
        if (anet.channel.b.r1()) {
            t3.b.d(new d(str, str2, th2));
        } else {
            AdapterForTLog.logw(str, str2, th2);
        }
    }

    @Override // anet.channel.util.ALog.a
    public final void d(String str, String str2) {
        b("d", str, str2);
        if (anet.channel.b.Z()) {
            return;
        }
        if (anet.channel.b.r1()) {
            t3.b.d(new RunnableC0135a(str, str2));
        } else {
            AdapterForTLog.logd(str, str2);
        }
    }

    @Override // anet.channel.util.ALog.a
    public final void e(String str, String str2) {
        b("e", str, str2);
        if (anet.channel.b.Z()) {
            return;
        }
        if (anet.channel.b.r1()) {
            t3.b.d(new e(str, str2));
        } else {
            AdapterForTLog.loge(str, str2);
        }
    }

    @Override // anet.channel.util.ALog.a
    public final void i(String str, String str2) {
        b("i", str, str2);
        if (anet.channel.b.Z()) {
            return;
        }
        if (anet.channel.b.r1()) {
            t3.b.d(new b(str, str2));
        } else {
            AdapterForTLog.logi(str, str2);
        }
    }

    @Override // anet.channel.util.ALog.a
    public final void w(String str, String str2) {
        b(AHESnapshotModel.KEY_W, str, str2);
        if (anet.channel.b.Z()) {
            return;
        }
        if (anet.channel.b.r1()) {
            t3.b.d(new c(str, str2));
        } else {
            AdapterForTLog.logw(str, str2);
        }
    }

    @Override // anet.channel.util.ALog.a
    public final void e(String str, String str2, Throwable th2) {
        b("e", str, str2);
        if (anet.channel.b.Z()) {
            return;
        }
        if (anet.channel.b.r1()) {
            t3.b.d(new f(str, str2, th2));
        } else {
            AdapterForTLog.loge(str, str2, th2);
        }
    }
}
