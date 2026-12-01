package r70;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class b {

    public static final class a extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f67095a;

        public a(int i12) {
            this.f67095a = i12;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-813013660") ? ((Integer) iSurgeon.surgeon$dispatch("-813013660", new Object[]{this})).intValue() : this.f67095a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1687742716")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1687742716", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f67095a == ((a) obj).f67095a;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1100377413") ? ((Integer) iSurgeon.surgeon$dispatch("-1100377413", new Object[]{this})).intValue() : this.f67095a;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "331259561") ? (String) iSurgeon.surgeon$dispatch("331259561", new Object[]{this}) : android.taobao.windvane.webview.c.a(new StringBuilder("Choice2(skuQuantity="), this.f67095a, ')');
        }
    }

    /* JADX INFO: renamed from: r70.b$b, reason: collision with other inner class name */
    public static final class C0885b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0885b f67096a = new C0885b();
    }
}
