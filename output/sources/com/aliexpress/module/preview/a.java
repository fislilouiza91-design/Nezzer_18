package com.aliexpress.module.preview;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.util.TimeTrace;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap<String, String> f34712a;

    static {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        f34712a = linkedHashMap;
        linkedHashMap.put("loadBinaryTime", "DX加载资源时间");
        linkedHashMap.put(TimeTrace.STAGE_PROCESS_DATA, "DX解析时间");
        linkedHashMap.put("measureTime", "DX测量时间");
        linkedHashMap.put("layoutTime", "DX布局时间");
        linkedHashMap.put("flattenTime", "DX拍平时间");
        linkedHashMap.put(TimeTrace.STAGE_RENDER, "DX渲染时间");
        linkedHashMap.put("renderTemplateTime", "DX加载总时间");
        linkedHashMap.put("clientLayoutTime", "原生layout时间");
        linkedHashMap.put("allTime", "总时间(DX+原生)");
    }

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1016376701") ? (String) iSurgeon.surgeon$dispatch("1016376701", new Object[]{str}) : f34712a.get(str);
    }
}
