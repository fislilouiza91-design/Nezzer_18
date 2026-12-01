package com.aliexpress.android.globalhouyiadapter;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.norm.IConfigAdapter;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PopxListResult;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements IConfigAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.globalhouyi.norm.IConfigAdapter
    public final void addConfigObserver(Context context, PopLayer popLayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1036684672")) {
            iSurgeon.surgeon$dispatch("-1036684672", new Object[]{this, context, popLayer});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IConfigAdapter
    public final String getConfigItemByKey(Context context, String str) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1265458248")) {
            return (String) iSurgeon.surgeon$dispatch("-1265458248", new Object[]{this, context, str});
        }
        LogUtil.d("AEConfigAdapter", android.taobao.windvane.embed.a.c("getConfigItemByKey, uuid: ", str), new Object[0]);
        PopxListResult popxListResultY = AEHouyiProcessor.s().y();
        if (!"poplayer_config".equals(str)) {
            return ("poplayer_version".equals(str) || "poplayer_black_list".equals(str) || popxListResultY == null || (map = popxListResultY.popxMap) == null || map.isEmpty()) ? InitSecurityBridge.BLANK_STRING : popxListResultY.popxMap.get(str);
        }
        String str2 = popxListResultY != null ? popxListResultY.configSet : InitSecurityBridge.BLANK_STRING;
        return !TextUtils.isEmpty(str2) ? str2 : InitSecurityBridge.BLANK_STRING;
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IConfigAdapter
    public final List<String> getPagePopMutexRules(String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "897961754")) {
            return (List) iSurgeon.surgeon$dispatch("897961754", new Object[]{this, str});
        }
        Map<String, String> mapQ = AEHouyiProcessor.s().q();
        if (mapQ == null || !mapQ.containsKey(str) || (str2 = mapQ.get(str)) == null || TextUtils.isEmpty(str2)) {
            return null;
        }
        return Arrays.asList(str2.split(","));
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IConfigAdapter
    public final void initializeConfigContainer(Context context, PopLayer popLayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1908275914")) {
            iSurgeon.surgeon$dispatch("1908275914", new Object[]{this, context, popLayer});
        }
    }
}
