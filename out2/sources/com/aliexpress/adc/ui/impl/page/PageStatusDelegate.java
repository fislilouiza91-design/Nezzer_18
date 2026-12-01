package com.aliexpress.adc.ui.impl.page;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import as.g;
import as.n;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.t1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.ui.base.BaseAdcActivity;
import com.aliexpress.adc.ui.base.BaseAdcAppFragment;
import com.aliexpress.adc.ui.model.bean.AdcPageStatusBean;
import com.aliexpress.adc.ui.model.mvvm.AdcPageViewModel;
import com.aliexpress.adc.ui.status.AdcErrorView;
import com.aliexpress.adc.ui.status.AdcLoadingView;
import com.aliexpress.adc.utils.x;
import com.aliexpress.adc.utils.y;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PageStatusDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BaseAdcAppFragment a;

    @Nullable
    public FrameLayout b;

    @Nullable
    public AdcErrorView c;

    @Nullable
    public AdcLoadingView d;

    @Nullable
    public g e;

    @Nullable
    public b f;

    public PageStatusDelegate(@NotNull BaseAdcAppFragment baseAdcAppFragment) {
        i.f(baseAdcAppFragment, "fragment");
        this.a = baseAdcAppFragment;
    }

    public static void a(PageStatusDelegate$onCreate$1 pageStatusDelegate$onCreate$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "629393792")) {
            iSurgeon.surgeon$dispatch("629393792", new Object[]{pageStatusDelegate$onCreate$1, obj});
        } else {
            pageStatusDelegate$onCreate$1.invoke(obj);
        }
    }

    public static void b(PageStatusDelegate pageStatusDelegate, View view) {
        PageModel pageModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049806053")) {
            iSurgeon.surgeon$dispatch("-1049806053", new Object[]{pageStatusDelegate, view});
            return;
        }
        i.f(pageStatusDelegate, "this$0");
        AdcPageViewModel adcPageViewModel = (AdcPageViewModel) y.a(pageStatusDelegate.a, AdcPageViewModel.class);
        String str = (adcPageViewModel == null || (pageModel = adcPageViewModel.getPageModel()) == null) ? null : pageModel.url;
        if (str == null) {
            return;
        }
        g gVar = pageStatusDelegate.e;
        if (gVar != null) {
            gVar.loadUrl(str, null);
        }
        pageStatusDelegate.k();
        pageStatusDelegate.e();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8 A[Catch: all -> 0x00c8, TryCatch #0 {all -> 0x00c8, blocks: (B:7:0x0025, B:9:0x002c, B:51:0x00c2, B:13:0x0034, B:15:0x003a, B:19:0x0042, B:22:0x0054, B:27:0x0067, B:29:0x0071, B:32:0x008c, B:34:0x0096, B:36:0x009d, B:38:0x00a3, B:39:0x00a6, B:41:0x00aa, B:47:0x00b8, B:49:0x00bc, B:50:0x00bf), top: B:56:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bc A[Catch: all -> 0x00c8, TryCatch #0 {all -> 0x00c8, blocks: (B:7:0x0025, B:9:0x002c, B:51:0x00c2, B:13:0x0034, B:15:0x003a, B:19:0x0042, B:22:0x0054, B:27:0x0067, B:29:0x0071, B:32:0x008c, B:34:0x0096, B:36:0x009d, B:38:0x00a3, B:39:0x00a6, B:41:0x00aa, B:47:0x00b8, B:49:0x00bc, B:50:0x00bf), top: B:56:0x0025 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public static void c(AdcPageViewModel adcPageViewModel, PageStatusDelegate pageStatusDelegate, EventBean eventBean) {
        AdcErrorView adcErrorView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191573043")) {
            iSurgeon.surgeon$dispatch("-1191573043", new Object[]{adcPageViewModel, pageStatusDelegate, eventBean});
            return;
        }
        i.f(pageStatusDelegate, "this$0");
        try {
            PageModel pageModel = adcPageViewModel.getPageModel();
            String str = pageModel != null ? pageModel.url : null;
            if (str != null) {
                Object obj = eventBean.object;
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null) {
                    int intValue = jSONObject.getIntValue(INoCaptchaComponent.errorCode);
                    String string = jSONObject.getString("pageUrl");
                    if (string != null && w.u(str, er.a.m(x.b(string)), false)) {
                        if (intValue == 302) {
                            String string2 = jSONObject.getString("redirectUrl");
                            if (!TextUtils.isEmpty(string2)) {
                                com.aliexpress.adc.utils.d.c("PageStatusDelegate", "ADCPageErrorEvent, code = 302 , redirectUrl = " + string2);
                                Context context = pageStatusDelegate.a.getContext();
                                if (context != 0) {
                                    lr.a aVarT = ir.c.a().t();
                                    if (aVarT != null) {
                                        i.e(string2, "redirectUrl");
                                        g gVar = pageStatusDelegate.e;
                                        aVarT.b(context, string2, gVar != null ? gVar.getUrl() : null, null);
                                    }
                                    if (context instanceof BaseAdcActivity) {
                                        ((BaseAdcActivity) context).finish();
                                    }
                                    if (intValue != 404 || intValue == 500) {
                                        adcErrorView = pageStatusDelegate.c;
                                        if (adcErrorView != null) {
                                            adcErrorView.setServerErrorStatus();
                                        }
                                        adcPageViewModel.setErrorStatus(true);
                                    }
                                }
                            } else if (intValue != 404) {
                                adcErrorView = pageStatusDelegate.c;
                                if (adcErrorView != null) {
                                    adcErrorView.setServerErrorStatus();
                                }
                                adcPageViewModel.setErrorStatus(true);
                            } else {
                                adcErrorView = pageStatusDelegate.c;
                                if (adcErrorView != null) {
                                    adcErrorView.setServerErrorStatus();
                                }
                                adcPageViewModel.setErrorStatus(true);
                            }
                        } else if (intValue != 404) {
                            adcErrorView = pageStatusDelegate.c;
                            if (adcErrorView != null) {
                                adcErrorView.setServerErrorStatus();
                            }
                            adcPageViewModel.setErrorStatus(true);
                        } else {
                            adcErrorView = pageStatusDelegate.c;
                            if (adcErrorView != null) {
                                adcErrorView.setServerErrorStatus();
                            }
                            adcPageViewModel.setErrorStatus(true);
                        }
                    }
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final void d(PageStatusDelegate pageStatusDelegate) {
        pageStatusDelegate.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "531395535")) {
            iSurgeon.surgeon$dispatch("531395535", new Object[]{pageStatusDelegate});
            return;
        }
        AdcErrorView adcErrorView = pageStatusDelegate.c;
        if (adcErrorView != null) {
            adcErrorView.setVisibility(0);
        }
        AdcLoadingView adcLoadingView = pageStatusDelegate.d;
        if (adcLoadingView != null) {
            adcLoadingView.setVisibility(8);
        }
        FrameLayout frameLayout = pageStatusDelegate.b;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(-1);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945592084")) {
            iSurgeon.surgeon$dispatch("1945592084", new Object[]{this});
            return;
        }
        AdcErrorView adcErrorView = this.c;
        if (adcErrorView != null) {
            adcErrorView.setVisibility(8);
        }
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(0);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "228198304")) {
            iSurgeon.surgeon$dispatch("228198304", new Object[]{this});
            return;
        }
        AdcLoadingView adcLoadingView = this.d;
        if (adcLoadingView == null) {
            return;
        }
        adcLoadingView.setVisibility(8);
    }

    public final void g(@Nullable View view) {
        BaseAdcAppFragment baseAdcAppFragment = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918287191")) {
            iSurgeon.surgeon$dispatch("918287191", new Object[]{this, view});
            return;
        }
        if (view == null) {
            return;
        }
        try {
            Context context = baseAdcAppFragment.getContext();
            if (!baseAdcAppFragment.isDetached() && context != null) {
                this.b = (FrameLayout) view.findViewById(2131365274);
                this.d = new AdcLoadingView(context);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                FrameLayout frameLayout = this.b;
                if (frameLayout != null) {
                    frameLayout.addView(this.d, layoutParams);
                }
                f();
                this.c = new AdcErrorView(context);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                AdcErrorView adcErrorView = this.c;
                if (adcErrorView != null) {
                    adcErrorView.setListener(new t1(this, 1));
                }
                FrameLayout frameLayout2 = this.b;
                if (frameLayout2 != null) {
                    frameLayout2.addView(this.c, layoutParams2);
                }
                e();
                Result.constructor-impl(l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.adc.ui.impl.page.b] */
    public final void h() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-125619211")) {
            iSurgeon.surgeon$dispatch("-125619211", new Object[]{this});
            return;
        }
        BaseAdcAppFragment baseAdcAppFragment = this.a;
        final AdcPageViewModel adcPageViewModel = (AdcPageViewModel) y.a(baseAdcAppFragment, AdcPageViewModel.class);
        if (adcPageViewModel == null) {
            return;
        }
        adcPageViewModel.getPageStatusLiveData().f(baseAdcAppFragment, new a(new kv1.l<AdcPageStatusBean, l>() { // from class: com.aliexpress.adc.ui.impl.page.PageStatusDelegate$onCreate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AdcPageStatusBean) obj);
                return l.a;
            }

            public final void invoke(AdcPageStatusBean adcPageStatusBean) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1333684722")) {
                    iSurgeon2.surgeon$dispatch("-1333684722", new Object[]{this, adcPageStatusBean});
                    return;
                }
                Boolean showLoading = adcPageStatusBean.getShowLoading();
                if (showLoading != null) {
                    PageStatusDelegate pageStatusDelegate = this.this$0;
                    if (showLoading.booleanValue()) {
                        pageStatusDelegate.k();
                    } else {
                        pageStatusDelegate.f();
                    }
                }
                Boolean showError = adcPageStatusBean.getShowError();
                if (showError != null) {
                    PageStatusDelegate pageStatusDelegate2 = this.this$0;
                    if (showError.booleanValue()) {
                        PageStatusDelegate.d(pageStatusDelegate2);
                    } else {
                        pageStatusDelegate2.e();
                    }
                }
            }
        }, i));
        this.f = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.adc.ui.impl.page.b
            public final void onEventHandler(EventBean eventBean) {
                PageStatusDelegate.c(adcPageViewModel, this, eventBean);
            }
        };
        EventCenter.b().e(this.f, new EventType[]{EventType.build("adc_page_error_event", 267390993)});
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-75374630")) {
            iSurgeon.surgeon$dispatch("-75374630", new Object[]{this});
        } else {
            EventCenter.b().f(this.f);
        }
    }

    public final void j(@Nullable g gVar) {
        n webviewState;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337605934")) {
            iSurgeon.surgeon$dispatch("337605934", new Object[]{this, gVar});
            return;
        }
        this.e = gVar;
        AdcPageViewModel adcPageViewModel = (AdcPageViewModel) y.a(this.a, AdcPageViewModel.class);
        if (adcPageViewModel == null) {
            return;
        }
        PageModel pageModel = adcPageViewModel.getPageModel();
        if (TextUtils.isEmpty(pageModel != null ? pageModel.html : null)) {
            if (gVar == null || (webviewState = gVar.getWebviewState()) == null || !webviewState.c()) {
                adcPageViewModel.setLoadingStatus(true);
            }
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605019749")) {
            iSurgeon.surgeon$dispatch("-1605019749", new Object[]{this});
            return;
        }
        AdcLoadingView adcLoadingView = this.d;
        if (adcLoadingView != null) {
            adcLoadingView.setVisibility(0);
        }
        AdcErrorView adcErrorView = this.c;
        if (adcErrorView != null) {
            adcErrorView.setVisibility(8);
        }
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(0);
        }
    }
}
