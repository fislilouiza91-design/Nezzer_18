package com.aliexpress.android.order.ui;

import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.module.push.service.subscribe.AheSubscribeViewCallback;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderNoticeHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/order/viewmodel/z;", "Lcom/aliexpress/module/push/service/subscribe/AheSubscribeViewCallback;", "Lcom/aliexpress/service/eventcenter/a;", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderNoticeHolder extends ANCHolder<com.aliexpress.android.order.viewmodel.z> implements AheSubscribeViewCallback, com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final /* synthetic */ int e = 0;

    @NotNull
    public final FrameLayout a;

    @Nullable
    public View b;

    @Nullable
    public com.aliexpress.android.order.viewmodel.z c;
    public boolean d;

    public static final class a implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "405874528")) {
                iSurgeon.surgeon$dispatch("405874528", new Object[]{this, view});
                return;
            }
            kotlin.jvm.internal.i.f(view, "v");
            int i = OrderNoticeHolder.e;
            OrderNoticeHolder.this.U();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-673098787")) {
                iSurgeon.surgeon$dispatch("-673098787", new Object[]{this, view});
            } else {
                kotlin.jvm.internal.i.f(view, "v");
                OrderNoticeHolder.S(OrderNoticeHolder.this);
            }
        }
    }

    public OrderNoticeHolder(@NotNull View view) {
        super(view);
        this.a = (FrameLayout) view;
        view.addOnAttachStateChangeListener(new a());
    }

    public static final void S(OrderNoticeHolder orderNoticeHolder) {
        orderNoticeHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-694738186")) {
            iSurgeon.surgeon$dispatch("-694738186", new Object[]{orderNoticeHolder});
            return;
        }
        try {
            if (orderNoticeHolder.d) {
                orderNoticeHolder.d = false;
                EventCenter.b().f(orderNoticeHolder);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void T() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-904351213")) {
            iSurgeon.surgeon$dispatch("-904351213", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.a;
        frameLayout.removeAllViews();
        this.b = null;
        this.c = null;
        frameLayout.setVisibility(8);
    }

    public final void U() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446249315")) {
            iSurgeon.surgeon$dispatch("-1446249315", new Object[]{this});
            return;
        }
        try {
            if (!this.d) {
                EventCenter.b().e(this, new EventType[]{EventType.build("tapSettingsAuthBar", SecExceptionCode.SEC_ERROR_ATLAS_ENC)});
                this.d = true;
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void V() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1423373336")) {
            iSurgeon.surgeon$dispatch("1423373336", new Object[]{this});
            return;
        }
        try {
            View view = this.b;
            FrameLayout frameLayout = this.a;
            if (view != null) {
                frameLayout.removeView(view);
            }
            this.b = null;
            frameLayout.setVisibility(8);
            frameLayout.requestLayout();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        Object obj;
        com.aliexpress.android.order.viewmodel.z zVar = (com.aliexpress.android.order.viewmodel.z) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1969748850")) {
            iSurgeon.surgeon$dispatch("-1969748850", new Object[]{this, zVar});
            return;
        }
        if (zVar == null) {
            return;
        }
        if (!zVar.N0()) {
            T();
            return;
        }
        U();
        com.aliexpress.android.order.viewmodel.z zVar2 = this.c;
        FrameLayout frameLayout = this.a;
        if (zVar2 == zVar) {
            View view = this.b;
            if ((view != null ? view.getParent() : null) == frameLayout) {
                frameLayout.setVisibility(0);
                View view2 = this.b;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(0);
                return;
            }
        }
        T();
        this.c = zVar;
        IPushService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPushService.class);
        if (serviceInstance == null) {
            frameLayout.setVisibility(8);
            return;
        }
        zVar.O0();
        frameLayout.setVisibility(8);
        try {
            serviceInstance.requestSubscribeDelivery(frameLayout.getContext(), "order", this);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("OrderNoticeHolder", i.a.a(th2, new StringBuilder("request subscribe delivery failed: ")), new Object[0]);
            frameLayout.setVisibility(8);
        }
    }

    public void onEventHandler(@Nullable EventBean event) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1555739171")) {
            iSurgeon.surgeon$dispatch("-1555739171", new Object[]{this, event});
            return;
        }
        if (event != null) {
            try {
                String eventName = event.getEventName();
                int eventId = event.getEventId();
                Object object = event.getObject();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1114456998")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1114456998", new Object[]{this, eventName, Integer.valueOf(eventId), object})).booleanValue();
                } else if (!"tapSettingsAuthBar".equals(eventName) || eventId != 1000 || !"order".equals(object)) {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    V();
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        Result.constructor-impl(kotlin.l.a);
    }

    public final void onFailed(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226741558")) {
            iSurgeon.surgeon$dispatch("1226741558", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, INoCaptchaComponent.errorCode);
        try {
            this.a.setVisibility(8);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void onSuc(@Nullable View view) {
        FrameLayout frameLayout = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-734620728")) {
            iSurgeon.surgeon$dispatch("-734620728", new Object[]{this, view});
            return;
        }
        if (view != null) {
            try {
                if (view.getParent() == null) {
                    this.b = view;
                    view.setVisibility(0);
                    frameLayout.removeAllViews();
                    frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -2));
                    frameLayout.setVisibility(0);
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        Result.constructor-impl(kotlin.l.a);
    }
}
