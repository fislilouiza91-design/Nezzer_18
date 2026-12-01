package ne1;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;
    public final boolean g;
    public boolean h = false;

    public c(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
    }

    @Override // ne1.h, oe1.b
    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513133468")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1513133468", new Object[]{this})).intValue();
        }
        return 2;
    }

    @Override // ne1.h, oe1.b
    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "299888083")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("299888083", new Object[]{this})).booleanValue();
        }
        if (!this.h) {
            return false;
        }
        this.h = false;
        return true;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1225650699") ? (String) iSurgeon.surgeon$dispatch("-1225650699", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1215770777") ? (String) iSurgeon.surgeon$dispatch("-1215770777", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1257427625") ? (String) iSurgeon.surgeon$dispatch("1257427625", new Object[]{this}) : this.f;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "278247693")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("278247693", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (kotlin.jvm.internal.i.a(this.a, cVar.a) && kotlin.jvm.internal.i.a(this.b, cVar.b) && kotlin.jvm.internal.i.a(this.c, cVar.c) && kotlin.jvm.internal.i.a(this.d, cVar.d) && kotlin.jvm.internal.i.a(this.e, cVar.e) && kotlin.jvm.internal.i.a(this.f, cVar.f) && this.g == cVar.g && this.h == cVar.h) {
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1229182797") ? (String) iSurgeon.surgeon$dispatch("-1229182797", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "463593595") ? (String) iSurgeon.surgeon$dispatch("463593595", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1098087180") ? (String) iSurgeon.surgeon$dispatch("-1098087180", new Object[]{this}) : this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final int hashCode() {
        ?? r3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "197617348")) {
            return ((Integer) iSurgeon.surgeon$dispatch("197617348", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        boolean z = this.g;
        if (z) {
            r3 = z;
            r3 = 1;
        }
        r3 = z;
        int i = (iA + r3) * 31;
        boolean z2 = this.h;
        return i + (z2 ? 1 : z2);
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "197669611") ? ((Boolean) iSurgeon.surgeon$dispatch("197669611", new Object[]{this})).booleanValue() : this.g;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-815189237") ? ((Boolean) iSurgeon.surgeon$dispatch("-815189237", new Object[]{this})).booleanValue() : this.h;
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208310669")) {
            iSurgeon.surgeon$dispatch("-208310669", new Object[]{this, Boolean.TRUE});
        } else {
            this.h = true;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147420096")) {
            return (String) iSurgeon.surgeon$dispatch("1147420096", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CardData(cardToken=");
        sb.append(this.a);
        sb.append(", hashCode=");
        sb.append(this.b);
        sb.append(", maskedCardNo=");
        sb.append(this.c);
        sb.append(", cardBrand=");
        sb.append(this.d);
        sb.append(", icCreditCard=");
        sb.append(this.e);
        sb.append(", desc=");
        sb.append(this.f);
        sb.append(", isEnabled=");
        sb.append(this.g);
        sb.append(", isSelected=");
        return androidx.recyclerview.widget.c.c(sb, this.h, ')');
    }
}
