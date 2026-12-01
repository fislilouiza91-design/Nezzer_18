package ow;

import androidx.credentials.d1;
import androidx.recyclerview.widget.c;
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
    public static final C0835a f65194d = new C0835a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f65195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f65196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65197c;

    /* JADX INFO: renamed from: ow.a$a, reason: collision with other inner class name */
    public static final class C0835a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-16576828") ? (a) iSurgeon.surgeon$dispatch("-16576828", new Object[]{this}) : new a(0);
        }
    }

    public a() {
        this(0);
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50187019")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("50187019", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (i.a(this.f65195a, aVar.f65195a) && i.a(this.f65196b, aVar.f65196b) && this.f65197c == aVar.f65197c) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52480830")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-52480830", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.f65195a.hashCode() * 31, 31, this.f65196b);
        boolean z12 = this.f65197c;
        return iA + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627493502")) {
            return (String) iSurgeon.surgeon$dispatch("-1627493502", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("HomePageConfig(country=");
        sb2.append(this.f65195a);
        sb2.append(", channel=");
        sb2.append(this.f65196b);
        sb2.append(", enableMultiTab=");
        return c.c(sb2, this.f65197c, ')');
    }

    public a(int i12) {
        this.f65195a = "";
        this.f65196b = "";
        this.f65197c = true;
    }
}
