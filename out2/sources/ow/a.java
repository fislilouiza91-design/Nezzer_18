package ow;

import androidx.credentials.d1;
import androidx.recyclerview.widget.c;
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
    public static final C0178a d = new C0178a();

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final boolean c;

    /* JADX INFO: renamed from: ow.a$a, reason: collision with other inner class name */
    public static final class C0178a {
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
                if (i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && this.c == aVar.c) {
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
        int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
        boolean z = this.c;
        return iA + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627493502")) {
            return (String) iSurgeon.surgeon$dispatch("-1627493502", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("HomePageConfig(country=");
        sb.append(this.a);
        sb.append(", channel=");
        sb.append(this.b);
        sb.append(", enableMultiTab=");
        return c.c(sb, this.c, ')');
    }

    public a(int i) {
        this.a = InitSecurityBridge.BLANK_STRING;
        this.b = InitSecurityBridge.BLANK_STRING;
        this.c = true;
    }
}
