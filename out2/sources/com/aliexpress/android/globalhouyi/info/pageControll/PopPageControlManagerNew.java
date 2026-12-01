package com.aliexpress.android.globalhouyi.info.pageControll;

import android.text.TextUtils;
import b30.c;
import b30.e;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PopPageControlManagerNew implements com.aliexpress.android.globalhouyi.info.pageControll.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public volatile JSONObject a;
    public final c b = new c("global_houyi_control_page");
    public final CopyOnWriteArrayList<PopPageControlManager.PageControlInfo> c = new CopyOnWriteArrayList<>();

    public static class NativePageControlInfo implements Serializable {
        public NativePageLayerControlInfo defaultControl = new NativePageLayerControlInfo();
        public Map<String, NativePageLayerControlInfo> paramContainsControl = new HashMap();
    }

    public static class NativePageLayerControlInfo implements Serializable {
        public Map<String, Long> layerDisplayTime = new HashMap();
    }

    public static class a {
        public static final PopPageControlManagerNew a = new PopPageControlManagerNew();
    }

    public static String d(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1543273602")) {
            return (String) iSurgeon.surgeon$dispatch("1543273602", new Object[]{baseConfigItem});
        }
        return TextUtils.isEmpty(baseConfigItem.layerType) ? ManifestProperty.FetchType.DEFAULT : baseConfigItem.layerType;
    }

    public static com.aliexpress.android.globalhouyi.info.pageControll.a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "818366628") ? (com.aliexpress.android.globalhouyi.info.pageControll.a) iSurgeon.surgeon$dispatch("818366628", new Object[0]) : a.a;
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final synchronized void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322057383")) {
            iSurgeon.surgeon$dispatch("1322057383", new Object[]{this});
        } else {
            this.a = this.b.e();
        }
    }

    public final PopPageControlManager.PageControlInfo b(BaseConfigItem baseConfigItem, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1393593757")) {
            return (PopPageControlManager.PageControlInfo) iSurgeon.surgeon$dispatch("-1393593757", new Object[]{this, baseConfigItem, str, str2});
        }
        PopPageControlManager.PageControlInfo pageControlInfo = null;
        try {
            for (PopPageControlManager.PageControlInfo pageControlInfo2 : this.c) {
                if (pageControlInfo2.hitPage(baseConfigItem, str, str2)) {
                    if (!TextUtils.isEmpty(pageControlInfo2.paramContains)) {
                        return pageControlInfo2;
                    }
                    if (pageControlInfo == null) {
                        pageControlInfo = pageControlInfo2;
                    }
                }
            }
            return pageControlInfo;
        } catch (Throwable th) {
            f.h("PopPageControlManager.getHitPageControlInfo.error.", th);
            return pageControlInfo;
        }
    }

    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1773616554")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1773616554", new Object[]{this});
        }
        if (this.a == null) {
            this.a = new JSONObject(new ConcurrentHashMap());
        }
        return this.a;
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final synchronized boolean checkPageFreq(BaseConfigItem baseConfigItem, Event event) {
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-312025860")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-312025860", new Object[]{this, baseConfigItem, event})).booleanValue();
            }
            if (baseConfigItem == null || event == null) {
                return false;
            }
            try {
                if (baseConfigItem.pageFreqIntervalSecs == -1) {
                    return true;
                }
                String str = event.curPage;
                String str2 = event.curPageUrl;
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                PopPageControlManager.PageControlInfo pageControlInfoB = b(baseConfigItem, str, str2);
                if (pageControlInfoB == null) {
                    return true;
                }
                JSONObject jSONObjectC = c();
                if (!jSONObjectC.containsKey(pageControlInfoB.name)) {
                    return true;
                }
                NativePageControlInfo nativePageControlInfo = (NativePageControlInfo) jSONObjectC.getObject(pageControlInfoB.name, NativePageControlInfo.class);
                NativePageLayerControlInfo nativePageLayerControlInfo = !TextUtils.isEmpty(pageControlInfoB.paramContains) ? nativePageControlInfo.paramContainsControl.get(pageControlInfoB.paramContains) : nativePageControlInfo.defaultControl;
                if (nativePageLayerControlInfo == null) {
                    return true;
                }
                String strD = d(baseConfigItem);
                if (!nativePageLayerControlInfo.layerDisplayTime.containsKey(strD)) {
                    return true;
                }
                Long l = nativePageLayerControlInfo.layerDisplayTime.get(strD);
                long jLongValue = l != null ? l.longValue() : 0L;
                if (jLongValue <= 0) {
                    return true;
                }
                long jF = PopLayer.m().f();
                long freqIntervalSecs = baseConfigItem.pageFreqIntervalSecs;
                if (freqIntervalSecs <= 0) {
                    freqIntervalSecs = pageControlInfoB.getFreqIntervalSecs(baseConfigItem);
                }
                return (jF - jLongValue) / 1000 > freqIntervalSecs;
            } catch (Throwable th) {
                f.h("PopPageControlManager.checkPageFreq.error.", th);
                return true;
            }
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final void clearAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718789935")) {
            iSurgeon.surgeon$dispatch("718789935", new Object[]{this});
        } else {
            this.b.b();
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final synchronized void e(CopyOnWriteArrayList<PopPageControlManager.PageControlInfo> copyOnWriteArrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24320569")) {
            iSurgeon.surgeon$dispatch("-24320569", new Object[]{this, copyOnWriteArrayList});
            return;
        }
        try {
            JSONObject jSONObjectC = c();
            JSONObject jSONObject = new JSONObject(new ConcurrentHashMap());
            this.c.clear();
            for (PopPageControlManager.PageControlInfo pageControlInfo : copyOnWriteArrayList) {
                if (pageControlInfo.isValid()) {
                    this.c.add(pageControlInfo);
                    NativePageControlInfo nativePageControlInfo = !jSONObjectC.containsKey(pageControlInfo.name) ? new NativePageControlInfo() : (NativePageControlInfo) jSONObjectC.getObject(pageControlInfo.name, NativePageControlInfo.class);
                    if (TextUtils.isEmpty(pageControlInfo.paramContains)) {
                        if (nativePageControlInfo.defaultControl == null) {
                            nativePageControlInfo.defaultControl = new NativePageLayerControlInfo();
                        }
                    } else if (nativePageControlInfo.paramContainsControl.get(pageControlInfo.paramContains) == null) {
                        nativePageControlInfo.paramContainsControl.put(pageControlInfo.paramContains, new NativePageLayerControlInfo());
                    }
                    jSONObject.put(pageControlInfo.name, nativePageControlInfo);
                }
            }
            this.a = jSONObject;
            this.b.g(this.a.toJSONString());
        } catch (Throwable th) {
            f.h("PopPageControlManager.updatePageControlInfoList.error.", th);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final synchronized void updatePageFreq(BaseConfigItem baseConfigItem, Event event) {
        NativePageLayerControlInfo nativePageLayerControlInfo;
        String str;
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-810770979")) {
                iSurgeon.surgeon$dispatch("-810770979", new Object[]{this, baseConfigItem, event});
                return;
            }
            if (baseConfigItem == null || event == null) {
                return;
            }
            try {
                String str2 = event.curPage;
                String str3 = event.curPageUrl;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                BaseConfigItem.GlobalExtension globalExtension = baseConfigItem.globalExtension;
                if (globalExtension != null && (str = globalExtension.interactionType) != null) {
                    e.J(PopLayer.m().f(), str);
                    f.a("freqCheck", "updateLastPageLayerShowTime = " + baseConfigItem.globalExtension.interactionType);
                }
                PopPageControlManager.PageControlInfo pageControlInfoB = b(baseConfigItem, str2, str3);
                if (pageControlInfoB == null) {
                    return;
                }
                String strD = d(baseConfigItem);
                JSONObject jSONObjectC = c();
                long jF = PopLayer.m().f();
                NativePageControlInfo nativePageControlInfo = !jSONObjectC.containsKey(pageControlInfoB.name) ? new NativePageControlInfo() : (NativePageControlInfo) jSONObjectC.getObject(pageControlInfoB.name, NativePageControlInfo.class);
                if (TextUtils.isEmpty(pageControlInfoB.paramContains)) {
                    if (nativePageControlInfo.defaultControl == null) {
                        nativePageControlInfo.defaultControl = new NativePageLayerControlInfo();
                    }
                    nativePageLayerControlInfo = nativePageControlInfo.defaultControl;
                } else {
                    nativePageLayerControlInfo = nativePageControlInfo.paramContainsControl.get(pageControlInfoB.paramContains);
                    if (nativePageLayerControlInfo == null) {
                        nativePageLayerControlInfo = new NativePageLayerControlInfo();
                        nativePageControlInfo.paramContainsControl.put(pageControlInfoB.paramContains, nativePageLayerControlInfo);
                    }
                }
                nativePageLayerControlInfo.layerDisplayTime.put(strD, Long.valueOf(jF));
                jSONObjectC.put(pageControlInfoB.name, nativePageControlInfo);
                this.b.g(jSONObjectC.toJSONString());
            } catch (Throwable th) {
                f.h("PopPageControlManager.updatePageFreq.error.", th);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
