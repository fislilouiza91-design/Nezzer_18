package n90;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import kotlin.collections.o;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z0.c;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public TrackingFragment.c a;

    @NotNull
    public final a b = new a();

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @NotNull
        public final c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
            TrackingFragment.c cVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1899773497")) {
                return (c) iSurgeon.surgeon$dispatch("-1899773497", new Object[]{this, Integer.valueOf(i), aVar, objArr});
            }
            if (i == 3005) {
                b bVar = b.this;
                try {
                    Object objP = o.p(0, objArr);
                    JSONObject object = JSON.parseObject(objP instanceof String ? (String) objP : null);
                    if (i.a(object != null ? object.getString("event") : null, "AETrackingPageRefresh") && (cVar = bVar.a) != null) {
                        cVar.a();
                    }
                    return new c(true);
                } catch (Throwable th) {
                    Throwable thA = s6.a.a(th);
                    if (thA != null) {
                        thA.getMessage();
                    }
                }
            }
            return new c(false);
        }
    }

    public final void a(@NotNull TrackingFragment.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "316217927")) {
            iSurgeon.surgeon$dispatch("316217927", new Object[]{this, cVar});
        } else {
            this.a = cVar;
            d.c().a(this.b);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2017587380")) {
            iSurgeon.surgeon$dispatch("-2017587380", new Object[]{this});
        } else {
            d.c().f(this.b);
            this.a = null;
        }
    }
}
