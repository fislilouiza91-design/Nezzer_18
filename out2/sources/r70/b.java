package r70;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class b {

    public static final class a extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        public a(int i) {
            this.a = i;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-813013660") ? ((Integer) iSurgeon.surgeon$dispatch("-813013660", new Object[]{this})).intValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1687742716")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1687742716", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.a == ((a) obj).a;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1100377413") ? ((Integer) iSurgeon.surgeon$dispatch("-1100377413", new Object[]{this})).intValue() : this.a;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "331259561") ? (String) iSurgeon.surgeon$dispatch("331259561", new Object[]{this}) : android.taobao.windvane.webview.c.a(new StringBuilder("Choice2(skuQuantity="), this.a, ')');
        }
    }

    /* JADX INFO: renamed from: r70.b$b, reason: collision with other inner class name */
    public static final class C0190b extends b {

        @NotNull
        public static final C0190b a = new C0190b();
    }
}
