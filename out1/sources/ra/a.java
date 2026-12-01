package ra;

import android.os.Handler;
import android.os.Looper;
import ba0.h;
import com.alibaba.aliexpress.android.search.core.net.datasource.net.ResultException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.prefetch.html.d;
import oa.e;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oa.a f15634a;

    public a(oa.a aVar) {
        this.f15634a = aVar;
    }

    public static void a(oa.a aVar, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298908574")) {
            iSurgeon.surgeon$dispatch("298908574", new Object[]{aVar, eVar});
        } else {
            aVar.b(eVar.b());
        }
    }

    public static void b(oa.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286060995")) {
            iSurgeon.surgeon$dispatch("286060995", new Object[]{aVar});
        } else {
            aVar.a();
        }
    }

    public final void c(@Nullable ResultException resultException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138440413")) {
            iSurgeon.surgeon$dispatch("-1138440413", new Object[]{this, resultException});
        } else {
            new Handler(Looper.getMainLooper()).post(new h(this.f15634a, 4));
        }
    }

    public final void d(Object obj) {
        e eVar = (e) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606858587")) {
            iSurgeon.surgeon$dispatch("606858587", new Object[]{this, eVar});
            return;
        }
        oa.a aVar = this.f15634a;
        if (eVar != null) {
            new Handler(Looper.getMainLooper()).post(new d(aVar, eVar, 3));
        }
    }
}
