package com.alibaba.android.umbrella.link;

import aq0.a0;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.trace.UmbrellaInfo;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f9265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f9266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f9267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f9268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f9269i;

    public g(h hVar, String str, String str2, String str3, String str4, String str5, String str6, Map map, String str7) {
        this.f9269i = hVar;
        this.f9261a = str;
        this.f9262b = str2;
        this.f9263c = str3;
        this.f9264d = str4;
        this.f9265e = str5;
        this.f9266f = str6;
        this.f9267g = map;
        this.f9268h = str7;
    }

    @Override // com.alibaba.android.umbrella.link.j.a
    public final void a() {
        Object obj;
        HashMap map;
        h hVar = this.f9269i;
        tu1.f fVar = hVar.f9270a;
        String str = this.f9261a;
        String str2 = this.f9262b;
        String str3 = this.f9263c;
        String str4 = this.f9264d;
        Integer numValueOf = null;
        if (!fVar.d(str, str2, str3, str4)) {
            String strA = h.a(hVar, str, str2, str3, this.f9265e);
            Map map2 = this.f9267g;
            if (map2 == null) {
                map = null;
            } else {
                map = new HashMap();
                map.putAll(map2);
            }
            UmbrellaInfo umbrellaInfo = new UmbrellaInfo();
            umbrellaInfo.tagId = this.f9266f;
            umbrellaInfo.tagVersion = strA;
            umbrellaInfo.mainBizName = str;
            umbrellaInfo.childBizName = str2;
            umbrellaInfo.featureType = str3;
            umbrellaInfo.samplingRate = null;
            umbrellaInfo.invokePage = null;
            umbrellaInfo.invokePageUrl = null;
            umbrellaInfo.args = map;
            AppMonitor.Alarm.commitFail(UmbrellaTracker.PURCHASE_MODULE, a0.b(new StringBuilder(UmbrellaTracker.PURCHASE_POINT_PRE), umbrellaInfo.mainBizName, UmbrellaTracker.PURCHASE_POINT_POST), umbrellaInfo.toJsonString(), str4, this.f9268h);
        }
        b<c> bVar = hVar.f9272c;
        androidx.collection.f<Integer, c> fVar2 = bVar.f9235a;
        Iterator<c> it = fVar2.snapshot().values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str5 = CodeInputView.EMPTY_TEXT;
            if (!zHasNext) {
                break;
            }
            c next = it.next();
            if (!a.f9233b) {
                a.f9233b = true;
                DimensionSet dimensionSetCreate = DimensionSet.create(a.f9232a);
                for (UMDimKey uMDimKey : UMDimKey.values()) {
                    dimensionSetCreate.addDimension(uMDimKey.getUmbName());
                }
                AppMonitor.register("Page_Umbrella_Govern", "Monitor_Umbrella_Link", MeasureSet.create(a.f9234c), dimensionSetCreate);
            }
            HashMap map3 = new HashMap();
            a.a(map3, "umb1", next.f9237a);
            a.a(map3, "umb2", next.f9238b);
            a.a(map3, "umb3", next.f9239c);
            l lVar = next.f9240d;
            if (lVar != null) {
                str5 = lVar.f9276a;
            }
            a.a(map3, "umb4", str5);
            a.a(map3, "umb5", next.f9241e);
            a.a(map3, "umb6", next.f9242f);
            a.a(map3, "umb7", next.f9243g);
            a.a(map3, "umb8", next.f9244h);
            a.a(map3, "umb9", next.f9245i);
            a.a(map3, "umb10", Integer.valueOf(next.f9246j));
            a.a(map3, "umb11", Integer.valueOf(next.f9247k));
            a.a(map3, "umb12", next.f9250n);
            Map<UMDimKey, Object> map4 = next.f9248l;
            if (map4 != null && !map4.isEmpty()) {
                for (Map.Entry<UMDimKey, Object> entry : map4.entrySet()) {
                    a.a(map3, entry.getKey().getUmbName(), entry.getValue());
                }
            }
            d dVar = next.f9249m;
            if (dVar != null) {
                HashMap map5 = dVar.f9251a;
                if (map5.containsKey("responseString") && (obj = map5.get("responseString")) != null) {
                    String strValueOf = String.valueOf(obj);
                    if (strValueOf.length() > 25600) {
                        map5.put("responseString", strValueOf.substring(0, 25600));
                    }
                }
                a.a(map3, "umb20", map5);
            }
            AppMonitor.Stat.commit("Page_Umbrella_Govern", "Monitor_Umbrella_Link", DimensionValueSet.fromStringMap(map3), 0.0d);
        }
        fVar2.evictAll();
        bVar.f9236b.set(0);
        String strA2 = ((ci.b) fVar.a).a("maxLinkCount", CodeInputView.EMPTY_TEXT);
        if (m.b(strA2)) {
            try {
                numValueOf = Integer.valueOf(strA2);
            } catch (Throwable unused) {
            }
        }
        int iMax = numValueOf == null ? 300 : Math.max(30, numValueOf.intValue());
        androidx.collection.f<Integer, c> fVar3 = bVar.f9235a;
        if (fVar3.maxSize() == iMax) {
            return;
        }
        fVar3.resize(iMax);
    }
}
