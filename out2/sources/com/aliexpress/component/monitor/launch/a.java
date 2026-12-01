package com.aliexpress.component.monitor.launch;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t90.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static boolean b;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final ConcurrentLinkedQueue<b> c = new ConcurrentLinkedQueue<>();

    public final void a(@NotNull h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-252740718")) {
            iSurgeon.surgeon$dispatch("-252740718", new Object[]{this, hVar});
            return;
        }
        ConcurrentLinkedQueue<b> concurrentLinkedQueue = c;
        if (concurrentLinkedQueue.contains(hVar)) {
            return;
        }
        concurrentLinkedQueue.add(hVar);
    }

    public final void b(@Nullable final Activity activity, final int i, @NotNull final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1264433270")) {
            iSurgeon.surgeon$dispatch("1264433270", new Object[]{this, Integer.valueOf(i), str, activity});
            return;
        }
        i.f(str, "msg");
        l<b, kotlin.l> lVar = new l<b, kotlin.l>() { // from class: com.aliexpress.component.monitor.launch.AELauncherManager$dispatchLaunchNode$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((b) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1299232691")) {
                    iSurgeon2.surgeon$dispatch("-1299232691", new Object[]{this, bVar});
                } else {
                    i.f(bVar, "it");
                    bVar.a(i, str, activity);
                }
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2032054830")) {
            iSurgeon2.surgeon$dispatch("2032054830", new Object[]{this, lVar});
            return;
        }
        for (b bVar : c) {
            i.e(bVar, "it");
            lVar.invoke(bVar);
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1588470380") ? ((Boolean) iSurgeon.surgeon$dispatch("-1588470380", new Object[]{this})).booleanValue() : b;
    }

    public final void d(@NotNull h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "32116745")) {
            iSurgeon.surgeon$dispatch("32116745", new Object[]{this, hVar});
            return;
        }
        synchronized (this) {
            try {
                ConcurrentLinkedQueue<b> concurrentLinkedQueue = c;
                if (!concurrentLinkedQueue.isEmpty()) {
                    concurrentLinkedQueue.remove(hVar);
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "325302994")) {
            iSurgeon.surgeon$dispatch("325302994", new Object[]{this, Boolean.TRUE});
        } else {
            b = true;
        }
    }
}
