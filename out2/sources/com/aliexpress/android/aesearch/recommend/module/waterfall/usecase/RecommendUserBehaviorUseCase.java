package com.aliexpress.android.aesearch.recommend.module.waterfall.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RecommendUserBehaviorUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a<b> a = new a<>();

    @NotNull
    public static final a<b> b = new a<>();

    public static final class a<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ArrayDeque<T> a = new ArrayDeque<>(40);

        public final synchronized void a(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "9834517")) {
                iSurgeon.surgeon$dispatch("9834517", new Object[]{this, bVar});
                return;
            }
            if (this.a.size() >= 40) {
                this.a.pollFirst();
            }
            this.a.addLast(bVar);
        }

        @NotNull
        public final synchronized List<T> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2085359685")) {
                return (List) iSurgeon.surgeon$dispatch("-2085359685", new Object[]{this});
            }
            return y.i0(this.a);
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;
        public final long b;
        public final int c;

        public b(int i, long j, @NotNull String str) {
            i.f(str, "productId");
            this.a = str;
            this.b = j;
            this.c = i;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1215452687")) {
                return (String) iSurgeon.surgeon$dispatch("1215452687", new Object[]{this});
            }
            return this.a + ',' + this.b + ',' + this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-608457702")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-608457702", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-783871023")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-783871023", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            long j = this.b;
            return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.c;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-570643373")) {
                return (String) iSurgeon.surgeon$dispatch("-570643373", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ProductItem(productId=");
            sb.append(this.a);
            sb.append(", timestamp=");
            sb.append(this.b);
            sb.append(", pageIndex=");
            return android.taobao.windvane.webview.c.a(sb, this.c, ')');
        }
    }

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-816506348")) {
            return (Map) iSurgeon.surgeon$dispatch("-816506348", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strN = y.N(a.b(), ";", (String) null, (String) null, new l<b, CharSequence>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.RecommendUserBehaviorUseCase$buildParams$exposureStr$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CharSequence invoke(@NotNull RecommendUserBehaviorUseCase.b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-634389694")) {
                    return (CharSequence) iSurgeon2.surgeon$dispatch("-634389694", new Object[]{this, bVar});
                }
                i.f(bVar, "it");
                return bVar.a();
            }
        }, 30);
        if (strN.length() > 0) {
            linkedHashMap.put("prePageExposureProducts", strN);
        }
        String strN2 = y.N(b.b(), ";", (String) null, (String) null, new l<b, CharSequence>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.RecommendUserBehaviorUseCase$buildParams$clickStr$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CharSequence invoke(@NotNull RecommendUserBehaviorUseCase.b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1421185899")) {
                    return (CharSequence) iSurgeon2.surgeon$dispatch("-1421185899", new Object[]{this, bVar});
                }
                i.f(bVar, "it");
                return bVar.a();
            }
        }, 30);
        if (strN2.length() > 0) {
            linkedHashMap.put("prePageClickProducts", strN2);
        }
        return linkedHashMap;
    }

    public final void b(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519101007")) {
            iSurgeon.surgeon$dispatch("-1519101007", new Object[]{this, str, Integer.valueOf(i)});
            return;
        }
        i.f(str, "productId");
        if (str.length() == 0) {
            return;
        }
        b.a(new b(i, System.currentTimeMillis(), str));
    }

    public final void c(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214597306")) {
            iSurgeon.surgeon$dispatch("-214597306", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            if (str.length() == 0) {
                return;
            }
            a.a(new b(i, System.currentTimeMillis(), str));
        }
    }
}
