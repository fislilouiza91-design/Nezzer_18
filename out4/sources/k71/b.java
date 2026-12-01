package k71;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmField
    @NotNull
    public static final b b = new b("firebase_transaction_id");

    @JvmField
    @NotNull
    public static final b c = new b("firebase_currency");

    @JvmField
    @NotNull
    public static final b d = new b("firebase_value");

    @JvmField
    @NotNull
    public static final b e = new b("firebase_method");

    @JvmField
    @NotNull
    public static final b f = new b("firebase_items");

    @JvmField
    @NotNull
    public static final b g = new b("firebase_item_id");

    @JvmField
    @NotNull
    public static final b h = new b("firebase_item_name");

    @NotNull
    public final String a;

    public b(String str) {
        this.a = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "901411184") ? (String) iSurgeon.surgeon$dispatch("901411184", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997785542")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1997785542", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        i.d(obj, "null cannot be cast to non-null type com.aliexpress.traffic.sdk.event.AEGTParamKey");
        return i.a(this.a, ((b) obj).a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-267395599") ? ((Integer) iSurgeon.surgeon$dispatch("-267395599", new Object[]{this})).intValue() : this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-690133453") ? (String) iSurgeon.surgeon$dispatch("-690133453", new Object[]{this}) : this.a;
    }
}
