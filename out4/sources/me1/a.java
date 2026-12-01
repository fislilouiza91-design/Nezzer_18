package me1;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;
    public boolean d;

    public a(String str, String str2, String str3) {
        i.f(str3, "addressText");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = false;
    }

    @Override // me1.e, oe1.b
    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "594541608")) {
            return ((Integer) iSurgeon.surgeon$dispatch("594541608", new Object[]{this})).intValue();
        }
        return 2;
    }

    @Override // me1.e, oe1.b
    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31314593")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-31314593", new Object[]{this})).booleanValue();
        }
        if (!this.d) {
            return false;
        }
        this.d = false;
        return true;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1576699307") ? (String) iSurgeon.surgeon$dispatch("1576699307", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1980626276") ? (String) iSurgeon.surgeon$dispatch("1980626276", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1734946766") ? (String) iSurgeon.surgeon$dispatch("1734946766", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1767265793")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1767265793", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c) && this.d == aVar.d) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1399010561") ? ((Boolean) iSurgeon.surgeon$dispatch("-1399010561", new Object[]{this})).booleanValue() : this.d;
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1380112743")) {
            iSurgeon.surgeon$dispatch("1380112743", new Object[]{this, Boolean.TRUE});
        } else {
            this.d = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1121424456")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1121424456", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        boolean z = this.d;
        return iA + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "62340940")) {
            return (String) iSurgeon.surgeon$dispatch("62340940", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AddressData(userAddressId=");
        sb.append(this.a);
        sb.append(", nameText=");
        sb.append(this.b);
        sb.append(", addressText=");
        sb.append(this.c);
        sb.append(", isSelected=");
        return androidx.recyclerview.widget.c.c(sb, this.d, ')');
    }
}
