package com.aliexpress.android.globalhouyi.info.increment;

import android.text.TextUtils;
import b30.e;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PopIncrementalConfigsFileHelperNew implements com.aliexpress.android.globalhouyi.info.increment.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final b30.c a = new b30.c("global_houyi_incremental_configs");

    /* JADX INFO: renamed from: com.aliexpress.android.globalhouyi.info.increment.PopIncrementalConfigsFileHelperNew$1, reason: invalid class name */
    public class AnonymousClass1 extends TypeReference<HashSet<String>> {
    }

    public static class a {
        public static final PopIncrementalConfigsFileHelperNew a = new PopIncrementalConfigsFileHelperNew();
    }

    public static com.aliexpress.android.globalhouyi.info.increment.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "716526167") ? (com.aliexpress.android.globalhouyi.info.increment.a) iSurgeon.surgeon$dispatch("716526167", new Object[0]) : a.a;
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final synchronized void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-662785604")) {
            iSurgeon.surgeon$dispatch("-662785604", new Object[]{this});
            return;
        }
        try {
            String strF = this.a.f();
            PopLayer.m().q(!TextUtils.isEmpty(strF) ? (Set) JSON.parseObject(strF, new AnonymousClass1().getType(), new Feature[0]) : null, 2);
        } catch (Throwable th) {
            f.h("PopIncrementalConfigsFileHelper.readAndSetup.error.", th);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final long getIncrementMaxEffectTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1364548355") ? ((Long) iSurgeon.surgeon$dispatch("-1364548355", new Object[]{this})).longValue() : e.m();
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final boolean isIncrementEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "399272622") ? ((Boolean) iSurgeon.surgeon$dispatch("399272622", new Object[]{this})).booleanValue() : e.x();
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final synchronized void putIncrementalConfigs(List<BaseConfigItem> list) {
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-406647299")) {
                iSurgeon.surgeon$dispatch("-406647299", new Object[]{this, list});
                return;
            }
            if (list == null) {
                return;
            }
            try {
                HashSet hashSet = new HashSet();
                for (BaseConfigItem baseConfigItem : list) {
                    if (baseConfigItem != null && !TextUtils.isEmpty(baseConfigItem.json)) {
                        hashSet.add(baseConfigItem.json);
                    }
                }
                this.a.g(JSON.toJSONString(hashSet));
            } catch (Throwable th) {
                f.h("PopIncrementalConfigsFileHelper.putPersistentTimeTravelSec.error.", th);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
