package com.aliexpress.android.aesearch.srp.module.appbar.smartnav;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSelectMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SmartNavSelectMode.values().length];
            iArr[SmartNavSelectMode.MULTI.ordinal()] = 1;
            iArr[SmartNavSelectMode.SINGLE.ordinal()] = 2;
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final List<f00.a> a(@NotNull List<f00.a> list, @NotNull f00.a aVar, @NotNull SmartNavSelectMode smartNavSelectMode) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-541598464")) {
            return (List) iSurgeon.surgeon$dispatch("-541598464", new Object[]{this, list, aVar, smartNavSelectMode});
        }
        i.f(list, "items");
        i.f(smartNavSelectMode, "selectMode");
        int i = a.a[smartNavSelectMode.ordinal()];
        if (i == 1) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1315592306")) {
                return (List) iSurgeon2.surgeon$dispatch("1315592306", new Object[]{this, list, aVar});
            }
            List<f00.a> list2 = list;
            ArrayList arrayList = new ArrayList(s.m(list2));
            for (f00.a aVarA : list2) {
                if (i.a(aVarA.f(), aVar.f())) {
                    aVarA = f00.a.a(aVarA, !aVarA.e());
                }
                arrayList.add(aVarA);
            }
            return arrayList;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "537491645")) {
            return (List) iSurgeon3.surgeon$dispatch("537491645", new Object[]{this, list, aVar});
        }
        boolean zE = aVar.e();
        List<f00.a> list3 = list;
        ArrayList arrayList2 = new ArrayList(s.m(list3));
        for (f00.a aVar2 : list3) {
            arrayList2.add(f00.a.a(aVar2, i.a(aVar2.f(), aVar.f()) && !zE));
        }
        return arrayList2;
    }
}
