package py;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.common.CommonRecommendCoordinator$userBehaviorTracker$1;
import com.aliexpress.android.aesearch.recommend.module.commonwaterfall.usecase.CommonRecommendUserBehaviorTracker$1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.y;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import oy.j;
import py.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;

    @NotNull
    public final CommonRecommendCoordinator$userBehaviorTracker$1 b;

    @NotNull
    public final kv1.a<Long> c;

    @NotNull
    public final ArrayList d;

    @NotNull
    public final ArrayList e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;
        public final long b;
        public final int c;

        public a(int i, long j, @NotNull String str) {
            kotlin.jvm.internal.i.f(str, "productId");
            this.a = str;
            this.b = j;
            this.c = i;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-367794648") ? ((Integer) iSurgeon.surgeon$dispatch("-367794648", new Object[]{this})).intValue() : this.c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1472275696") ? (String) iSurgeon.surgeon$dispatch("1472275696", new Object[]{this}) : this.a;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1440023416") ? ((Long) iSurgeon.surgeon$dispatch("1440023416", new Object[]{this})).longValue() : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "139855269")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("139855269", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "254010204")) {
                return ((Integer) iSurgeon.surgeon$dispatch("254010204", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            long j = this.b;
            return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.c;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1152222248")) {
                return (String) iSurgeon.surgeon$dispatch("1152222248", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ProductRecord(productId=");
            sb.append(this.a);
            sb.append(", timestamp=");
            sb.append(this.b);
            sb.append(", pagePos=");
            return android.taobao.windvane.webview.c.a(sb, this.c, ')');
        }
    }

    public i(boolean z, CommonRecommendCoordinator$userBehaviorTracker$1 commonRecommendCoordinator$userBehaviorTracker$1) {
        CommonRecommendUserBehaviorTracker$1 commonRecommendUserBehaviorTracker$1 = CommonRecommendUserBehaviorTracker$1.INSTANCE;
        kotlin.jvm.internal.i.f(commonRecommendUserBehaviorTracker$1, "clock");
        this.a = z;
        this.b = commonRecommendCoordinator$userBehaviorTracker$1;
        this.c = commonRecommendUserBehaviorTracker$1;
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1894295523")) {
            iSurgeon.surgeon$dispatch("-1894295523", new Object[]{this});
        } else {
            this.d.clear();
            this.e.clear();
        }
    }

    @NotNull
    public final j b() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "799618318")) {
            return (j) iSurgeon.surgeon$dispatch("799618318", new Object[]{this});
        }
        if (!this.a) {
            return new j((String) null, 7, (Map) null);
        }
        try {
            obj = Result.constructor-impl(this.b.invoke());
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = InitSecurityBridge.BLANK_STRING;
        }
        String str = (String) obj;
        MapBuilder mapBuilder = new MapBuilder();
        String strE = e(this.d);
        if (strE != null) {
        }
        String strE2 = e(this.e);
        if (strE2 != null) {
            mapBuilder.put("prePageExposureProducts", strE2);
        }
        return new j(str, 4, mapBuilder.build());
    }

    public final void c(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "60465382")) {
            iSurgeon.surgeon$dispatch("60465382", new Object[]{this, str, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(str, "productId");
        if (!this.a || str.length() <= 0) {
            return;
        }
        this.d.add(new a(i, ((Number) this.c.invoke()).longValue(), str));
    }

    public final void d(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "986002417")) {
            iSurgeon.surgeon$dispatch("986002417", new Object[]{this, str, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(str, "productId");
        if (!this.a || str.length() <= 0) {
            return;
        }
        this.e.add(new a(i, ((Number) this.c.invoke()).longValue(), str));
    }

    public final String e(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "457084133")) {
            return (String) iSurgeon.surgeon$dispatch("457084133", new Object[]{this, arrayList});
        }
        ArrayList arrayList2 = !arrayList.isEmpty() ? arrayList : null;
        if (arrayList2 != null) {
            return y.N(arrayList2, ";", (String) null, (String) null, new l<a, CharSequence>() { // from class: com.aliexpress.android.aesearch.recommend.module.commonwaterfall.usecase.CommonRecommendUserBehaviorTracker$serialize$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final CharSequence invoke(@NotNull i.a aVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1149137273")) {
                        return (CharSequence) iSurgeon2.surgeon$dispatch("1149137273", new Object[]{this, aVar});
                    }
                    kotlin.jvm.internal.i.f(aVar, "it");
                    return aVar.b() + ',' + aVar.c() + ',' + aVar.a();
                }
            }, 30);
        }
        return null;
    }
}
