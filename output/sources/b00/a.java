package b00;

import android.taobao.windvane.webview.c;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C0058a f5527d = new C0058a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f5528e = new a(0, "", 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f5530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5531c;

    /* JADX INFO: renamed from: b00.a$a, reason: collision with other inner class name */
    public static final class C0058a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "176539133") ? (a) iSurgeon.surgeon$dispatch("176539133", new Object[]{this}) : a.f5528e;
        }
    }

    public a(int i12, @NotNull String dayKey, int i13) {
        i.f(dayKey, "dayKey");
        this.f5529a = i12;
        this.f5530b = dayKey;
        this.f5531c = i13;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1667962934") ? ((Integer) iSurgeon.surgeon$dispatch("-1667962934", new Object[]{this})).intValue() : this.f5531c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-831970631") ? (String) iSurgeon.surgeon$dispatch("-831970631", new Object[]{this}) : this.f5530b;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-224269905") ? ((Integer) iSurgeon.surgeon$dispatch("-224269905", new Object[]{this})).intValue() : this.f5529a;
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
        return this.f5529a == aVar.f5529a && i.a(this.f5530b, aVar.f5530b) && this.f5531c == aVar.f5531c;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "532715522") ? ((Integer) iSurgeon.surgeon$dispatch("532715522", new Object[]{this})).intValue() : d1.a(this.f5529a * 31, 31, this.f5530b) + this.f5531c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153612354")) {
            return (String) iSurgeon.surgeon$dispatch("153612354", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CouponFloorFatigueRecord(total=");
        sb2.append(this.f5529a);
        sb2.append(", dayKey=");
        sb2.append(this.f5530b);
        sb2.append(", dayCount=");
        return c.a(sb2, this.f5531c, ')');
    }
}
