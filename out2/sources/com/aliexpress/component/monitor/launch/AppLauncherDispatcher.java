package com.aliexpress.component.monitor.launch;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AppLauncherDispatcher implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AppLauncherDispatcher a = new AppLauncherDispatcher();

    @NotNull
    public static final ArrayList<f> b = new ArrayList<>();

    @Override // com.aliexpress.component.monitor.launch.f
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788660562")) {
            iSurgeon.surgeon$dispatch("1788660562", new Object[]{this});
        } else {
            h(new l<f, kotlin.l>() { // from class: com.aliexpress.component.monitor.launch.AppLauncherDispatcher$onSplashEnd$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((f) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull f fVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1583481629")) {
                        iSurgeon2.surgeon$dispatch("1583481629", new Object[]{this, fVar});
                    } else {
                        i.f(fVar, "it");
                        fVar.a();
                    }
                }
            });
        }
    }

    @Override // com.aliexpress.component.monitor.launch.f
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100414558")) {
            iSurgeon.surgeon$dispatch("-100414558", new Object[]{this});
        } else {
            h(new l<f, kotlin.l>() { // from class: com.aliexpress.component.monitor.launch.AppLauncherDispatcher$onFullScreenAdStart$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((f) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull f fVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1780582963")) {
                        iSurgeon2.surgeon$dispatch("-1780582963", new Object[]{this, fVar});
                    } else {
                        i.f(fVar, "it");
                        fVar.b();
                    }
                }
            });
        }
    }

    @Override // com.aliexpress.component.monitor.launch.f
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "560121963")) {
            iSurgeon.surgeon$dispatch("560121963", new Object[]{this});
        } else {
            h(new l<f, kotlin.l>() { // from class: com.aliexpress.component.monitor.launch.AppLauncherDispatcher$onSplashStart$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((f) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull f fVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1222738460")) {
                        iSurgeon2.surgeon$dispatch("-1222738460", new Object[]{this, fVar});
                    } else {
                        i.f(fVar, "it");
                        fVar.c();
                    }
                }
            });
        }
    }

    @Override // com.aliexpress.component.monitor.launch.f
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-750571447")) {
            iSurgeon.surgeon$dispatch("-750571447", new Object[]{this});
        } else {
            h(new l<f, kotlin.l>() { // from class: com.aliexpress.component.monitor.launch.AppLauncherDispatcher$onFullScreenAdEnd$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((f) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull f fVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "23126342")) {
                        iSurgeon2.surgeon$dispatch("23126342", new Object[]{this, fVar});
                    } else {
                        i.f(fVar, "it");
                        fVar.d();
                    }
                }
            });
        }
    }

    @Override // com.aliexpress.component.monitor.launch.f
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-521635366")) {
            iSurgeon.surgeon$dispatch("-521635366", new Object[]{this});
        } else {
            h(new l<f, kotlin.l>() { // from class: com.aliexpress.component.monitor.launch.AppLauncherDispatcher$onApplicationCreate$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((f) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull f fVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1882958485")) {
                        iSurgeon2.surgeon$dispatch("1882958485", new Object[]{this, fVar});
                    } else {
                        i.f(fVar, "it");
                        fVar.e();
                    }
                }
            });
        }
    }

    @Override // com.aliexpress.component.monitor.launch.f
    public final void f(final int i, @NotNull final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224306981")) {
            iSurgeon.surgeon$dispatch("224306981", new Object[]{this, str, Integer.valueOf(i)});
            return;
        }
        i.f(str, "pageName");
        synchronized (this) {
            a.h(new l<f, kotlin.l>() { // from class: com.aliexpress.component.monitor.launch.AppLauncherDispatcher$onApmPageLoaded$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((f) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull f fVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2082269416")) {
                        iSurgeon2.surgeon$dispatch("2082269416", new Object[]{this, fVar});
                    } else {
                        i.f(fVar, "it");
                        fVar.f(i, str);
                    }
                }
            });
            kotlin.l lVar = kotlin.l.a;
        }
    }

    public final void g(@NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-676207176")) {
            iSurgeon.surgeon$dispatch("-676207176", new Object[]{this, eVar});
            return;
        }
        synchronized (this) {
            try {
                ArrayList<f> arrayList = b;
                if (!arrayList.contains(eVar)) {
                    arrayList.add(eVar);
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(l<? super f, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353917457")) {
            iSurgeon.surgeon$dispatch("-353917457", new Object[]{this, lVar});
            return;
        }
        Iterator<f> it = b.iterator();
        while (it.hasNext()) {
            lVar.invoke(it.next());
        }
    }

    public final void i(@NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017183553")) {
            iSurgeon.surgeon$dispatch("-1017183553", new Object[]{this, eVar});
        } else {
            synchronized (this) {
                b.remove(eVar);
            }
        }
    }
}
