package com.aliexpress.android.globalhouyi.info.pageControll;

import aj1.j;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import b30.e;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.CommonConfigRule;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PopPageControlManager extends b30.a implements com.aliexpress.android.globalhouyi.info.pageControll.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public CopyOnWriteArrayList<PageControlInfo> c;

    public static class NativePageControlInfo implements Serializable {
        public NativePageLayerControlInfo defaultControl = new NativePageLayerControlInfo();
        public Map<String, NativePageLayerControlInfo> paramContainsControl = new HashMap();
    }

    public static class NativePageLayerControlInfo implements Serializable {
        public Map<String, Long> layerDisplayTime = new HashMap();
    }

    public static class PageControlInfo implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<PageControlInfo> CREATOR = new a();
        public long freqIntervalSecs;
        public JSONObject layers;
        public String name;
        public String paramContains;
        public List<String> uris;

        public class a implements Parcelable.Creator<PageControlInfo> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            public final PageControlInfo createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2066925108") ? (PageControlInfo) iSurgeon.surgeon$dispatch("2066925108", new Object[]{this, parcel}) : new PageControlInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final PageControlInfo[] newArray(int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "994187675") ? (PageControlInfo[]) iSurgeon.surgeon$dispatch("994187675", new Object[]{this, Integer.valueOf(i)}) : new PageControlInfo[i];
            }
        }

        public PageControlInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1678177701")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1678177701", new Object[]{this})).intValue();
            }
            return 0;
        }

        public long getFreqIntervalSecs(BaseConfigItem baseConfigItem) {
            JSONObject jSONObject;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "398670157")) {
                return ((Long) iSurgeon.surgeon$dispatch("398670157", new Object[]{this, baseConfigItem})).longValue();
            }
            String strL = PopPageControlManager.l(baseConfigItem);
            try {
                for (String str : this.layers.keySet()) {
                    if (!TextUtils.isEmpty(str) && str.equals(strL) && (jSONObject = this.layers.getJSONObject(str)) != null) {
                        long longValue = jSONObject.getLongValue("freqIntervalSecs");
                        if (longValue > 0) {
                            return longValue;
                        }
                    }
                }
            } catch (Throwable th) {
                f.h("PopPageControlManager.PageControlInfo.getFreqIntervalSecs.error.", th);
            }
            return this.freqIntervalSecs;
        }

        public boolean hitPage(BaseConfigItem baseConfigItem, String str, String str2) {
            boolean z;
            JSONObject jSONObject;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "912555198")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("912555198", new Object[]{this, baseConfigItem, str, str2})).booleanValue();
            }
            try {
                List<String> list = this.uris;
                boolean z2 = list != null && list.contains(str);
                boolean zC = CommonConfigRule.c(null, str2, this.paramContains);
                if (this.freqIntervalSecs > 0) {
                    z = true;
                    break;
                }
                String strL = PopPageControlManager.l(baseConfigItem);
                Iterator it = this.layers.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    String str3 = (String) it.next();
                    if (!TextUtils.isEmpty(str3) && str3.equals(strL) && (jSONObject = this.layers.getJSONObject(str3)) != null && jSONObject.getLongValue("freqIntervalSecs") > 0) {
                        z = true;
                        break;
                    }
                }
                return z2 && zC && z;
            } catch (Throwable th) {
                f.h("PopPageControlManager.PageControlInfo.hitPage.error.", th);
                return false;
            }
        }

        public boolean isValid() {
            List<String> list;
            JSONObject jSONObject;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2128208431")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2128208431", new Object[]{this})).booleanValue();
            }
            return (TextUtils.isEmpty(this.name) || (list = this.uris) == null || list.isEmpty() || (this.freqIntervalSecs <= 0 && ((jSONObject = this.layers) == null || jSONObject.isEmpty()))) ? false : true;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1298389968")) {
                iSurgeon.surgeon$dispatch("1298389968", new Object[]{this, parcel, Integer.valueOf(i)});
                return;
            }
            parcel.writeString(this.name);
            parcel.writeStringList(this.uris);
            parcel.writeString(this.paramContains);
            parcel.writeLong(this.freqIntervalSecs);
            JSONObject jSONObject = this.layers;
            parcel.writeString(jSONObject != null ? jSONObject.toJSONString() : InitSecurityBridge.BLANK_STRING);
        }

        public PageControlInfo(Parcel parcel) {
            this.name = parcel.readString();
            this.uris = parcel.createStringArrayList();
            this.paramContains = parcel.readString();
            this.freqIntervalSecs = parcel.readLong();
            try {
                this.layers = JSON.parseObject(parcel.readString());
            } catch (Throwable th) {
                f.h("PopPageControlManager.PageControlInfo.constructor.error.", th);
            }
        }
    }

    public static class a {
        public static final PopPageControlManager a;

        static {
            PopPageControlManager popPageControlManager = new PopPageControlManager();
            popPageControlManager.c = new CopyOnWriteArrayList<>();
            a = popPageControlManager;
        }
    }

    public static String l(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-747747036")) {
            return (String) iSurgeon.surgeon$dispatch("-747747036", new Object[]{baseConfigItem});
        }
        return TextUtils.isEmpty(baseConfigItem.layerType) ? ManifestProperty.FetchType.DEFAULT : baseConfigItem.layerType;
    }

    public static com.aliexpress.android.globalhouyi.info.pageControll.a m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-425849790")) {
            return (com.aliexpress.android.globalhouyi.info.pageControll.a) iSurgeon.surgeon$dispatch("-425849790", new Object[0]);
        }
        if (!PopLayer.m().x()) {
            return b.b();
        }
        IModuleSwitchAdapter iModuleSwitchAdapterC = x20.a.f().c();
        return (iModuleSwitchAdapterC == null || !iModuleSwitchAdapterC.isFileHelperFixEnable()) ? a.a : PopPageControlManagerNew.f();
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final boolean checkPageFreq(BaseConfigItem baseConfigItem, Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140482590")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1140482590", new Object[]{this, baseConfigItem, event})).booleanValue();
        }
        if (baseConfigItem == null || event == null) {
            return false;
        }
        try {
            if (baseConfigItem.pageFreqIntervalSecs != -1) {
                String str = event.curPage;
                String str2 = event.curPageUrl;
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                PageControlInfo pageControlInfoK = k(baseConfigItem, str, str2);
                if (pageControlInfoK != null) {
                    JSONObject jSONObjectH = h();
                    if (jSONObjectH.containsKey(pageControlInfoK.name)) {
                        NativePageControlInfo nativePageControlInfo = (NativePageControlInfo) jSONObjectH.getObject(pageControlInfoK.name, NativePageControlInfo.class);
                        NativePageLayerControlInfo nativePageLayerControlInfo = !TextUtils.isEmpty(pageControlInfoK.paramContains) ? nativePageControlInfo.paramContainsControl.get(pageControlInfoK.paramContains) : nativePageControlInfo.defaultControl;
                        if (nativePageLayerControlInfo != null) {
                            String strL = l(baseConfigItem);
                            if (nativePageLayerControlInfo.layerDisplayTime.containsKey(strL)) {
                                Long l = nativePageLayerControlInfo.layerDisplayTime.get(strL);
                                long jLongValue = l != null ? l.longValue() : 0L;
                                if (jLongValue > 0) {
                                    long jF = PopLayer.m().f();
                                    long freqIntervalSecs = baseConfigItem.pageFreqIntervalSecs;
                                    if (freqIntervalSecs <= 0) {
                                        freqIntervalSecs = pageControlInfoK.getFreqIntervalSecs(baseConfigItem);
                                    }
                                    StringBuilder sb = new StringBuilder("check pageController: pageControl.freqIntervalSecs");
                                    sb.append(pageControlInfoK.getFreqIntervalSecs(baseConfigItem));
                                    sb.append(", timeInternal = ");
                                    long j = jF - jLongValue;
                                    sb.append(j / 1000);
                                    f.a("freqCheck", sb.toString());
                                    boolean z = j / 1000 > freqIntervalSecs;
                                    if (!z) {
                                        n(baseConfigItem, event, strL, jLongValue, freqIntervalSecs, jF);
                                    }
                                    return z;
                                }
                            }
                        }
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            f.h("PopPageControlManager.checkPageFreq.error.", th);
            return true;
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final void e(CopyOnWriteArrayList<PageControlInfo> copyOnWriteArrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627129751")) {
            iSurgeon.surgeon$dispatch("-1627129751", new Object[]{this, copyOnWriteArrayList});
            return;
        }
        try {
            JSONObject jSONObjectH = h();
            JSONObject jSONObject = new JSONObject();
            this.c.clear();
            for (PageControlInfo pageControlInfo : copyOnWriteArrayList) {
                if (pageControlInfo.isValid()) {
                    this.c.add(pageControlInfo);
                    NativePageControlInfo nativePageControlInfo = !jSONObjectH.containsKey(pageControlInfo.name) ? new NativePageControlInfo() : (NativePageControlInfo) jSONObjectH.getObject(pageControlInfo.name, NativePageControlInfo.class);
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
            j();
        } catch (Throwable th) {
            f.h("PopPageControlManager.updatePageControlInfoList.error.", th);
        }
    }

    @Override // b30.a
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "311297240") ? (String) iSurgeon.surgeon$dispatch("311297240", new Object[]{this}) : "global_houyi_control_page";
    }

    public final PageControlInfo k(BaseConfigItem baseConfigItem, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1598285441")) {
            return (PageControlInfo) iSurgeon.surgeon$dispatch("1598285441", new Object[]{this, baseConfigItem, str, str2});
        }
        PageControlInfo pageControlInfo = null;
        try {
            for (PageControlInfo pageControlInfo2 : this.c) {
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

    public final void n(BaseConfigItem baseConfigItem, Event event, String str, long j, long j2, long j3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112139111")) {
            iSurgeon.surgeon$dispatch("-112139111", new Object[]{this, baseConfigItem, event, str, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)});
            return;
        }
        if (baseConfigItem == null) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            map.put("uuid", baseConfigItem.uuid);
            map.put("indexId", baseConfigItem.indexID);
            map.put("pageName", event != null ? event.curPage : InitSecurityBridge.BLANK_STRING);
            map.put("layerType", str);
            map.put("lastDisplayTime", String.valueOf(j));
            map.put("freqIntervalSecs", String.valueOf(j2));
            map.put("actualIntervalSecs", String.valueOf((j3 - j) / 1000));
            j.e("PageFreqCheck_Blocked", map);
        } catch (Throwable th) {
            f.h("PopPageControlManager.trackPageFreqCheckBlocked.error.", th);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final void updatePageFreq(BaseConfigItem baseConfigItem, Event event) {
        NativePageLayerControlInfo nativePageLayerControlInfo;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1267318011")) {
            iSurgeon.surgeon$dispatch("1267318011", new Object[]{this, baseConfigItem, event});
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
            PageControlInfo pageControlInfoK = k(baseConfigItem, str2, str3);
            if (pageControlInfoK == null) {
                return;
            }
            String strL = l(baseConfigItem);
            JSONObject jSONObjectH = h();
            long jF = PopLayer.m().f();
            NativePageControlInfo nativePageControlInfo = !jSONObjectH.containsKey(pageControlInfoK.name) ? new NativePageControlInfo() : (NativePageControlInfo) jSONObjectH.getObject(pageControlInfoK.name, NativePageControlInfo.class);
            if (TextUtils.isEmpty(pageControlInfoK.paramContains)) {
                if (nativePageControlInfo.defaultControl == null) {
                    nativePageControlInfo.defaultControl = new NativePageLayerControlInfo();
                }
                nativePageLayerControlInfo = nativePageControlInfo.defaultControl;
            } else {
                nativePageLayerControlInfo = nativePageControlInfo.paramContainsControl.get(pageControlInfoK.paramContains);
                if (nativePageLayerControlInfo == null) {
                    nativePageLayerControlInfo = new NativePageLayerControlInfo();
                    nativePageControlInfo.paramContainsControl.put(pageControlInfoK.paramContains, nativePageLayerControlInfo);
                }
            }
            nativePageLayerControlInfo.layerDisplayTime.put(strL, Long.valueOf(jF));
            jSONObjectH.put(pageControlInfoK.name, nativePageControlInfo);
            j();
        } catch (Throwable th) {
            f.h("PopPageControlManager.updatePageFreq.error.", th);
        }
    }
}
