package c60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class g {

    public static final class a extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        public a(int i) {
            this.a = i;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1283634564")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1283634564", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.a == ((a) obj).a;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2054834637") ? ((Integer) iSurgeon.surgeon$dispatch("-2054834637", new Object[]{this})).intValue() : this.a;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-26289615") ? (String) iSurgeon.surgeon$dispatch("-26289615", new Object[]{this}) : android.taobao.windvane.webview.c.a(new StringBuilder("InStock(count="), this.a, ')');
        }
    }

    public static final class b extends g {

        @NotNull
        public static final b a = new b();
    }

    public static final class c extends g {

        @NotNull
        public static final c a = new c();
    }

    public static final class d extends g {

        @NotNull
        public static final d a = new d();
    }
}
