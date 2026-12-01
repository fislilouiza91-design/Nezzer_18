package com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.presenter;

import cb0.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.NSAssignBenefitSendFacade;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.RawApiCfg;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.ReceiveCouponView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.Pack;
import hc.f;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0012\u001a\u00020\n2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/presenter/AssignBenefitPresenter;", "Lcom/aliexpress/framework/base/h;", "Lcb0/b;", "manager", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/ReceiveCouponView;", "mCouponView", "<init>", "(Lcb0/b;Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/ReceiveCouponView;)V", "Lcom/aliexpress/service/task/task/BusinessResult;", "result", "Lkotlin/l;", "onBusinessResultImpl", "(Lcom/aliexpress/service/task/task/BusinessResult;)V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "requests", InitSecurityBridge.BLANK_STRING, "extraParams", "receiveShoppingCoupon", "(Ljava/util/Map;Ljava/util/Map;)V", "Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/ReceiveCouponView;", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AssignBenefitPresenter extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final ReceiveCouponView mCouponView;

    public AssignBenefitPresenter(@Nullable b bVar, @Nullable ReceiveCouponView receiveCouponView) {
        super(bVar);
        this.mCouponView = receiveCouponView;
    }

    public void onBusinessResultImpl(@Nullable BusinessResult result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1357191032")) {
            iSurgeon.surgeon$dispatch("-1357191032", new Object[]{this, result});
            return;
        }
        ReceiveCouponView receiveCouponView = this.mCouponView;
        if (receiveCouponView != null) {
            receiveCouponView.recoverLoadingStatus();
        }
        ReceiveCouponView receiveCouponView2 = this.mCouponView;
        if (receiveCouponView2 == null) {
            return;
        }
        receiveCouponView2.handleResult(result);
    }

    public final void receiveShoppingCoupon(@NotNull Map<String, String> requests, @Nullable Map<String, ? extends Object> extraParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656941846")) {
            iSurgeon.surgeon$dispatch("-656941846", new Object[]{this, requests, extraParams});
            return;
        }
        i.f(requests, "requests");
        ReceiveCouponView receiveCouponView = this.mCouponView;
        if (receiveCouponView != null) {
            receiveCouponView.setLoadingStatus();
        }
        String[] strArr = RawApiCfg.buffett_benefitSendFacade_assign;
        NSAssignBenefitSendFacade nSAssignBenefitSendFacade = new NSAssignBenefitSendFacade(strArr[0], strArr[1], strArr[2], strArr[3]);
        nSAssignBenefitSendFacade.putRequests(requests);
        f fVar = new f(9201);
        fVar.l(((h) this).taskManager).k(nSAssignBenefitSendFacade).g(this);
        if (extraParams != null && !extraParams.isEmpty()) {
            Pack pack = new Pack();
            for (Map.Entry<String, ? extends Object> entry : extraParams.entrySet()) {
                pack.put(entry.getKey(), entry.getValue());
            }
            fVar.i(pack);
        }
        execute(fVar.f());
    }
}
