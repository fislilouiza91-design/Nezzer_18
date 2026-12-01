package com.aliexpress.android.globalhouyi.layermanager;

import aj1.j;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.info.pageControll.PopPageControlManager;
import com.aliexpress.android.globalhouyi.norm.IConfigAdapter;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public PopRequest a;
    public final i30.c b;
    public volatile boolean c;
    public volatile boolean d;
    public final int e;
    public int f = 0;
    public final a g;
    public ViewGroup h;
    public View i;

    public interface a {
    }

    public c(int i, a aVar) {
        this.e = i;
        i30.c cVar = new i30.c();
        cVar.a = new ArrayList<>();
        cVar.b = new HashMap();
        cVar.c = new HashMap();
        this.b = cVar;
        this.c = false;
        this.d = false;
        this.g = aVar;
    }

    public static boolean a(PopRequest popRequest) {
        String str;
        Integer integer;
        int iIntValue;
        int iG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269987628")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-269987628", new Object[]{popRequest})).booleanValue();
        }
        try {
            BaseConfigItem baseConfigItemV = k.v(popRequest);
            if (baseConfigItemV == null) {
                return true;
            }
            t30.b.y(baseConfigItemV.uuid);
            long jF = PopLayer.m().f();
            long endTimeStamp = baseConfigItemV.getEndTimeStamp();
            boolean z = jF > endTimeStamp;
            t30.b.k(jF, endTimeStamp, baseConfigItemV.uuid, z);
            if (z) {
                t30.k.h(popRequest, "LMConfigCheck_endTime");
                popRequest.i().B = OnePopModule.OnePopLoseReasonCode.LMLifeCycleCheckFail;
                popRequest.i().C = "endTime";
                if (popRequest instanceof k) {
                    l30.c.d((k) popRequest);
                }
                t30.b.x(baseConfigItemV.uuid, false);
                return false;
            }
            BaseConfigItem.GlobalExtension globalExtension = baseConfigItemV.globalExtension;
            if (globalExtension == null || globalExtension.interactionType == null || (iG = g(baseConfigItemV)) <= 0) {
                t30.b.v(baseConfigItemV.uuid);
            } else {
                String str2 = baseConfigItemV.globalExtension.interactionType;
                long jK = b30.e.k(str2);
                long jL = b30.e.l(str2);
                long jF2 = PopLayer.m().f();
                SimpleDateFormat simpleDateFormatE = t30.a.e();
                if (!simpleDateFormatE.format(new Date(jL)).equals(simpleDateFormatE.format(new Date(jF2)))) {
                    b30.e.C(str2);
                    t30.b.u(baseConfigItemV.uuid, false, iG, jK, str2);
                } else {
                    if (jK >= iG) {
                        t30.b.u(baseConfigItemV.uuid, true, iG, jK, str2);
                        t30.k.h(popRequest, "GlobalMaxCountOneDay");
                        popRequest.i().B = OnePopModule.OnePopLoseReasonCode.LMLifeCycleCheckFail;
                        popRequest.i().C = "globalFatigueStrategy";
                        if (popRequest instanceof k) {
                            l30.c.d((k) popRequest);
                        }
                        t30.b.x(baseConfigItemV.uuid, false);
                        return false;
                    }
                    t30.b.u(baseConfigItemV.uuid, false, iG, jK, str2);
                }
            }
            BaseConfigItem.GlobalExtension globalExtension2 = baseConfigItemV.globalExtension;
            if (globalExtension2 == null || (str = globalExtension2.interactionType) == null || baseConfigItemV.skipGlobalIntervalControl) {
                t30.b.s(baseConfigItemV.uuid, 0, 0L, false, (globalExtension2 == null || globalExtension2.interactionType == null || !baseConfigItemV.skipGlobalIntervalControl) ? false : true);
            } else {
                long jO = b30.e.o(str);
                f.a("freqCheck", "lastLayerPopShowTime = " + jO);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-467628680")) {
                    iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-467628680", new Object[]{baseConfigItemV})).intValue();
                } else {
                    JSONObject jSONObjectF = f(baseConfigItemV);
                    iIntValue = (jSONObjectF == null || (integer = jSONObjectF.getInteger("globalIntervalSecs")) == null || integer.intValue() <= 0) ? 0 : integer.intValue();
                }
                if (jO <= 0 || iIntValue <= 0) {
                    t30.b.s(baseConfigItemV.uuid, iIntValue, 0L, false, false);
                } else {
                    long jF3 = PopLayer.m().f() - jO;
                    boolean z2 = jF3 > ((long) (iIntValue * SecExceptionCode.SEC_ERROR_ATLAS_ENC));
                    f.a("freqCheck", "globalInternalSecs = " + iIntValue + ", internalTime = " + (jF3 / 1000) + ", isShouldPop = " + z2);
                    int i = iIntValue;
                    t30.b.s(baseConfigItemV.uuid, i, jF3, z2 ^ true, false);
                    if (!z2) {
                        t30.k.h(popRequest, "LMConfigCheck_globalFreqIntervalSecs");
                        v(baseConfigItemV, k.z(popRequest), jF3, i);
                        popRequest.i().B = OnePopModule.OnePopLoseReasonCode.LMLifeCycleCheckFail;
                        popRequest.i().C = "globalFreqInterval";
                        if (popRequest instanceof k) {
                            l30.c.d((k) popRequest);
                        }
                        t30.b.x(baseConfigItemV.uuid, false);
                        return false;
                    }
                }
            }
            boolean zCheckPageFreq = PopPageControlManager.m().checkPageFreq(k.v(popRequest), k.z(popRequest));
            t30.b.B(baseConfigItemV.pageFreqIntervalSecs, baseConfigItemV.uuid, zCheckPageFreq);
            if (!zCheckPageFreq) {
                t30.k.h(popRequest, "LMConfigCheck_pageFreqIntervalSecs");
                popRequest.i().B = OnePopModule.OnePopLoseReasonCode.LMLifeCycleCheckFail;
                popRequest.i().C = "pageFreqInterval";
                if (popRequest instanceof k) {
                    l30.c.d((k) popRequest);
                }
            }
            f.a("freqCheck", "pageFreq check finish, isShouldPop = " + zCheckPageFreq);
            t30.b.x(baseConfigItemV.uuid, zCheckPageFreq);
            return zCheckPageFreq;
        } catch (Throwable th) {
            f.h("LMConfigCheck.error.", th);
            return true;
        }
    }

    public static JSONObject f(BaseConfigItem baseConfigItem) {
        JSONArray array;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747225376")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1747225376", new Object[]{baseConfigItem});
        }
        IConfigAdapter iConfigAdapterE = PopLayer.m().e();
        if (iConfigAdapterE != null && baseConfigItem != null) {
            String configItemByKey = iConfigAdapterE.getConfigItemByKey(PopLayer.m().c().getBaseContext(), "globalFreqs");
            if (!TextUtils.isEmpty(configItemByKey)) {
                f.a("freqCheck", android.taobao.windvane.embed.a.c("globalFreqs = ", configItemByKey));
                try {
                    array = JSON.parseArray(configItemByKey);
                } catch (Exception e) {
                    f.h("getGlobalFreqConfig.error.", e);
                    array = null;
                }
                if (array != null) {
                    for (int i = 0; i < array.size(); i++) {
                        if (array.get(i) instanceof JSONObject) {
                            JSONObject jSONObject = (JSONObject) array.get(i);
                            String string = jSONObject.getString("type");
                            if (baseConfigItem.globalExtension != null && !TextUtils.isEmpty(string) && string.equals(baseConfigItem.globalExtension.interactionType)) {
                                return jSONObject;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int g(BaseConfigItem baseConfigItem) {
        Integer integer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351323622")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-351323622", new Object[]{baseConfigItem})).intValue();
        }
        JSONObject jSONObjectF = f(baseConfigItem);
        if (jSONObjectF == null || (integer = jSONObjectF.getInteger("globalMaxCountOneDay")) == null || integer.intValue() <= 0) {
            return -1;
        }
        return integer.intValue();
    }

    public static PopRequest h(ArrayList<PopRequest> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1204856383")) {
            return (PopRequest) iSurgeon.surgeon$dispatch("-1204856383", new Object[]{arrayList});
        }
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            int i4 = arrayList.get(i3).j().a;
            if (i4 > i2) {
                i = i3;
                i2 = i4;
            }
        }
        if (i >= 0) {
            String strD = k.D(arrayList.get(i));
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                PopRequest popRequest = arrayList.get(i5);
                if (popRequest != null && popRequest.e() == 2 && i5 != i) {
                    HashMap map = new HashMap();
                    map.put("isForcePop", "0");
                    map.put("pkID", strD);
                    t30.k.i(popRequest, map);
                }
            }
        }
        if (i >= 0) {
            return arrayList.get(i);
        }
        return null;
    }

    public static int k(BaseConfigItem baseConfigItem) {
        Integer integer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193343290")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-193343290", new Object[]{baseConfigItem})).intValue();
        }
        JSONObject jSONObjectF = f(baseConfigItem);
        if (jSONObjectF == null || (integer = jSONObjectF.getInteger("pageMaxCountOneDay")) == null || integer.intValue() <= 0) {
            return -1;
        }
        return integer.intValue();
    }

    public static void v(BaseConfigItem baseConfigItem, Event event, long j, int i) {
        String str;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "739292282")) {
            iSurgeon.surgeon$dispatch("739292282", new Object[]{baseConfigItem, event, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            String str3 = baseConfigItem.uuid;
            String str4 = InitSecurityBridge.BLANK_STRING;
            if (str3 == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("uuid", str3);
            String str5 = baseConfigItem.indexID;
            if (str5 == null) {
                str5 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("indexId", str5);
            if (event == null || (str = event.curPage) == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            map.put("pageName", str);
            BaseConfigItem.GlobalExtension globalExtension = baseConfigItem.globalExtension;
            if (globalExtension != null && (str2 = globalExtension.interactionType) != null) {
                str4 = str2;
            }
            map.put("interactionType", str4);
            map.put("actualIntervalSecs", String.valueOf(j / 1000));
            map.put("requiredIntervalSecs", String.valueOf(i));
            j.e("LMConfigCheck_globalFreqIntervalSecs", map);
        } catch (Throwable th) {
            t30.j.b("LayerInfo_trackGlobalFreqIntervalBlocked", th);
        }
    }

    public final void b(ArrayList<PopRequest> arrayList) {
        PopRequest popRequest;
        int i;
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "389718312")) {
            iSurgeon.surgeon$dispatch("389718312", new Object[]{this, arrayList});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1013862882")) {
            iSurgeon2.surgeon$dispatch("1013862882", new Object[]{this, arrayList});
        } else if (arrayList != null) {
            Iterator<PopRequest> it = arrayList.iterator();
            while (it.hasNext()) {
                PopRequest next = it.next();
                if (!a(next)) {
                    it.remove();
                    k30.b.a(next, PopRequest.Status.REMOVED);
                }
            }
        }
        ArrayList<PopRequest> arrayList2 = arrayList == null ? new ArrayList<>() : arrayList;
        PopRequest popRequest2 = this.a;
        if (popRequest2 != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "225003780")) {
                popRequest = (PopRequest) iSurgeon3.surgeon$dispatch("225003780", new Object[]{arrayList2, popRequest2});
            } else {
                int i2 = -1;
                int i3 = -1;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (arrayList2.get(i4).j().c && (i = arrayList2.get(i4).j().a) > i3) {
                        i2 = i4;
                        i3 = i;
                    }
                }
                if (i2 >= 0) {
                    String strD = k.D(arrayList2.get(i2));
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        PopRequest popRequest3 = arrayList2.get(i5);
                        if (popRequest3 != null && popRequest3.e() == 2 && popRequest3.j() != null && popRequest3.j().c && i5 != i2) {
                            HashMap map = new HashMap();
                            map.put("isForcePop", "1");
                            map.put("pkID", strD);
                            t30.k.i(popRequest3, map);
                        }
                    }
                }
                popRequest = null;
                PopRequest popRequest4 = i2 >= 0 ? arrayList2.get(i2) : null;
                if (popRequest4 == null || popRequest4.j().a > popRequest2.j().a) {
                    popRequest = popRequest4;
                } else {
                    String strD2 = k.D(popRequest2);
                    HashMap map2 = new HashMap();
                    map2.put("isForcePop", "1");
                    map2.put("pkID", strD2);
                    t30.k.i(popRequest4, map2);
                }
            }
            if (popRequest != null) {
                this.c = true;
                this.a.i().B = OnePopModule.OnePopLoseReasonCode.LMLifeCycleForceDrop;
                k30.b.a(this.a, PopRequest.Status.FORCE_REMOVED);
                f.g("pageLifeCycle", k.E(this.a), "onReady.forceDrop", new Object[0]);
                this.b.f(k.B(this.a));
                this.a = popRequest;
                arrayList2.remove(popRequest);
            } else {
                if (this.d) {
                    this.c = true;
                }
                arrayList2.remove(this.a);
            }
            for (PopRequest popRequest5 : arrayList2) {
                if (popRequest5.j().b) {
                    this.b.a(popRequest5);
                    k30.b.a(popRequest5, PopRequest.Status.ENQUEUED);
                } else {
                    popRequest5.i().B = OnePopModule.OnePopLoseReasonCode.LMLifeCycleDrop;
                    l30.c.d((k) popRequest5);
                    k30.b.a(popRequest5, PopRequest.Status.REMOVED);
                    f.g("pageLifeCycle", k.E(popRequest5), "onReady.drop", new Object[0]);
                }
            }
            z = false;
            if (popRequest != null && popRequest.g() == null) {
                f.g("pageLifeCycle", k.E(popRequest), "onReady.directlyShow", new Object[0]);
                k30.b.a(popRequest, PopRequest.Status.READY);
            }
        } else {
            if (arrayList2.isEmpty()) {
                this.d = false;
                return;
            }
            PopRequest popRequestH = h(arrayList2);
            this.a = popRequestH;
            this.c = true;
            arrayList2.remove(popRequestH);
            for (PopRequest popRequest6 : arrayList2) {
                if (popRequest6.j().b) {
                    this.b.a(popRequest6);
                    k30.b.a(popRequest6, PopRequest.Status.ENQUEUED);
                } else {
                    popRequest6.i().B = OnePopModule.OnePopLoseReasonCode.LMLifeCycleDrop;
                    l30.c.d((k) popRequest6);
                    k30.b.a(popRequest6, PopRequest.Status.REMOVED);
                    f.g("pageLifeCycle", k.E(popRequest6), "onReady.drop", new Object[0]);
                }
            }
            PopRequest popRequest7 = this.a;
            if (popRequest7 != null && popRequest7.g() == null) {
                f.g("pageLifeCycle", k.E(this.a), "onReady.directlyShow", new Object[0]);
                k30.b.a(this.a, PopRequest.Status.READY);
            }
            z = false;
        }
        this.d = z;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733927051")) {
            iSurgeon.surgeon$dispatch("-1733927051", new Object[]{this});
        } else {
            this.c = false;
        }
    }

    public final View d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "913653097") ? (View) iSurgeon.surgeon$dispatch("913653097", new Object[]{this}) : this.i;
    }

    public final PopRequest e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "492672002") ? (PopRequest) iSurgeon.surgeon$dispatch("492672002", new Object[]{this}) : this.a;
    }

    public final ViewGroup i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1083314169") ? (ViewGroup) iSurgeon.surgeon$dispatch("-1083314169", new Object[]{this}) : this.h;
    }

    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1451695163") ? ((Integer) iSurgeon.surgeon$dispatch("1451695163", new Object[]{this})).intValue() : this.e;
    }

    public final void l(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1216963504")) {
            iSurgeon.surgeon$dispatch("-1216963504", new Object[]{this, popRequest});
        } else if (popRequest.o() && popRequest == this.a && popRequest.l() == PopRequest.Status.SHOWING) {
            this.d = true;
        }
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1454061520") ? ((Boolean) iSurgeon.surgeon$dispatch("-1454061520", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1137470183") ? ((Boolean) iSurgeon.surgeon$dispatch("-1137470183", new Object[]{this})).booleanValue() : this.d;
    }

    public final int o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825887950")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1825887950", new Object[]{this})).intValue();
        }
        int i = this.f + 1;
        this.f = i;
        return i;
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1159575220")) {
            iSurgeon.surgeon$dispatch("1159575220", new Object[]{this});
        } else if (this.a == null) {
            this.f = 0;
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651396345")) {
            iSurgeon.surgeon$dispatch("651396345", new Object[]{this});
        } else {
            this.c = true;
        }
    }

    public final void r(ArrayList<PopRequest> arrayList) {
        PopRequest popRequestD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133545465")) {
            iSurgeon.surgeon$dispatch("-2133545465", new Object[]{this, arrayList});
            return;
        }
        String strB = k.B(this.a);
        if (arrayList.contains(this.a)) {
            this.c = true;
            k30.b.a(this.a, PopRequest.Status.REMOVED);
            arrayList.remove(this.a);
            this.a = null;
            this.d = false;
        }
        Iterator<PopRequest> it = arrayList.iterator();
        while (it.hasNext()) {
            k30.b.a(it.next(), PopRequest.Status.REMOVED);
        }
        this.b.e(strB, arrayList);
        if (this.a == null) {
            while (true) {
                popRequestD = this.b.d(strB);
                if (popRequestD == null || a(popRequestD)) {
                    break;
                } else {
                    k30.b.a(popRequestD, PopRequest.Status.REMOVED);
                }
            }
            if (popRequestD == null) {
                f.f("LayerInfo.removePopRequests.syncFirstShowPopProcessDone1.", new Object[0]);
                u();
                return;
            }
            this.a = popRequestD;
            this.c = true;
            if (popRequestD.g() == null) {
                k30.b.a(popRequestD, PopRequest.Status.READY);
            }
        }
    }

    public final void s(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-132519425")) {
            iSurgeon.surgeon$dispatch("-132519425", new Object[]{this, view});
        } else {
            this.i = view;
        }
    }

    public final void t(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372800255")) {
            iSurgeon.surgeon$dispatch("-372800255", new Object[]{this, viewGroup});
        } else {
            this.h = viewGroup;
        }
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848339550")) {
            iSurgeon.surgeon$dispatch("-848339550", new Object[]{this});
            return;
        }
        f.f("LayerInfo.syncFirstShowPopProcessDone.", new Object[0]);
        a aVar = this.g;
        if (aVar != null) {
            ((com.aliexpress.android.globalhouyi.layermanager.a) aVar).f(this.a);
        }
    }
}
