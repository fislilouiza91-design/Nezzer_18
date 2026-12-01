package mx;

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
    public static final C0166a d = new C0166a();

    @NotNull
    public static final a e = new a(0, InitSecurityBridge.BLANK_STRING, 0);
    public final int a;

    @NotNull
    public final String b;
    public final int c;

    /* JADX INFO: renamed from: mx.a$a, reason: collision with other inner class name */
    public static final class C0166a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "255880504") ? (a) iSurgeon.surgeon$dispatch("255880504", new Object[]{this}) : a.e;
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
        return InstrumentAPI.support(iSurgeon, "102872414") ? ((Integer) iSurgeon.surgeon$dispatch("102872414", new Object[]{this})).intValue() : this.c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-765658459") ? (String) iSurgeon.surgeon$dispatch("-765658459", new Object[]{this}) : this.b;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1168235365") ? ((Integer) iSurgeon.surgeon$dispatch("-1168235365", new Object[]{this})).intValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-942567113")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-942567113", new Object[]{this, obj})).booleanValue();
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
        return InstrumentAPI.support(iSurgeon, "-411249938") ? ((Integer) iSurgeon.surgeon$dispatch("-411249938", new Object[]{this})).intValue() : d1.a(this.a * 31, 31, this.b) + this.c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1956866774")) {
            return (String) iSurgeon.surgeon$dispatch("1956866774", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CouponFloorFatigueRecord(total=");
        sb.append(this.a);
        sb.append(", dayKey=");
        sb.append(this.b);
        sb.append(", dayCount=");
        return android.taobao.windvane.webview.c.a(sb, this.c, ')');
    }
}
