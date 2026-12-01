package com.aliexpress.android.globalhouyiadapter.provider;

import aj1.j;
import android.app.Activity;
import android.app.Application;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.k;
import c40.h;
import c40.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.info.frequency.c;
import com.aliexpress.android.globalhouyi.info.frequency.d;
import com.aliexpress.android.globalhouyi.info.misc.PopMiscInfoFileHelper;
import com.aliexpress.android.globalhouyi.info.misc.PopMiscInfoFileHelperNew;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PopxListResult;
import com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback;
import com.aliexpress.android.globalhouyiadapter.service.res.IFetchResourceCallback;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerWebView;
import com.aliexpress.framework.base.AEBasicFragment;
import f30.b;
import java.util.HashMap;
import java.util.Map;
import w30.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class GlobalHouyiServiceImpl extends IGlobalHouyiService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "GlobalHouyiServiceImpl";

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void clearFatigueInDebugMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974698714")) {
            iSurgeon.surgeon$dispatch("974698714", new Object[]{this});
            return;
        }
        if (AEHouyiProcessor.H()) {
            try {
                b.d().clearPopCounts();
                c.r().d();
                d.j().d();
                PopMiscInfoFileHelper.m().clearConfigPercentInfo();
                PopMiscInfoFileHelperNew.g().clearConfigPercentInfo();
                a.a.b();
                t30.d.a();
            } catch (Exception e) {
                l.a("clearFatigueInDebugMode", e);
            }
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void clearFragmentPopTrace(@NonNull AEBasicFragment aEBasicFragment, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147665585")) {
            iSurgeon.surgeon$dispatch("-1147665585", new Object[]{this, aEBasicFragment, str});
        } else {
            AEHouyiProcessor.s().m(aEBasicFragment, str);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    @Nullable
    public Activity getCurrentActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1456695967") ? (Activity) iSurgeon.surgeon$dispatch("-1456695967", new Object[]{this}) : AEHouyiProcessor.s().r();
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void getPopPureView(Activity activity, String str, double d, Map<String, String> map, AEPopLayerPureViewCallback aEPopLayerPureViewCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551267560")) {
            iSurgeon.surgeon$dispatch("-551267560", new Object[]{this, activity, str, Double.valueOf(d), map, aEPopLayerPureViewCallback});
        } else {
            AEHouyiProcessor.s().v(activity, str, d, map, aEPopLayerPureViewCallback);
        }
    }

    public void init(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-428893002")) {
            iSurgeon.surgeon$dispatch("-428893002", new Object[]{this, application});
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void initialize(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58008010")) {
            iSurgeon.surgeon$dispatch("-58008010", new Object[]{this, application});
        } else {
            AEHouyiProcessor.s().F(application);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public boolean instanceOfPopLayerWebView(ViewParent viewParent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "707242856") ? ((Boolean) iSurgeon.surgeon$dispatch("707242856", new Object[]{this, viewParent})).booleanValue() : viewParent instanceof PopLayerWebView;
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public boolean isPoplayerShowing() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "873676474") ? ((Boolean) iSurgeon.surgeon$dispatch("873676474", new Object[]{this})).booleanValue() : h.e();
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void popxListUpdateRequest(Activity activity, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677871741")) {
            iSurgeon.surgeon$dispatch("-1677871741", new Object[]{this, activity, map});
            return;
        }
        try {
            AEHouyiProcessor.s().J(activity, map);
        } catch (Exception unused) {
            HashMap map2 = new HashMap();
            map2.put("popTrackTag", "true");
            map2.put("message", "popxListUpdateRequestException");
            j.e("popxListUpdateRequestException", map2);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void processDataAndTriggerImmediately(PopxListResult popxListResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017497051")) {
            iSurgeon.surgeon$dispatch("-1017497051", new Object[]{this, popxListResult});
        } else {
            AEHouyiProcessor.s().L(popxListResult);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public com.alibaba.aliexpress.masonry.track.visibility.c requestPopLayerFragmentVisibilityCallBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1518330705") ? (com.alibaba.aliexpress.masonry.track.visibility.c) iSurgeon.surgeon$dispatch("-1518330705", new Object[]{this}) : new VisibilityCallBack();
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void runtimePullRequest(Activity activity, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270399180")) {
            iSurgeon.surgeon$dispatch("270399180", new Object[]{this, activity, map});
            return;
        }
        try {
            AEHouyiProcessor.s().R(activity, map);
        } catch (Exception e) {
            HashMap mapB = k.b("popTrackTag", "true");
            mapB.put("message", e.getMessage());
            j.e("runtimePullRequestException", mapB);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void showFloatNotice(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848938980")) {
            iSurgeon.surgeon$dispatch("1848938980", new Object[]{this, str});
        } else {
            AEHouyiProcessor.s().S(str);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void showHomePoplayer(Activity activity, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "423344773")) {
            iSurgeon.surgeon$dispatch("423344773", new Object[]{this, activity, Boolean.valueOf(z)});
            return;
        }
        try {
            PopLayer.m().i().onActivityResumed(activity);
            AEHouyiProcessor.s().T(activity, z);
        } catch (Exception e) {
            l.a("showHomePoplayer", e);
            e.printStackTrace();
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void showPopLayer(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401355576")) {
            iSurgeon.surgeon$dispatch("1401355576", new Object[]{this, activity, str});
        } else {
            AEHouyiProcessor.s().U(activity, str);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void showPopLayerByData(Activity activity, String str, IFetchResourceCallback iFetchResourceCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632518995")) {
            iSurgeon.surgeon$dispatch("-632518995", new Object[]{this, activity, str, iFetchResourceCallback});
        } else {
            AEHouyiProcessor.s().X(activity, str, iFetchResourceCallback);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void showPopLayerByUri(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "817026229")) {
            iSurgeon.surgeon$dispatch("817026229", new Object[]{this, activity, str});
        } else {
            AEHouyiProcessor.s().Y(activity, str);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void showPopLayerDirectly(Activity activity, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601417108")) {
            iSurgeon.surgeon$dispatch("-601417108", new Object[]{this, activity, str, str2});
        } else {
            AEHouyiProcessor.s().Z(activity, str, str2);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void showWebPopLayer(Activity activity, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "867695673")) {
            iSurgeon.surgeon$dispatch("867695673", new Object[]{this, activity, map});
        } else {
            AEHouyiProcessor.s().a0(activity, map);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void syncPopLayerRule(b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1242764081")) {
            iSurgeon.surgeon$dispatch("1242764081", new Object[]{this, bVar});
        } else {
            AEHouyiProcessor.s().c0(bVar, true, null);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void triggerShakeAndWin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950166822")) {
            iSurgeon.surgeon$dispatch("950166822", new Object[]{this});
        } else {
            h40.b.a.n();
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void getPopPureView(Activity activity, String str, double d, Map<String, String> map, String str2, AEPopLayerPureViewCallback aEPopLayerPureViewCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1392227682")) {
            iSurgeon.surgeon$dispatch("1392227682", new Object[]{this, activity, str, Double.valueOf(d), map, str2, aEPopLayerPureViewCallback});
        } else {
            AEHouyiProcessor.s().w(activity, str, d, map, str2, aEPopLayerPureViewCallback);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void showPopLayer(Activity activity, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1899467049")) {
            iSurgeon.surgeon$dispatch("-1899467049", new Object[]{this, activity, map});
        } else {
            AEHouyiProcessor.s().V(activity, map);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void showWebPopLayer(Activity activity, Map<String, String> map, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508239811")) {
            iSurgeon.surgeon$dispatch("1508239811", new Object[]{this, activity, map, str});
        } else {
            AEHouyiProcessor.s().b0(activity, map, str);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void syncPopLayerRule(b61.b bVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-128973373")) {
            iSurgeon.surgeon$dispatch("-128973373", new Object[]{this, bVar, Boolean.valueOf(z)});
        } else {
            AEHouyiProcessor.s().c0(bVar, z, null);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService
    public void showPopLayer(AEBasicFragment aEBasicFragment, String str, String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1832216297")) {
            iSurgeon.surgeon$dispatch("-1832216297", new Object[]{this, aEBasicFragment, str, str2, Boolean.valueOf(z)});
        } else {
            AEHouyiProcessor.s().W(aEBasicFragment, str, str2, z);
        }
    }
}
