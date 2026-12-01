package hy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f a = new f();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SearchBarTextMode.values().length];
            iArr[SearchBarTextMode.SHADING.ordinal()] = 1;
            iArr[SearchBarTextMode.DISPLAY_QUERY.ordinal()] = 2;
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final gy.h a(@NotNull gy.d dVar, @NotNull com.aliexpress.android.aesearch.common.searchbar.repo.b bVar) throws NoWhenBranchMatchedException {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1161431016")) {
            return (gy.h) iSurgeon.surgeon$dispatch("1161431016", new Object[]{this, dVar, bVar});
        }
        i.f(bVar, "reader");
        String strE = dVar.e();
        if (strE != null && !w.E(strE)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon2, "553719830") ? (gy.h) iSurgeon2.surgeon$dispatch("553719830", new Object[]{this, strE}) : new gy.h(strE, null, null, null, false, false);
        }
        int i = a.a[dVar.f().ordinal()];
        if (i == 1) {
            return this.a.b(dVar.c(), bVar);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "841882229")) {
            return (gy.h) iSurgeon3.surgeon$dispatch("841882229", new Object[]{this, dVar});
        }
        if (dVar.a().length() > 0) {
            strB = dVar.a();
        } else {
            strB = dVar.b().length() > 0 ? dVar.b() : dVar.d();
        }
        String str = strB;
        if (str.length() == 0) {
            return null;
        }
        return new gy.h(str, str, null, null, false, false);
    }
}
