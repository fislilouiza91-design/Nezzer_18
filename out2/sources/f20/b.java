package f20;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x40.e;
import zq0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public e20.b a;

    @Nullable
    public ContextThemeWrapper b;

    @NotNull
    public final View a(@Nullable ContextWrapper contextWrapper, int i, @NotNull w40.a aVar) {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-312736772")) {
            return (View) iSurgeon.surgeon$dispatch("-312736772", new Object[]{this, contextWrapper, Integer.valueOf(i), aVar, Boolean.FALSE});
        }
        if (!(contextWrapper instanceof Application)) {
            View viewA = aVar.a(contextWrapper);
            e20.b bVar = this.a;
            if (bVar != null) {
                bVar.onInflateFinished(i, viewA);
            }
            i.e(viewA, "view");
            return viewA;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2019658285")) {
            context = (ContextWrapper) iSurgeon2.surgeon$dispatch("2019658285", new Object[]{this, contextWrapper});
        } else {
            if (this.b == null) {
                this.b = e.a.X() ? new j(contextWrapper) : new ContextThemeWrapper(contextWrapper, 2131951706);
            }
            context = this.b;
        }
        View viewA2 = aVar.a(context);
        e20.b bVar2 = this.a;
        if (bVar2 != null) {
            bVar2.onInflateFinished(i, viewA2);
        }
        i.e(viewA2, "view");
        return viewA2;
    }

    public final void b(@Nullable e20.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775069590")) {
            iSurgeon.surgeon$dispatch("-1775069590", new Object[]{this, bVar});
        } else {
            this.a = bVar;
        }
    }
}
