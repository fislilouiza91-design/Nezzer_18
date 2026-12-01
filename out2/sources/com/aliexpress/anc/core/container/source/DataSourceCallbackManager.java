package com.aliexpress.anc.core.container.source;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpresshd.home.ui.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dt.b;
import dt.c;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DataSourceCallbackManager implements c, b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a = new ArrayList();

    @NotNull
    public final ArrayList b = new ArrayList();

    @NotNull
    public final ArrayList c = new ArrayList();

    @NotNull
    public final e d = f.b(new a<Handler>() { // from class: com.aliexpress.anc.core.container.source.DataSourceCallbackManager$mainHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Handler m83invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-307151110") ? (Handler) iSurgeon.surgeon$dispatch("-307151110", new Object[]{this}) : new Handler(Looper.getMainLooper());
        }
    });

    public static void c(DataSourceCallbackManager dataSourceCallbackManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026512865")) {
            iSurgeon.surgeon$dispatch("-2026512865", new Object[]{dataSourceCallbackManager});
        } else {
            i.f(dataSourceCallbackManager, "this$0");
            dataSourceCallbackManager.d();
        }
    }

    @Override // dt.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "325637344")) {
            iSurgeon.surgeon$dispatch("325637344", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
        arrayList.clear();
    }

    @Override // dt.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "896853703")) {
            iSurgeon.surgeon$dispatch("896853703", new Object[]{this});
        } else if (i.a(Looper.getMainLooper(), Looper.myLooper())) {
            d();
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "1827298914") ? (Handler) iSurgeon2.surgeon$dispatch("1827298914", new Object[]{this}) : (Handler) this.d.getValue()).post(new q(this, 1));
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-512233454")) {
            iSurgeon.surgeon$dispatch("-512233454", new Object[]{this});
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((c) it.next()).b();
        }
        ArrayList arrayList = this.b;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((c) it2.next()).b();
        }
        arrayList.clear();
    }

    public final void e(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975199149")) {
            iSurgeon.surgeon$dispatch("-1975199149", new Object[]{this, cVar});
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    public final void f(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-321239914")) {
            iSurgeon.surgeon$dispatch("-321239914", new Object[]{this, bVar});
            return;
        }
        ArrayList arrayList = this.c;
        if (arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
    }
}
