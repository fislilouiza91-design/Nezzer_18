package com.alibaba.aliexpress.android.search.core.ahe.common;

import android.view.View;
import com.alibaba.global.verifysdk.sms.SMSOTPVerifyFragment;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aeaicart.ui.CartPageFragment;
import com.aliexpress.android.placeorder.ui.half.SemiSummaryPageFragment;
import com.aliexpress.module.addon.service.floor.CardFloorContainer;
import com.aliexpress.module.imagesearch.biz.realtimesearh.pipeline.nodes.f;
import com.aliexpress.module.navigation.HttpDispatcherActivity;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import com.taobao.opentracing.api.Span;
import com.taobao.tao.log.logger.SpanLogger;
import o61.f0;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6822b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f6821a = i10;
        this.f6822b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6821a) {
            case 0:
                CommonAHEAdapterDelegate$CommonAHEExtFloorHolder.p0((CommonAHEAdapterDelegate$CommonAHEExtFloorHolder) this.f6822b);
                break;
            case 1:
                SMSOTPVerifyFragment.V2((View) this.f6822b);
                break;
            case 2:
                CartPageFragment.O2((CartPageFragment) this.f6822b);
                break;
            case 3:
                SemiSummaryPageFragment.K2((ANCContainerView) this.f6822b);
                break;
            case 4:
                f.i((f) this.f6822b);
                break;
            case 5:
                HttpDispatcherActivity httpDispatcherActivity = (HttpDispatcherActivity) this.f6822b;
                if (!httpDispatcherActivity.e) {
                    httpDispatcherActivity.u();
                }
                break;
            case 6:
                SkyCreatePasskeyActivity.v((SkyCreatePasskeyActivity) this.f6822b);
                break;
            case 7:
                SpanLogger.b((Span) this.f6822b);
                break;
            case 8:
                g0.p((f0) this.f6822b);
                break;
            case 9:
                CardFloorContainer.c((CardFloorContainer) this.f6822b);
                break;
            default:
                yq0.a.b((yq0.a) this.f6822b);
                break;
        }
    }
}
