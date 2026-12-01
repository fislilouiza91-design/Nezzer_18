package gx;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final i a = new k();

    @NotNull
    public final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public final kotlin.e c = kotlin.f.b(new kv1.a<Handler>() { // from class: com.aliexpress.android.aesearch.category.repo.CategoryRepository$mainHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Handler m358invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1007538493") ? (Handler) iSurgeon.surgeon$dispatch("1007538493", new Object[]{this}) : new Handler(Looper.getMainLooper());
        }
    });

    public static kotlin.l a(e eVar, f fVar, h hVar, d61.f.e eVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686319785")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-1686319785", new Object[]{eVar, fVar, hVar, eVar2});
        }
        kotlin.jvm.internal.i.f(eVar, "this$0");
        kotlin.jvm.internal.i.f(fVar, "$wrapped");
        eVar.a.a(fVar, new d(eVar, hVar));
        return kotlin.l.a;
    }

    public static final Handler b(e eVar) {
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "396795621") ? (Handler) iSurgeon.surgeon$dispatch("396795621", new Object[]{eVar}) : (Handler) eVar.c.getValue();
    }

    public final void c(@NotNull f fVar, @NotNull final h hVar) {
        final f fVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433469782")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-433469782", new Object[]{this, fVar, hVar})).getClass();
            return;
        }
        if (this.b.compareAndSet(false, true)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1868201472")) {
                fVarA = (f) iSurgeon2.surgeon$dispatch("1868201472", new Object[]{this, fVar});
            } else {
                HashMap map = new HashMap(fVar.d());
                String str = (String) map.remove("n");
                if (str != null) {
                    map.put("pageSize", str);
                }
                fVarA = f.a(fVar, i0.i(new Pair[]{new Pair("appId", fVar.c()), new Pair("params", JSON.toJSONString(map))}));
            }
            d61.e.b().b(new d61.f.a() { // from class: gx.c
                public final Object run(d61.f.b bVar) {
                    h hVar2 = hVar;
                    return e.a(this.a, fVarA, hVar2, (d61.f.e) bVar);
                }
            });
        }
    }
}
