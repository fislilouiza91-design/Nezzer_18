package mx;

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
    public static final C0783a f62516d = new C0783a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f62517e = new a(0, "", 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f62519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f62520c;

    /* JADX INFO: renamed from: mx.a$a, reason: collision with other inner class name */
    public static final class C0783a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "255880504") ? (a) iSurgeon.surgeon$dispatch("255880504", new Object[]{this}) : a.f62517e;
        }
    }

    public a(int i12, @NotNull String dayKey, int i13) {
        i.f(dayKey, "dayKey");
        this.f62518a = i12;
        this.f62519b = dayKey;
        this.f62520c = i13;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "102872414") ? ((Integer) iSurgeon.surgeon$dispatch("102872414", new Object[]{this})).intValue() : this.f62520c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-765658459") ? (String) iSurgeon.surgeon$dispatch("-765658459", new Object[]{this}) : this.f62519b;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1168235365") ? ((Integer) iSurgeon.surgeon$dispatch("-1168235365", new Object[]{this})).intValue() : this.f62518a;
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
        return this.f62518a == aVar.f62518a && i.a(this.f62519b, aVar.f62519b) && this.f62520c == aVar.f62520c;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-411249938") ? ((Integer) iSurgeon.surgeon$dispatch("-411249938", new Object[]{this})).intValue() : d1.a(this.f62518a * 31, 31, this.f62519b) + this.f62520c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1956866774")) {
            return (String) iSurgeon.surgeon$dispatch("1956866774", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CouponFloorFatigueRecord(total=");
        sb2.append(this.f62518a);
        sb2.append(", dayKey=");
        sb2.append(this.f62519b);
        sb2.append(", dayCount=");
        return android.taobao.windvane.webview.c.a(sb2, this.f62520c, ')');
    }
}
