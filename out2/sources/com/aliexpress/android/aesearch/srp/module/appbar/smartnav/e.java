package com.aliexpress.android.aesearch.srp.module.appbar.smartnav;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavDisplayType;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSubType;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavUiType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    @NotNull
    public final List<d> a(@NotNull c cVar) {
        SmartNavUiType smartNavUiType;
        String strD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "414354748")) {
            return (List) iSurgeon.surgeon$dispatch("414354748", new Object[]{this, cVar});
        }
        boolean z = cVar.b1() == SmartNavSubType.SMART_FILTER;
        List<f00.a> listW0 = cVar.W0();
        ArrayList arrayList = new ArrayList(s.m(listW0));
        int i = 0;
        for (Object obj : listW0) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            f00.a aVar = (f00.a) obj;
            boolean z2 = (aVar.c() != SmartNavDisplayType.IMAGE_TEXT || (strD = aVar.d()) == null || w.E(strD)) ? false : true;
            if (z && z2) {
                smartNavUiType = SmartNavUiType.FILTER_IMAGE_TEXT;
            } else if (z) {
                smartNavUiType = SmartNavUiType.FILTER_TEXT;
            } else {
                smartNavUiType = z2 ? SmartNavUiType.RESEARCH_IMAGE_TEXT : SmartNavUiType.RESEARCH_TEXT;
            }
            arrayList.add(new d(aVar.h(), smartNavUiType, aVar.d(), aVar.e(), aVar.h(), aVar, i));
            i = i2;
        }
        return arrayList;
    }
}
