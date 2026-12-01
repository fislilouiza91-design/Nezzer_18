package jw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f57293a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1169745577") ? (d) iSurgeon.surgeon$dispatch("-1169745577", new Object[]{this}) : new d();
        }
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "881428164") ? (String) iSurgeon.surgeon$dispatch("881428164", new Object[]{this}) : "aliexpress://coin-center";
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-248237470") ? (String) iSurgeon.surgeon$dispatch("-248237470", new Object[]{this}) : "aliexpress://pig";
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1500782875")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1500782875", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            ((d) obj).getClass();
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1800127332")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1800127332", new Object[]{this})).intValue();
        }
        return -275771432;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1832047336") ? (String) iSurgeon.surgeon$dispatch("1832047336", new Object[]{this}) : "TopBarConfig(coinCenterDefaultUrl=aliexpress://coin-center, pigDefaultUrl=aliexpress://pig, messageCenterUrl=aliexpress://message_center)";
    }
}
