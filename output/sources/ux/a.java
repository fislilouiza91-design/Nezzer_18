package ux;

import android.taobao.windvane.webview.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f71124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f71125b;

    public a(boolean z12, int i12) {
        this.f71124a = z12;
        this.f71125b = i12;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-242605100") ? ((Integer) iSurgeon.surgeon$dispatch("-242605100", new Object[]{this})).intValue() : this.f71125b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1064968933") ? ((Boolean) iSurgeon.surgeon$dispatch("-1064968933", new Object[]{this})).booleanValue() : this.f71124a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756520739")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-756520739", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f71124a == aVar.f71124a && this.f71125b == aVar.f71125b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258754924")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-258754924", new Object[]{this})).intValue();
        }
        boolean z12 = this.f71124a;
        return ((z12 ? 1 : z12) * 31) + this.f71125b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865630224")) {
            return (String) iSurgeon.surgeon$dispatch("-865630224", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AntiAddictionConfig(isEnabled=");
        sb2.append(this.f71124a);
        sb2.append(", startPage=");
        return c.a(sb2, this.f71125b, ')');
    }
}
