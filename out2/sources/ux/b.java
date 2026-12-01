package ux;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static final a a(@NotNull fy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-566686125")) {
            return (a) iSurgeon.surgeon$dispatch("-566686125", new Object[]{aVar});
        }
        i.f(aVar, "<this>");
        Object objB = aVar.b();
        if (objB instanceof a) {
            return (a) objB;
        }
        return null;
    }

    public static final void b(@NotNull fy.a aVar, @Nullable a aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460068429")) {
            iSurgeon.surgeon$dispatch("1460068429", new Object[]{aVar, aVar2});
        } else {
            i.f(aVar, "<this>");
            aVar.j(aVar2);
        }
    }
}
