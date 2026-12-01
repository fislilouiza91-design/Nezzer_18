package af0;

import android.graphics.Bitmap;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Bitmap f522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f523b;

    public c(@NotNull Bitmap bitmap, float f12) {
        this.f522a = bitmap;
        this.f523b = f12;
    }

    public final float a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-15009453") ? ((Float) iSurgeon.surgeon$dispatch("-15009453", new Object[]{this})).floatValue() : this.f523b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1745785776")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1745785776", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.f522a, cVar.f522a) && Float.valueOf(this.f523b).equals(Float.valueOf(cVar.f523b));
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1206392985") ? ((Integer) iSurgeon.surgeon$dispatch("-1206392985", new Object[]{this})).intValue() : Float.floatToIntBits(this.f523b) + (this.f522a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-603539587")) {
            return (String) iSurgeon.surgeon$dispatch("-603539587", new Object[]{this});
        }
        return "BinaryResult(bitmap=" + this.f522a + ", whiteRatio=" + this.f523b + ')';
    }
}
