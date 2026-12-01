package hy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gy.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<l> a(@Nullable gy.g gVar) {
        List<l> listB;
        String strD;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1454137215")) {
            return (List) iSurgeon.surgeon$dispatch("-1454137215", new Object[]{this, gVar});
        }
        if (gVar == null || (listB = gVar.b()) == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            l lVar = (l) obj;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-86997485")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-86997485", new Object[]{this, lVar})).booleanValue();
            } else {
                String strE = lVar.e();
                zBooleanValue = ((strE == null || w.E(strE)) && ((strD = lVar.d()) == null || w.E(strD))) ? false : true;
            }
            if (zBooleanValue) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final long b(@Nullable gy.g gVar) {
        gy.e eVarA;
        int iB = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "953053436")) {
            return ((Long) iSurgeon.surgeon$dispatch("953053436", new Object[]{this, gVar})).longValue();
        }
        if (gVar != null && (eVarA = gVar.a()) != null) {
            iB = eVarA.b();
        }
        if (iB > 0) {
            return ((long) iB) * 1000;
        }
        return 0L;
    }

    public final int c(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-448449488")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-448449488", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        if (i2 <= 0) {
            return 0;
        }
        return (i + 1) % i2;
    }

    public final boolean d(@Nullable gy.g gVar) {
        gy.e eVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "508218180")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("508218180", new Object[]{this, gVar})).booleanValue();
        }
        return gVar != null && (eVarA = gVar.a()) != null && eVarA.a() && eVarA.b() > 0 && a(gVar).size() > 1;
    }
}
