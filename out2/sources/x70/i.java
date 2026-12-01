package x70;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class i<T> {

    public static final class a extends i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Exception a;

        public a(@NotNull Exception exc) {
            this.a = exc;
        }

        @NotNull
        public final Throwable a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1643773463") ? (Throwable) iSurgeon.surgeon$dispatch("-1643773463", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1509547817")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1509547817", new Object[]{this, obj})).booleanValue();
            }
            return this == obj || ((obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a));
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-284908914") ? ((Integer) iSurgeon.surgeon$dispatch("-284908914", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1560334134")) {
                return (String) iSurgeon.surgeon$dispatch("1560334134", new Object[]{this});
            }
            return "Failure(error=" + this.a + ')';
        }
    }

    public static final class b<T> extends i<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final JSONObject a;

        public b(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        public final T a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-497772603") ? (T) iSurgeon.surgeon$dispatch("-497772603", new Object[]{this}) : (T) this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1445785854")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1445785854", new Object[]{this, obj})).booleanValue();
            }
            return this == obj || ((obj instanceof b) && kotlin.jvm.internal.i.a(this.a, ((b) obj).a));
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-318332747")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-318332747", new Object[]{this})).intValue();
            }
            JSONObject jSONObject = this.a;
            if (jSONObject == null) {
                return 0;
            }
            return jSONObject.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1313602577") ? (String) iSurgeon.surgeon$dispatch("-1313602577", new Object[]{this}) : android.taobao.windvane.webview.c.b(new StringBuilder("Success(data="), this.a, ')');
        }
    }
}
