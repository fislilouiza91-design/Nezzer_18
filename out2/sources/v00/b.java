package v00;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.experiencetrack.ExperienceTrackModule$commitFailure$params$1;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;
    public final boolean b;

    @NotNull
    public final String c;

    @NotNull
    public final ExperienceTrackModule$commitFailure$params$1 d;

    @NotNull
    public final String e;

    public b(boolean z, boolean z2, @NotNull String str, @NotNull ExperienceTrackModule$commitFailure$params$1 experienceTrackModule$commitFailure$params$1, @NotNull String str2) {
        i.f(str, "errorMsg");
        i.f(str2, "networkErrorText");
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = experienceTrackModule$commitFailure$params$1;
        this.e = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1716753162") ? (String) iSurgeon.surgeon$dispatch("-1716753162", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "15095908") ? (String) iSurgeon.surgeon$dispatch("15095908", new Object[]{this}) : this.e;
    }

    @NotNull
    public final kv1.a<Map<String, String>> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "437209448") ? (kv1.a) iSurgeon.surgeon$dispatch("437209448", new Object[]{this}) : this.d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "84775901") ? ((Boolean) iSurgeon.surgeon$dispatch("84775901", new Object[]{this})).booleanValue() : this.b;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2052561425") ? ((Boolean) iSurgeon.surgeon$dispatch("2052561425", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "479968914")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("479968914", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.a == bVar.a && this.b == bVar.b && i.a(this.c, bVar.c) && equals(bVar.d) && i.a(this.e, bVar.e)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        ?? r1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1993021001")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1993021001", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        if (z) {
            r1 = z;
            r1 = 1;
        }
        r1 = z;
        int i = r1 * 31;
        boolean z2 = this.b;
        return this.e.hashCode() + ((hashCode() + d1.a((i + (z2 ? 1 : z2)) * 31, 31, this.c)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189156645")) {
            return (String) iSurgeon.surgeon$dispatch("-1189156645", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FailureInput(isNetworkError=");
        sb.append(this.a);
        sb.append(", isEmptyResult=");
        sb.append(this.b);
        sb.append(", errorMsg=");
        sb.append(this.c);
        sb.append(", pageInfoProvider=");
        sb.append(this.d);
        sb.append(", networkErrorText=");
        return z0.b(sb, this.e, ')');
    }
}
