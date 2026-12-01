package b00;

import android.taobao.windvane.webview.c;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0006a d = new C0006a();

    @NotNull
    public static final a e = new a(0, InitSecurityBridge.BLANK_STRING, 0);
    public final int a;

    @NotNull
    public final String b;
    public final int c;

    /* JADX INFO: renamed from: b00.a$a, reason: collision with other inner class name */
    public static final class C0006a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "176539133") ? (a) iSurgeon.surgeon$dispatch("176539133", new Object[]{this}) : a.e;
        }
    }

    public a(int i, @NotNull String str, int i2) {
        i.f(str, "dayKey");
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1667962934") ? ((Integer) iSurgeon.surgeon$dispatch("-1667962934", new Object[]{this})).intValue() : this.c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-831970631") ? (String) iSurgeon.surgeon$dispatch("-831970631", new Object[]{this}) : this.b;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-224269905") ? ((Integer) iSurgeon.surgeon$dispatch("-224269905", new Object[]{this})).intValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523284043")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("523284043", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && i.a(this.b, aVar.b) && this.c == aVar.c;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "532715522") ? ((Integer) iSurgeon.surgeon$dispatch("532715522", new Object[]{this})).intValue() : d1.a(this.a * 31, 31, this.b) + this.c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153612354")) {
            return (String) iSurgeon.surgeon$dispatch("153612354", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CouponFloorFatigueRecord(total=");
        sb.append(this.a);
        sb.append(", dayKey=");
        sb.append(this.b);
        sb.append(", dayCount=");
        return c.a(sb, this.c, ')');
    }
}
