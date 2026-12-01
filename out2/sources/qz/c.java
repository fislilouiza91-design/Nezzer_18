package qz;

import androidx.annotation.NonNull;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final boolean c;

    @NotNull
    public final ArrayList d;

    public c(@NonNull @NotNull String str, @NonNull @NotNull String str2, @NonNull @NotNull ArrayList arrayList, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = arrayList;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-111509508") ? (String) iSurgeon.surgeon$dispatch("-111509508", new Object[]{this}) : this.a;
    }

    @NotNull
    public final List<a> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "843825304") ? (List) iSurgeon.surgeon$dispatch("843825304", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1435443222") ? (String) iSurgeon.surgeon$dispatch("-1435443222", new Object[]{this}) : this.b;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1255150678") ? ((Boolean) iSurgeon.surgeon$dispatch("1255150678", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-475119627") ? ((Boolean) iSurgeon.surgeon$dispatch("-475119627", new Object[]{this})).booleanValue() : true ^ this.d.isEmpty();
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1522233459")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1522233459", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (this.a.equals(cVar.a) && this.b.equals(cVar.b) && this.c == cVar.c && this.d.equals(cVar.d)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "388278826")) {
            return ((Integer) iSurgeon.surgeon$dispatch("388278826", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
        boolean z = this.c;
        return this.d.hashCode() + ((iA + (z ? 1 : z)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1056273178")) {
            return (String) iSurgeon.surgeon$dispatch("1056273178", new Object[]{this});
        }
        return "AiGuidePanelData(aiScene=" + this.a + ", horizontalWordsText=" + this.b + ", needExpand=" + this.c + ", content=" + this.d + ')';
    }
}
