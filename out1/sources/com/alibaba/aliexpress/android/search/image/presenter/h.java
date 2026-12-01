package com.alibaba.aliexpress.android.search.image.presenter;

import android.util.Log;
import com.alibaba.aliexpress.android.search.core.ahe.CommonAHEModsBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiSearchImgResultCallback;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nImageSearchV3Presenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchV3Presenter.kt\ncom/alibaba/aliexpress/android/search/image/presenter/ImageSearchV3Presenter$arousePop$2\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1017:1\n24#2,4:1018\n24#2,4:1023\n24#2,4:1027\n24#2,4:1031\n24#2,4:1035\n24#2,4:1039\n1#3:1022\n*S KotlinDebug\n*F\n+ 1 ImageSearchV3Presenter.kt\ncom/alibaba/aliexpress/android/search/image/presenter/ImageSearchV3Presenter$arousePop$2\n*L\n917#1:1018,4\n924#1:1023,4\n931#1:1027,4\n947#1:1031,4\n963#1:1035,4\n969#1:1039,4\n*E\n"})
public final class h implements IGlobalHouyiSearchImgResultCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w9.a f7256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageSearchV3Presenter f7257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<w9.a> f7258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7259d;

    public h(ImageSearchV3Presenter imageSearchV3Presenter, ArrayList arrayList, List list, w9.a aVar) {
        this.f7256a = aVar;
        this.f7257b = imageSearchV3Presenter;
        this.f7258c = list;
        this.f7259d = arrayList;
    }

    public static void a(ImageSearchV3Presenter imageSearchV3Presenter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "363568015")) {
            iSurgeon.surgeon$dispatch("363568015", new Object[]{imageSearchV3Presenter});
            return;
        }
        kotlin.jvm.internal.i.f(imageSearchV3Presenter, "this$0");
        ANCContainerView aNCContainerView = imageSearchV3Presenter.f7211c;
        if (aNCContainerView != null) {
            ANCContainerView.scrollToPosition$default(aNCContainerView, 0, 0, false, 6, (Object) null);
        } else {
            kotlin.jvm.internal.i.o("ancContainer");
            throw null;
        }
    }

    public final void onFailure() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1854005784")) {
            iSurgeon.surgeon$dispatch("1854005784", new Object[]{this});
        } else {
            tb.a.f16105a.a();
        }
    }

    public final void onSuccess(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Object obj;
        cb.a aVarT;
        b bVarE;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "907058727")) {
            iSurgeon.surgeon$dispatch("907058727", new Object[]{this, str, str2, str3, str4});
            return;
        }
        if (str == null || str.length() == 0 || str3 == null || str3.length() == 0 || str4 == null || str4.length() == 0) {
            tb.a.f16105a.a();
            return;
        }
        try {
            obj = Result.constructor-impl(JSON.parseObject(str4));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            tb.a.f16105a.a();
            return;
        }
        w9.a aVar = this.f7256a;
        BaseSearchBean bean = aVar.getBean();
        CommonAHEModsBean commonAHEModsBean = bean instanceof CommonAHEModsBean ? (CommonAHEModsBean) bean : null;
        if (commonAHEModsBean == null) {
            tb.a.f16105a.a();
            return;
        }
        commonAHEModsBean.setTemplateName(str);
        commonAHEModsBean.setTemplateUrl(str3);
        commonAHEModsBean.setTemplateVersion(str2);
        commonAHEModsBean.setData(jSONObject);
        ImageSearchV3Presenter imageSearchV3Presenter = this.f7257b;
        b bVarE2 = imageSearchV3Presenter.C.e();
        Integer numValueOf = bVarE2 != null ? Integer.valueOf(bVarE2.U()) : null;
        eb.d dVar = imageSearchV3Presenter.C;
        if (numValueOf != null && (bVarE = dVar.e()) != null) {
            b bVarE3 = dVar.e();
            Integer numValueOf2 = bVarE3 != null ? Integer.valueOf(bVarE3.U()) : null;
            kotlin.jvm.internal.i.c(numValueOf2);
            bVarE.d0(numValueOf2.intValue() + 1);
        }
        b bVarE4 = dVar.e();
        List<w9.a> cells = (bVarE4 == null || (aVarT = bVarE4.T()) == null) ? null : aVarT.getCells();
        if (cells == null) {
            tb.a.f16105a.a();
            return;
        }
        cells.add(0, aVar);
        c cVar = imageSearchV3Presenter.f7222n;
        if (cVar != null) {
            cVar.e(ImageSearchV3Presenter.e(imageSearchV3Presenter, this.f7258c, cells), this.f7259d);
        }
        ANCContainerView aNCContainerView = imageSearchV3Presenter.f7211c;
        if (aNCContainerView == null) {
            kotlin.jvm.internal.i.o("ancContainer");
            throw null;
        }
        aNCContainerView.postDelayed(new g(imageSearchV3Presenter, i10), 100L);
        if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
            cells.size();
        }
    }
}
