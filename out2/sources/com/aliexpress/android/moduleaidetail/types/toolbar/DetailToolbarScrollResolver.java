package com.aliexpress.android.moduleaidetail.types.toolbar;

import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.ranges.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DetailToolbarScrollResolver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final DetailToolbarScrollResolver a = new DetailToolbarScrollResolver();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/types/toolbar/DetailToolbarScrollResolver$SearchBarImplementation;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "LEGACY", "UNIFIED", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum SearchBarImplementation {
        LEGACY,
        UNIFIED
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;
        public final float b;
        public final float c;

        public a(float f, float f2, int i) {
            this.a = i;
            this.b = f;
            this.c = f2;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1370649218") ? ((Integer) iSurgeon.surgeon$dispatch("-1370649218", new Object[]{this})).intValue() : this.a;
        }

        public final float b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-203088314") ? ((Float) iSurgeon.surgeon$dispatch("-203088314", new Object[]{this})).floatValue() : this.c;
        }

        public final float c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "640727564") ? ((Float) iSurgeon.surgeon$dispatch("640727564", new Object[]{this})).floatValue() : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "144252070")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("144252070", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && Float.valueOf(this.b).equals(Float.valueOf(aVar.b)) && Float.valueOf(this.c).equals(Float.valueOf(aVar.c));
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1571873699") ? ((Integer) iSurgeon.surgeon$dispatch("-1571873699", new Object[]{this})).intValue() : Float.floatToIntBits(this.c) + ((Float.floatToIntBits(this.b) + (this.a * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1288523079")) {
                return (String) iSurgeon.surgeon$dispatch("1288523079", new Object[]{this});
            }
            return "Alphas(backgroundAlpha=" + this.a + ", searchBarAlpha=" + this.b + ", iconAlpha=" + this.c + ')';
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final boolean a;
        public final boolean b;

        public b(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-691566468") ? ((Boolean) iSurgeon.surgeon$dispatch("-691566468", new Object[]{this})).booleanValue() : this.b;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2051497281") ? ((Boolean) iSurgeon.surgeon$dispatch("2051497281", new Object[]{this})).booleanValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1451282807")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1451282807", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v6 */
        public final int hashCode() {
            ?? r1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-438086592")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-438086592", new Object[]{this})).intValue();
            }
            boolean z = this.a;
            if (z) {
                r1 = z;
                r1 = 1;
            }
            r1 = z;
            int i = r1 * 31;
            boolean z2 = this.b;
            return i + (z2 ? 1 : z2);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-928417852")) {
                return (String) iSurgeon.surgeon$dispatch("-928417852", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Visibility(searchBoxVisible=");
            sb.append(this.a);
            sb.append(", magnifierVisible=");
            return c.c(sb, this.b, ')');
        }
    }

    public final int a(int i, int i2) {
        int i3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467852092")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1467852092", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        return (i2 > 0 && (i3 = (i * CommonSearchBar.STROKE_ALPHA_OPAQUE) / i2) <= 255) ? i3 : CommonSearchBar.STROKE_ALPHA_OPAQUE;
    }

    public final int b(int i, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970792423")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1970792423", new Object[]{this, Integer.valueOf(i), 200, Boolean.valueOf(z), Boolean.valueOf(z2)})).intValue();
        }
        if (!z || z2) {
            return 200;
        }
        return i;
    }

    @NotNull
    public final a c(int i, boolean z) {
        float f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476105553")) {
            return (a) iSurgeon.surgeon$dispatch("-476105553", new Object[]{this, Integer.valueOf(i), 200, Boolean.valueOf(z)});
        }
        if (!z) {
            return new a(1.0f, 1.0f, a(i, 100));
        }
        int iA = a(i, 200);
        if (i < 100) {
            int i2 = 255 - (iA * 2);
            f = (i2 >= 0 ? i2 : 0) / 255.0f;
        } else {
            float f2 = 100;
            f = (i - f2) / f2;
        }
        return new a(iA / 255.0f, f, iA);
    }

    @NotNull
    public final SearchBarImplementation d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-185241285")) {
            return (SearchBarImplementation) iSurgeon.surgeon$dispatch("-185241285", new Object[]{this, Boolean.valueOf(z)});
        }
        return z ? SearchBarImplementation.LEGACY : SearchBarImplementation.UNIFIED;
    }

    public final float e(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1032558082") ? ((Float) iSurgeon.surgeon$dispatch("-1032558082", new Object[]{this, Integer.valueOf(i), 100})).floatValue() : h.a(i / 100, 1.0f);
    }

    @NotNull
    public final b f(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1158540149")) {
            return (b) iSurgeon.surgeon$dispatch("1158540149", new Object[]{this, Integer.valueOf(i), 100, Boolean.valueOf(z)});
        }
        if (!z) {
            return new b(true, false);
        }
        boolean z2 = i >= 100;
        return new b(z2, !z2);
    }

    public final boolean g(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1953518530") ? ((Boolean) iSurgeon.surgeon$dispatch("-1953518530", new Object[]{this, Boolean.valueOf(z)})).booleanValue() : z;
    }

    public final boolean h(boolean z, boolean z2, boolean z3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1495466311")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1495466311", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)})).booleanValue();
        }
        if (z) {
            return z2;
        }
        return !z3 || z2;
    }

    public final boolean i(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-737929678")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-737929678", new Object[]{this, Integer.valueOf(i), 200})).booleanValue();
        }
        return i >= 0 && i <= 200;
    }

    public final boolean j(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-14484425") ? ((Boolean) iSurgeon.surgeon$dispatch("-14484425", new Object[]{this, Boolean.valueOf(z)})).booleanValue() : !z;
    }
}
