package com.aliexpress.android.aeflash.health.rendering;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.health.HealthWatcher$framesReportListener$2;
import com.aliexpress.service.app.BaseApplication;
import gv.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements Application.ActivityLifecycleCallbacks {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean c;

    @Nullable
    public HealthWatcher$framesReportListener$2.a f;

    @NotNull
    public final a g;
    public boolean a = true;
    public int b = 100;
    public int d = 24;

    @NotNull
    public final LinkedHashMap e = new LinkedHashMap();

    @NotNull
    public final ArrayList h = r.i(new String[]{"com.aliexpress.detailbase.ui.ProductDetailActivity", "com.alibaba.aliexpresshd.home.ui.MainActivity", "com.alibaba.aliexpress.android.search.ProductListActivity", "com.aliexpress.adc.ui.impl.AdcActivity", "com.aliexpress.module.myorder.biz.MyOrderActivity", "com.aliexpress.module.smart.sku.ui.ProductSKUActivity", "com.alibaba.aliexpress.android.search.nav.SearchActivity", "com.aliexpress.module.picview.PicViewActivity", "com.aliexpress.module.shippingmethod.ShipTrackingActivity", "com.aliexpress.module.shopcart.ShopingCartActivity", "com.aliexpress.module.view.im.ImConversationListActivity", "com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity", "com.aliexpress.module.module_store.SellerStoreActivity", "com.aliexpress.module.imagesearchv2.ImageSearchSimilarV3Activity", "com.aliexpress.module.wish.QuickWishListGroupListActivity", "com.aliexpress.module.view.im.ImConversationDetailActivity", "com.aliexpress.module.myorder.FeedbackQARecActivity", "com.aliexpress.module.shippingaddress.view.MyShippingAddressActivity", "com.aliexpress.sky.user.ui.SkyShellActivity", "com.aliexpress.module.global.payment.result.AEGlobalPaymentResultActivity", "com.aliexpress.module.messageboxsdk.MbSystemMsgListActivity", "com.aliexpress.module.imagesearch.irp.IrpActivity", "com.aliexpress.module.qrcode.view.QRCodeImageSearchActivity", "com.aliexpress.module.addon.biz.ui.AddOnPopupActivity", "com.aliexpress.module.shippingmethod.ShippingActivity", "com.alibaba.aliexpress.android.search.product.SearchProductSimilarActivity", "com.aliexpress.module.myorder.biz.SearchActivity", "com.aliexpress.module.placeorder.biz.ui.half.PlaceOrderHalfScreenActivity", "com.aliexpress.module.choice.ChoiceActivity", "com.aliexpress.component.photopicker.PhotoPickerActivity", "com.aliexpress.module.choice.ChoiceActivity", "com.aliexpress.module.addon.biz.ui.AddOnActivity", "com.aliexpress.ugc.feeds.view.activity.FeedActivity", "com.aliexpress.ugc.feeds.view.activity.MyFollowingActivity"});

    @NotNull
    public List<String> i = EmptyList.INSTANCE;

    public static final class a implements b.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ boolean b;

        public a(boolean z) {
            this.b = z;
        }

        @Override // com.aliexpress.android.aeflash.health.rendering.b.a
        public final void a(@NotNull final String str, @NotNull final String str2, @NotNull String str3, float f, long j, final int i, final long j2, final long j3, final long j4, final long j5, final long j6, final long j7, final long j8, final int i2, final long j9, final int i3, final long j11, final int i4, final long j12, final int i5, final long j13, final int i6, final long j14, final int i7, final long j15, final long j16, final long j17, final long j18, final boolean z, final long j19, @NotNull final ArrayList arrayList, @NotNull final ArrayList arrayList2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1447245067")) {
                iSurgeon.surgeon$dispatch("1447245067", new Object[]{this, str, str2, str3, Float.valueOf(f), Long.valueOf(j), Integer.valueOf(i), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6), Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i2), Long.valueOf(j9), Integer.valueOf(i3), Long.valueOf(j11), Integer.valueOf(i4), Long.valueOf(j12), Integer.valueOf(i5), Long.valueOf(j13), Integer.valueOf(i6), Long.valueOf(j14), Integer.valueOf(i7), Long.valueOf(j15), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Boolean.valueOf(z), Long.valueOf(j19), arrayList, arrayList2});
                return;
            }
            HealthWatcher$framesReportListener$2.a aVar = c.this.f;
            if (aVar != null) {
                aVar.a(str, str2, str3, f, j, i, j2, j3, j4, j5, j6, j7, j8, i2, j9, i3, j11, i4, j12, i5, j13, i6, j14, i7, j15, j16, j17, j18, z, j19, arrayList, arrayList2);
            }
            if (this.b) {
                fv.a.b(new kv1.a<String>() { // from class: com.aliexpress.android.aeflash.health.rendering.FramesWatcher$jankReportListener$1$onJankReport$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @NotNull
                    public final String invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1572126383")) {
                            return (String) iSurgeon2.surgeon$dispatch("-1572126383", new Object[]{this});
                        }
                        StringBuilder sb = new StringBuilder("*** Jank Report (");
                        sb.append(str2);
                        sb.append(' ');
                        sb.append(str);
                        sb.append("), totalFrames = ");
                        sb.append(i);
                        sb.append(", totalFramesMs = ");
                        sb.append(j2);
                        sb.append(", totalJankFramesMs = ");
                        sb.append(j3);
                        sb.append(", totalLayoutMeasureMs = ");
                        sb.append(j4);
                        sb.append(", totalDrawMs = ");
                        sb.append(j5);
                        sb.append(", totalInputHandlingMs = ");
                        sb.append(j6);
                        sb.append(", totalAnimationMs = ");
                        sb.append(j7);
                        sb.append(", totalUnknownMs = ");
                        sb.append(j8);
                        sb.append(", numInputJankFrames = ");
                        sb.append(i2);
                        sb.append(", totalInputJankMs = ");
                        sb.append(j9);
                        sb.append(", numInputFrames = ");
                        sb.append(i3);
                        sb.append(", totalInputFramesMs = ");
                        sb.append(j11);
                        sb.append(", numInputFrozenFrames = ");
                        sb.append(i4);
                        sb.append(", totalInputFrozenMs = ");
                        sb.append(j12);
                        sb.append(", numScrollFrames = ");
                        sb.append(i5);
                        sb.append(", totalScrollFramesMs = ");
                        sb.append(j13);
                        sb.append(", numScrollJankFrames = ");
                        sb.append(i6);
                        sb.append(", totalScrollJankMs = ");
                        sb.append(j14);
                        sb.append(", numScrollFrozenFrames = ");
                        sb.append(i7);
                        sb.append(", totalScrollFrozenMs = ");
                        sb.append(j15);
                        sb.append(", totalScrollHitchMs = ");
                        sb.append(j16);
                        sb.append(", firstScrollTimeMs = ");
                        sb.append(j17);
                        sb.append(", firstInputTimeMs = ");
                        sb.append(j18);
                        sb.append(", pageColdStart = ");
                        sb.append(z);
                        sb.append(", duration = ");
                        sb.append(j19);
                        sb.append(", framesReport = ");
                        List<Long> list = arrayList;
                        ArrayList arrayList3 = new ArrayList(s.m(list));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(Long.valueOf(((Number) it.next()).longValue() >> 20));
                        }
                        sb.append(y.N(arrayList3, ",", (String) null, (String) null, (l) null, 62));
                        sb.append(", jankFrames = ");
                        sb.append(arrayList2.size());
                        return sb.toString();
                    }
                });
                ArrayList<f> arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (((f) obj).b() > 700000000) {
                        arrayList3.add(obj);
                    }
                }
                for (final f fVar : arrayList3) {
                    fv.a.b(new kv1.a<String>() { // from class: com.aliexpress.android.aeflash.health.rendering.FramesWatcher$jankReportListener$1$onJankReport$3$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        @NotNull
                        public final String invoke() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon2, "511901088") ? (String) iSurgeon2.surgeon$dispatch("511901088", new Object[]{this}) : fVar.toString();
                        }
                    });
                }
            }
        }
    }

    public c(boolean z) {
        this.g = new a(z);
    }

    public static void a(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543780397")) {
            iSurgeon.surgeon$dispatch("543780397", new Object[]{cVar});
            return;
        }
        i.f(cVar, "this$0");
        List<Activity> activities = BaseApplication.getActivities();
        if (activities == null) {
            return;
        }
        for (Activity activity : activities) {
            if (activity != null) {
                cVar.b(activity);
                b bVar = (b) cVar.e.get(activity);
                if (bVar != null) {
                    bVar.g(System.nanoTime());
                }
            }
        }
    }

    public final void b(Activity activity) {
        Object obj;
        String dataString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515240734")) {
            iSurgeon.surgeon$dispatch("-515240734", new Object[]{this, activity});
            return;
        }
        try {
            if (!activity.isFinishing() && activity.getWindow() != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2017025967") ? ((Boolean) iSurgeon2.surgeon$dispatch("2017025967", new Object[]{this, activity})).booleanValue() : this.i.contains(activity.getClass().getName())) {
                    return;
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (!(InstrumentAPI.support(iSurgeon3, "1144603724") ? ((Boolean) iSurgeon3.surgeon$dispatch("1144603724", new Object[]{this, activity})).booleanValue() : this.h.contains(activity.getClass().getName()))) {
                    return;
                }
                Intent intent = activity.getIntent();
                String str = "-";
                if (intent != null && (dataString = intent.getDataString()) != null) {
                    str = dataString;
                }
                this.e.put(activity, new b(activity.getClass().getName(), str, activity, this.g));
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public final void c(@NotNull Application application, @Nullable Map map, @Nullable HealthWatcher$framesReportListener$2.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1006101304")) {
            iSurgeon.surgeon$dispatch("1006101304", new Object[]{this, application, map, aVar});
            return;
        }
        if (map != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-786337218")) {
                iSurgeon2.surgeon$dispatch("-786337218", new Object[]{this, map});
            } else {
                String str = (String) map.get("frameSampl");
                this.b = str == null ? 100 : Integer.parseInt(str);
                String str2 = (String) map.get("frameMinOs");
                Integer numValueOf = str2 == null ? null : Integer.valueOf(Integer.parseInt(str2));
                this.d = numValueOf == null ? this.d : numValueOf.intValue();
                String str3 = (String) map.get("framePageBlack");
                List<String> listM = str3 == null ? null : w.M(str3, new String[]{","}, 0, 6);
                if (listM == null) {
                    listM = this.i;
                }
                this.i = listM;
                String str4 = (String) map.get("framePageList");
                if (str4 != null) {
                    this.h.addAll(w.M(str4, new String[]{","}, 0, 6));
                }
                this.a = com.aliexpress.android.aeflash.health.tools.a.a.a(this.b);
                String str5 = (String) map.get("frameScroll");
                Boolean boolValueOf = str5 != null ? Boolean.valueOf(Boolean.parseBoolean(str5)) : null;
                this.c = boolValueOf == null ? this.c : boolValueOf.booleanValue();
            }
        }
        this.f = aVar;
        if (!this.a || Build.VERSION.SDK_INT < this.d) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-134904439")) {
            iSurgeon3.surgeon$dispatch("-134904439", new Object[]{this, application});
            return;
        }
        if (BaseApplication.hasOpenActivity()) {
            new Handler(Looper.getMainLooper()).post(new h(this, 1));
        }
        application.registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529988092")) {
            iSurgeon.surgeon$dispatch("-1529988092", new Object[]{this, activity, bundle});
        } else {
            i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-227991425")) {
            iSurgeon.surgeon$dispatch("-227991425", new Object[]{this, activity});
            return;
        }
        i.f(activity, "activity");
        try {
            Result.constructor-impl((b) this.e.remove(activity));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1384286776")) {
            iSurgeon.surgeon$dispatch("-1384286776", new Object[]{this, activity});
            return;
        }
        i.f(activity, "activity");
        LinkedHashMap linkedHashMap = this.e;
        try {
            b bVar2 = (b) linkedHashMap.get(activity);
            if (bVar2 != null) {
                b.e(bVar2);
            }
            b bVar3 = (b) linkedHashMap.get(activity);
            gv.i iVarC = bVar3 == null ? null : bVar3.c();
            if (iVarC != null) {
                iVarC.c(false);
            }
            if (this.c && (bVar = (b) linkedHashMap.get(activity)) != null) {
                bVar.f(activity, bVar);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671919556")) {
            iSurgeon.surgeon$dispatch("1671919556", new Object[]{this, activity, bundle});
            return;
        }
        i.f(activity, "activity");
        super.onActivityPostCreated(activity, bundle);
        b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351718719")) {
            iSurgeon.surgeon$dispatch("-351718719", new Object[]{this, activity});
            return;
        }
        i.f(activity, "activity");
        LinkedHashMap linkedHashMap = this.e;
        try {
            b bVar2 = (b) linkedHashMap.get(activity);
            if (bVar2 != null) {
                bVar2.g(System.nanoTime());
            }
            b bVar3 = (b) linkedHashMap.get(activity);
            gv.i iVarC = bVar3 == null ? null : bVar3.c();
            if (iVarC != null) {
                iVarC.c(true);
            }
            if (this.c && (bVar = (b) linkedHashMap.get(activity)) != null) {
                bVar.b(activity, bVar);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017676197")) {
            iSurgeon.surgeon$dispatch("-1017676197", new Object[]{this, activity, bundle});
        } else {
            i.f(activity, "activity");
            i.f(bundle, "outState");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1165974697")) {
            iSurgeon.surgeon$dispatch("-1165974697", new Object[]{this, activity});
        } else {
            i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1374806133")) {
            iSurgeon.surgeon$dispatch("-1374806133", new Object[]{this, activity});
        } else {
            i.f(activity, "activity");
        }
    }
}
