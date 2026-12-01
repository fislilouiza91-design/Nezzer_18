package com.alibaba.android.umbrella.link;

import aq0.a0;
import com.alibaba.android.umbrella.trace.UmbrellaInfo;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f9258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f9259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f9260g;

    public f(h hVar, String str, String str2, String str3, String str4, String str5, Map map) {
        this.f9260g = hVar;
        this.f9254a = str;
        this.f9255b = str2;
        this.f9256c = str3;
        this.f9257d = str4;
        this.f9258e = str5;
        this.f9259f = map;
    }

    @Override // com.alibaba.android.umbrella.link.j.a
    public final void a() {
        HashMap map;
        h hVar = this.f9260g;
        tu1.f fVar = hVar.f9270a;
        String str = this.f9254a;
        String str2 = this.f9255b;
        String str3 = this.f9256c;
        if (fVar.d(str, str2, str3, CodeInputView.EMPTY_TEXT)) {
            return;
        }
        String strA = h.a(hVar, str, str2, str3, this.f9257d);
        Map map2 = this.f9259f;
        if (map2 == null) {
            map = null;
        } else {
            map = new HashMap();
            map.putAll(map2);
        }
        UmbrellaInfo umbrellaInfo = new UmbrellaInfo();
        umbrellaInfo.tagId = this.f9258e;
        umbrellaInfo.tagVersion = strA;
        umbrellaInfo.mainBizName = str;
        umbrellaInfo.childBizName = str2;
        umbrellaInfo.featureType = str3;
        umbrellaInfo.samplingRate = null;
        umbrellaInfo.invokePage = null;
        umbrellaInfo.invokePageUrl = null;
        umbrellaInfo.args = map;
        AppMonitor.Alarm.commitSuccess(UmbrellaTracker.PURCHASE_MODULE, a0.b(new StringBuilder(UmbrellaTracker.PURCHASE_POINT_PRE), umbrellaInfo.mainBizName, UmbrellaTracker.PURCHASE_POINT_POST), umbrellaInfo.toJsonString());
    }
}
