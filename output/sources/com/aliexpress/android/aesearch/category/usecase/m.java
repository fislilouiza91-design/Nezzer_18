package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final m f18582a = new m();

    @NotNull
    public final Map<String, String> a(int i12, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1480541481")) {
            return (Map) iSurgeon.surgeon$dispatch("-1480541481", new Object[]{this, Integer.valueOf(i12), str});
        }
        LinkedHashMap linkedHashMapK = kotlin.collections.i0.k(new Pair("categoryRequest", "categoryPageFountain"), new Pair("searchBizScene", "openSearch"), new Pair(PowerMsg4WW.KEY_SIZE, String.valueOf(i12)), new Pair("supportNJ", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES), new Pair("style", "gallery"));
        if (str != null && str.length() != 0) {
            linkedHashMapK.put("osf", str);
        }
        return linkedHashMapK;
    }
}
