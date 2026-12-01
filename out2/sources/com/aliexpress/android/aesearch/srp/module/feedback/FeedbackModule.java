package com.aliexpress.android.aesearch.srp.module.feedback;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.widget.FrameLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class FeedbackModule extends j00.c implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public j d;

    @Nullable
    public FeedbackButtonView e;

    @Nullable
    public FrameLayout f;

    @Nullable
    public FrameLayout g;
    public boolean h;

    @NotNull
    public final String c = "userFeedBack";

    @NotNull
    public final Handler i = new Handler(Looper.getMainLooper());

    public static void p(FeedbackModule feedbackModule) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333826870")) {
            iSurgeon.surgeon$dispatch("1333826870", new Object[]{feedbackModule});
        } else {
            kotlin.jvm.internal.i.f(feedbackModule, "this$0");
            feedbackModule.v(null, "filter");
        }
    }

    public static final void q(FeedbackModule feedbackModule) {
        feedbackModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1361826306")) {
            iSurgeon.surgeon$dispatch("-1361826306", new Object[]{feedbackModule});
            return;
        }
        j jVar = feedbackModule.d;
        if (jVar == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-860234812");
        String str = InitSecurityBridge.BLANK_STRING;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-860234812", new Object[]{feedbackModule});
        } else {
            j jVar2 = feedbackModule.d;
            if (jVar2 != null) {
                if (jVar2.W0()) {
                    String strV0 = jVar2.V0();
                    if (strV0 == null) {
                        strV0 = InitSecurityBridge.BLANK_STRING;
                    }
                    ke.i.E("Page_ProductList", "Feedback3_toast_Click", "a1z65.productlist.feedback3.toast", jVar2.T0(i0.i(new Pair[]{new Pair("spm", "a1z65.productlist.feedback3.toast"), new Pair("toastFrom", strV0)})));
                } else {
                    ke.i.E("Page_ProductList", "Feedback3_Sticky_Click", "a1z65.productlist.feedback3.sticky", jVar2.T0(h0.b(new Pair("spm", "a1z65.productlist.feedback3.sticky"))));
                }
            }
        }
        FrameLayout frameLayout = feedbackModule.f;
        Context context = frameLayout != null ? frameLayout.getContext() : null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        String strA = sc.c.a();
        if (strA != null) {
            str = strA;
        }
        String strS0 = jVar.S0(activity.hashCode(), str, dh0.f.d());
        if (strS0 == null) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2029355700")) {
            iSurgeon3.surgeon$dispatch("-2029355700", new Object[]{feedbackModule, activity, strS0});
            return;
        }
        FrameLayout frameLayout2 = feedbackModule.g;
        if (frameLayout2 != null) {
            IGlobalHouyiFacadeService iGlobalHouyiFacadeService = (IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
            if (iGlobalHouyiFacadeService == null) {
                return;
            }
            iGlobalHouyiFacadeService.getPopPureView(activity, IGlobalHouyiService.Constant.TYPE_WEBVIEW, 0.8d, com.alibaba.global.payment.cards.d.a(DialogData.ActionBtn.ACTION_URL, strS0), new i(frameLayout2, feedbackModule));
            return;
        }
        IGlobalHouyiFacadeService iGlobalHouyiFacadeService2 = (IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
        if (iGlobalHouyiFacadeService2 != null) {
            iGlobalHouyiFacadeService2.showWebPop(activity, h0.b(new Pair(DialogData.ActionBtn.ACTION_URL, strS0)));
        }
        FeedbackButtonView feedbackButtonView = feedbackModule.e;
        if (feedbackButtonView != null) {
            feedbackButtonView.hideButton();
        }
    }

    public static final void r(FeedbackModule feedbackModule) {
        y00.b bVarU0;
        y00.a aVarA;
        feedbackModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1597026807")) {
            iSurgeon.surgeon$dispatch("-1597026807", new Object[]{feedbackModule});
            return;
        }
        j jVar = feedbackModule.d;
        if (jVar == null || jVar.W0() || (bVarU0 = jVar.U0()) == null || (aVarA = bVarU0.a()) == null || !aVarA.c()) {
            return;
        }
        feedbackModule.i.postDelayed(new a9.e(feedbackModule, 2), 2000L);
    }

    public static final void s(FeedbackModule feedbackModule, int i) {
        feedbackModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1117517510")) {
            iSurgeon.surgeon$dispatch("-1117517510", new Object[]{feedbackModule, Integer.valueOf(i)});
        } else if (feedbackModule.d != null && i > 0) {
            feedbackModule.v(Integer.valueOf(i), "fewer");
        }
    }

    public static final void t(FeedbackModule feedbackModule, int i) {
        feedbackModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773896650")) {
            iSurgeon.surgeon$dispatch("-773896650", new Object[]{feedbackModule, Integer.valueOf(i)});
            return;
        }
        j jVar = feedbackModule.d;
        if (jVar == null || jVar.W0() || !jVar.e1(i)) {
            return;
        }
        feedbackModule.v(null, "scroll");
    }

    public static final void u(FeedbackModule feedbackModule, boolean z) {
        feedbackModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705986520")) {
            iSurgeon.surgeon$dispatch("-1705986520", new Object[]{feedbackModule, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            FeedbackButtonView feedbackButtonView = feedbackModule.e;
            if (feedbackButtonView != null) {
                feedbackButtonView.startCollapseAnimation();
                return;
            }
            return;
        }
        FeedbackButtonView feedbackButtonView2 = feedbackModule.e;
        if (feedbackButtonView2 != null) {
            feedbackButtonView2.scheduleRestoreAnimation();
        }
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1002698527") ? (String) iSurgeon.surgeon$dispatch("-1002698527", new Object[]{this}) : this.c;
    }

    @Override // j00.c
    public final void f(@NotNull j00.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-249870101")) {
            iSurgeon.surgeon$dispatch("-249870101", new Object[]{this, dVar});
            return;
        }
        iy.a aVar = new iy.a(dVar.d());
        this.f = (FrameLayout) aVar.b(2131363499);
        this.g = (FrameLayout) aVar.b(2131363500);
        o("event_list_scroll_state_changed", new l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.FeedbackModule$onCreate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable Boolean bool) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1686436220")) {
                    iSurgeon2.surgeon$dispatch("-1686436220", new Object[]{this, bool});
                } else {
                    FeedbackModule.u(this.this$0, bool != null ? bool.booleanValue() : false);
                }
            }
        });
        o("event_list_last_visible_position", new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.FeedbackModule$onCreate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable Integer num) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1658821103")) {
                    iSurgeon2.surgeon$dispatch("1658821103", new Object[]{this, num});
                } else if (num != null) {
                    FeedbackModule.t(this.this$0, num.intValue());
                }
            }
        });
        n("event_filter_applied", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.FeedbackModule$onCreate$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m532invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m532invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-649418521")) {
                    iSurgeon2.surgeon$dispatch("-649418521", new Object[]{this});
                } else {
                    FeedbackModule.r(this.this$0);
                }
            }
        });
        o("event_first_page_cells_count", new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.FeedbackModule$onCreate$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable Integer num) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1934546319")) {
                    iSurgeon2.surgeon$dispatch("-1934546319", new Object[]{this, num});
                } else if (num != null) {
                    FeedbackModule.s(this.this$0, num.intValue());
                }
            }
        });
        z0.d.c().a(this);
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004717716")) {
            iSurgeon.surgeon$dispatch("1004717716", new Object[]{this});
            return;
        }
        k(Boolean.FALSE, "event_feedback_floating_visibility_changed");
        FeedbackButtonView feedbackButtonView = this.e;
        if (feedbackButtonView != null) {
            feedbackButtonView.cancelAnimations();
        }
        this.e = null;
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.g;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
        }
        FrameLayout frameLayout3 = this.g;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(8);
        }
        this.i.removeCallbacksAndMessages(null);
        z0.d.c().f(this);
        j jVar = this.d;
        if (jVar != null) {
            jVar.C(null);
        }
        this.d = null;
        this.h = false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    @Override // j00.c
    public final void m(@Nullable wx.b bVar) {
        FrameLayout frameLayout;
        Map<String, String> mapT0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1916534814")) {
            iSurgeon.surgeon$dispatch("-1916534814", new Object[]{this, bVar});
            return;
        }
        if (this.h) {
            return;
        }
        j jVar = bVar instanceof j ? (j) bVar : null;
        if (jVar == null || (frameLayout = this.f) == null) {
            return;
        }
        Context context = frameLayout.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        Context applicationContext = activity.getApplicationContext();
        kotlin.jvm.internal.i.e(applicationContext, "context.applicationContext");
        jVar.P0(new x00.a(applicationContext));
        y00.b bVarU0 = jVar.U0();
        if (bVarU0 == null) {
            return;
        }
        this.d = jVar;
        this.h = true;
        String strC = bVarU0.c();
        if (strC == null) {
            strC = activity.getString(2131890633);
        } else {
            if (strC.length() <= 0) {
                strC = null;
            }
            if (strC == null) {
                strC = activity.getString(2131890633);
            }
        }
        FeedbackButtonView feedbackButtonView = new FeedbackButtonView(activity, null, 2, null);
        kotlin.jvm.internal.i.e(strC, AEDetailRichTextBannerItem.TYPE_TEXT);
        feedbackButtonView.setButtonText(strC);
        feedbackButtonView.setOnFeedbackClickListener(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.FeedbackModule$setData$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m533invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m533invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1810969810")) {
                    iSurgeon2.surgeon$dispatch("-1810969810", new Object[]{this});
                } else {
                    FeedbackModule.q(this.this$0);
                }
            }
        });
        frameLayout.removeAllViews();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, frameLayout.getResources().getDimensionPixelSize(2131165640), 8388629);
        layoutParams.setMarginEnd(frameLayout.getResources().getDimensionPixelSize(2131165643));
        kotlin.l lVar = kotlin.l.a;
        frameLayout.addView(feedbackButtonView, layoutParams);
        frameLayout.setVisibility(0);
        this.e = feedbackButtonView;
        k(Boolean.TRUE, "event_feedback_floating_visibility_changed");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-854263474")) {
            iSurgeon2.surgeon$dispatch("-854263474", new Object[]{this});
            return;
        }
        j jVar2 = this.d;
        if (jVar2 == null || (mapT0 = jVar2.T0(h0.b(new Pair("spm", "a1z65.productlist.feedback3.sticky")))) == null) {
            return;
        }
        ke.i.e("Page_ProductList", "Page_ProductList_Feedback3_Sticky_Exposure", "a1z65.productlist.feedback3.sticky", mapT0);
    }

    @Nullable
    public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
        JSONObject jSONObject;
        fy.a aVarN0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066038492")) {
            return (z0.c) iSurgeon.surgeon$dispatch("1066038492", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i == 3005) {
            try {
                Object obj = objArr[0];
                JSONObject object = JSON.parseObject(obj != null ? obj.toString() : null);
                if (object != null && kotlin.jvm.internal.i.a(object.getString("event"), "mainSearchEvent") && (jSONObject = object.getJSONObject("param")) != null) {
                    FrameLayout frameLayout = this.f;
                    Context context = frameLayout != null ? frameLayout.getContext() : null;
                    Activity activity = context instanceof Activity ? (Activity) context : null;
                    if (activity != null && kotlin.jvm.internal.i.a(jSONObject.getString("contextId"), String.valueOf(activity.hashCode()))) {
                        String string = jSONObject.getString("action");
                        if (!kotlin.jvm.internal.i.a(string, "getOriginData")) {
                            if (!kotlin.jvm.internal.i.a(string, "closeFeedback")) {
                                Result.constructor-impl(kotlin.l.a);
                                return null;
                            }
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1611237759")) {
                                iSurgeon2.surgeon$dispatch("1611237759", new Object[]{this});
                            } else {
                                FrameLayout frameLayout2 = this.g;
                                if (frameLayout2 != null) {
                                    frameLayout2.removeAllViews();
                                }
                                FrameLayout frameLayout3 = this.g;
                                if (frameLayout3 != null) {
                                    frameLayout3.setVisibility(8);
                                }
                                FeedbackButtonView feedbackButtonView = this.e;
                                if (feedbackButtonView != null) {
                                    feedbackButtonView.showButton();
                                }
                                j jVar = this.d;
                                if (jVar != null) {
                                    jVar.a1(false);
                                }
                            }
                            return new z0.c(true);
                        }
                        Object obj2 = objArr[1];
                        WVCallBackContext wVCallBackContext = obj2 instanceof WVCallBackContext ? (WVCallBackContext) obj2 : null;
                        if (wVCallBackContext != null) {
                            org.json.JSONObject jSONObject2 = new org.json.JSONObject();
                            j jVar2 = this.d;
                            jSONObject2.put("feedbackData", jVar2 != null ? jVar2.y0() : null);
                            j jVar3 = this.d;
                            jSONObject2.put("pageInfo", (jVar3 == null || (aVarN0 = jVar3.N0()) == null) ? null : aVarN0.e());
                            WVResult wVResult = new WVResult();
                            wVResult.setData(jSONObject2);
                            wVCallBackContext.success(wVResult);
                            return new z0.c(true);
                        }
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    public final void v(Integer num, String str) {
        Map<String, String> mapT0;
        String string;
        String strC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267147672")) {
            iSurgeon.surgeon$dispatch("-267147672", new Object[]{this, str, num});
            return;
        }
        j jVar = this.d;
        if (jVar == null || jVar.W0() || jVar.U0() == null) {
            return;
        }
        if ((num == null || jVar.d1(num.intValue())) && !jVar.X0()) {
            jVar.c1();
            jVar.b1(str);
            jVar.Z0();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-543158817")) {
                iSurgeon2.surgeon$dispatch("-543158817", new Object[]{this, str});
            } else {
                j jVar2 = this.d;
                if (jVar2 != null && (mapT0 = jVar2.T0(i0.i(new Pair[]{new Pair("spm", "a1z65.productlist.feedback3.toast"), new Pair("toastFrom", str)}))) != null) {
                    ke.i.e("Page_ProductList", "Page_ProductList_Feedback3_toast_Exposure", "a1z65.productlist.feedback3.toast", mapT0);
                }
            }
            FrameLayout frameLayout = this.f;
            Context context = frameLayout != null ? frameLayout.getContext() : null;
            if (context == null) {
                return;
            }
            y00.b bVarU0 = jVar.U0();
            if (bVarU0 == null || (strC = bVarU0.c()) == null) {
                string = context.getString(2131890633);
            } else {
                string = strC.length() > 0 ? strC : null;
                if (string == null) {
                    string = context.getString(2131890633);
                }
            }
            FeedbackButtonView feedbackButtonView = this.e;
            if (feedbackButtonView != null) {
                kotlin.jvm.internal.i.e(string, AEDetailRichTextBannerItem.TYPE_TEXT);
                feedbackButtonView.playToastAnimation(string, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.FeedbackModule$tryTriggerToast$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m534invoke() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-454884496")) {
                            iSurgeon3.surgeon$dispatch("-454884496", new Object[]{this});
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m534invoke();
                        return kotlin.l.a;
                    }
                });
            }
        }
    }
}
