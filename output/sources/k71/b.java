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

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final b f57609b = new b("firebase_transaction_id");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final b f57610c = new b("firebase_currency");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final b f57611d = new b("firebase_value");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final b f57612e = new b("firebase_method");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final b f57613f = new b("firebase_items");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final b f57614g = new b("firebase_item_id");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final b f57615h = new b("firebase_item_name");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f57616a;

    public b(String str) {
        this.f57616a = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "901411184") ? (String) iSurgeon.surgeon$dispatch("901411184", new Object[]{this}) : this.f57616a;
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
        return i.a(this.f57616a, ((b) obj).f57616a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-267395599") ? ((Integer) iSurgeon.surgeon$dispatch("-267395599", new Object[]{this})).intValue() : this.f57616a.hashCode();
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-690133453") ? (String) iSurgeon.surgeon$dispatch("-690133453", new Object[]{this}) : this.f57616a;
    }
}
