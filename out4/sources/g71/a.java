package g71;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.traffic.sdk.model.AEGTSetupModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import l71.b;
import o71.c;
import o71.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nAEGTraffic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEGTraffic.kt\ncom/aliexpress/traffic/sdk/AEGTraffic\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0073a e = new C0073a();

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    public static volatile a f;

    @Nullable
    public volatile AEGTSetupModel a;

    @Nullable
    public volatile Context b = d.a();

    @Nullable
    public volatile h71.a c;
    public volatile boolean d;

    /* JADX INFO: renamed from: g71.a$a, reason: collision with other inner class name */
    public static final class C0073a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-258147886")) {
                return (a) iSurgeon.surgeon$dispatch("-258147886", new Object[]{this});
            }
            if (a.f == null) {
                synchronized (a.class) {
                    try {
                        if (a.f == null) {
                            a.f = new a();
                        }
                        l lVar = l.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            a aVar = a.f;
            i.c(aVar);
            return aVar;
        }
    }

    @JvmStatic
    @NotNull
    public static final a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1561148938") ? (a) iSurgeon.surgeon$dispatch("1561148938", new Object[0]) : e.a();
    }

    @Nullable
    public final h71.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-376100921") ? (h71.a) iSurgeon.surgeon$dispatch("-376100921", new Object[]{this}) : this.c;
    }

    @Nullable
    public final synchronized Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "985622264")) {
            return (Context) iSurgeon.surgeon$dispatch("985622264", new Object[]{this});
        }
        return d.a();
    }

    @NotNull
    public final synchronized String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "381689440")) {
            return "v1.2.1";
        }
        return (String) iSurgeon.surgeon$dispatch("381689440", new Object[]{this});
    }

    @Nullable
    public final synchronized AEGTSetupModel e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1104302760")) {
            return (AEGTSetupModel) iSurgeon.surgeon$dispatch("1104302760", new Object[]{this});
        }
        return this.a;
    }

    public final synchronized boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "751618606")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("751618606", new Object[]{this})).booleanValue();
        }
        return this.d;
    }

    public final void g(@Nullable h71.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1530347933")) {
            iSurgeon.surgeon$dispatch("1530347933", new Object[]{this, aVar});
            return;
        }
        this.c = aVar;
        Context context = this.b;
        if (context != null) {
            l71.a.c.a().e(context);
        }
    }

    public final synchronized void h(@Nullable AEApp aEApp, @Nullable AEGTSetupModel aEGTSetupModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795077033")) {
            iSurgeon.surgeon$dispatch("-795077033", new Object[]{this, aEApp, aEGTSetupModel});
            return;
        }
        if (!this.d && this.b != null) {
            c.c("TAG", "AEGTraffic setupWithConfig");
            if (aEApp == null) {
                throw new IllegalArgumentException("AEGTraffic setupWithConfig error,context is null");
            }
            this.a = aEGTSetupModel;
            IntentFilter intentFilter = new IntentFilter("com.alibaba.firebase.consent.action");
            Context context = this.b;
            i.c(context);
            l2.a.b(context).c(new BroadcastReceiver() { // from class: com.aliexpress.traffic.sdk.AEGTraffic$setup$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(@Nullable Context context2, @Nullable Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-471709521")) {
                        iSurgeon2.surgeon$dispatch("-471709521", new Object[]{this, context2, intent});
                        return;
                    }
                    if (intent != null && "com.alibaba.firebase.consent.action".equals(intent.getAction())) {
                        boolean booleanExtra = intent.getBooleanExtra("isGranted", false);
                        c.a("TAG", "firebase consent action,isGranted:" + booleanExtra);
                        b.a(booleanExtra);
                    }
                }
            }, intentFilter);
            this.d = true;
        }
    }
}
