package g40;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.core.view.e1;
import c40.l;
import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.scrollviewplus.TouchInterceptionFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerAHEView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Context a;
    public final k b;
    public final JSONObject c;
    public final PopLayerAHEView d;
    public final AHERootView e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final FrameLayout k;
    public boolean l = false;
    public final Handler m = new Handler(Looper.getMainLooper(), new g40.a());

    public class a implements e1 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onAnimationCancel(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1351117963")) {
                iSurgeon.surgeon$dispatch("-1351117963", new Object[]{this, view});
            }
        }

        public final void onAnimationEnd(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "152661338")) {
                iSurgeon.surgeon$dispatch("152661338", new Object[]{this, view});
            } else {
                g.this.f(view);
            }
        }

        public final void onAnimationStart(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2080727329")) {
                iSurgeon.surgeon$dispatch("2080727329", new Object[]{this, view});
            }
        }
    }

    public g(Context context, k kVar, JSONObject jSONObject, PopLayerAHEView popLayerAHEView, AHERootView aHERootView) {
        FrameLayout frameLayout;
        this.a = context;
        this.b = kVar;
        this.c = jSONObject;
        this.d = popLayerAHEView;
        this.e = aHERootView;
        this.f = k.D(kVar);
        this.g = h.i(kVar, jSONObject);
        this.h = h.e(kVar, jSONObject);
        this.i = h.f(kVar);
        this.j = ViewConfiguration.get(context).getScaledTouchSlop();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1862420714")) {
            iSurgeon.surgeon$dispatch("1862420714", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1270896353")) {
            frameLayout = (FrameLayout) iSurgeon2.surgeon$dispatch("-1270896353", new Object[]{this});
        } else {
            try {
                frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131559427, (ViewGroup) popLayerAHEView, false);
            } catch (Exception e) {
                l.a("inflateMessageView", e);
                LogUtil.e("Message", e, new Object[0]);
                frameLayout = null;
            }
            if (frameLayout == null) {
                try {
                    frameLayout = (FrameLayout) LayoutInflater.from(com.aidc.immortal.a.a).inflate(2131559427, (ViewGroup) popLayerAHEView, false);
                } catch (Exception e2) {
                    l.a("inflateMessageView", e2);
                    LogUtil.e("Message", e2, new Object[0]);
                }
            }
        }
        this.k = frameLayout;
        if (frameLayout == null) {
            LogUtil.e("Message", "mMessageView still null, return", new Object[0]);
            return;
        }
        if (popLayerAHEView.getChildCount() > 0) {
            popLayerAHEView.removeAllViews();
        }
        popLayerAHEView.addView(this.k);
        this.k.setVisibility(4);
        TouchInterceptionFrameLayout touchInterceptionFrameLayoutFindViewById = this.k.findViewById(2131366100);
        touchInterceptionFrameLayoutFindViewById.addView(this.e);
        if (this.g) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "546338081")) {
                iSurgeon3.surgeon$dispatch("546338081", new Object[]{this, touchInterceptionFrameLayoutFindViewById});
            } else {
                touchInterceptionFrameLayoutFindViewById.setScrollInterceptionListener(new c(this));
            }
        }
    }

    public static void a(g gVar, boolean z) {
        if (gVar.k.getHeight() == 0) {
            if (AEHouyiProcessor.H()) {
                t30.f.a("mMessageView.getHeight() equals 0, won't show", new Object[0]);
                return;
            }
            return;
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089813127")) {
            iSurgeon.surgeon$dispatch("2089813127", new Object[]{gVar});
        } else {
            PopLayerAHEView popLayerAHEView = gVar.d;
            if (popLayerAHEView != null && gVar.k != null) {
                gVar.k.setTranslationY((popLayerAHEView.getHeight() - gVar.k.getHeight()) - com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, gVar.d()));
            }
        }
        if (!z) {
            gVar.k.setVisibility(0);
            return;
        }
        gVar.k.setTranslationX(wa0.c.d());
        d1 d1VarA = ViewCompat.a(gVar.k);
        d1VarA.a(1.0f);
        View view = (View) d1VarA.a.get();
        if (view != null) {
            view.animate().translationX(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        }
        d1VarA.d(new h2.b());
        d1VarA.c(300L);
        d1VarA.e(new f());
        d1VarA.g();
    }

    public static boolean b(Message message) {
        FrameLayout frameLayout;
        int i = message.what;
        if (i == 0) {
            g gVar = (g) message.obj;
            gVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "930528861")) {
                iSurgeon.surgeon$dispatch("930528861", new Object[]{gVar});
                return true;
            }
            PopLayerAHEView popLayerAHEView = gVar.d;
            if (!popLayerAHEView.isClosed() && !gVar.l && gVar.k != null) {
                gVar.l = true;
                if (gVar.i) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-935310865")) {
                        iSurgeon2.surgeon$dispatch("-935310865", new Object[]{gVar});
                    } else {
                        int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 12.0f);
                        int height = (int) (((double) popLayerAHEView.getHeight()) * 0.7d);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 8388613;
                        layoutParams.topMargin = height;
                        layoutParams.setMarginEnd(iA);
                        gVar.k.setLayoutParams(layoutParams);
                        gVar.k.setVisibility(0);
                        gVar.k.setClipChildren(false);
                        gVar.k.setClipToPadding(false);
                        popLayerAHEView.setClipChildren(false);
                        popLayerAHEView.setClipToPadding(false);
                    }
                }
                k kVar = gVar.b;
                boolean z = gVar.g;
                if (z) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1273458234")) {
                        iSurgeon3.surgeon$dispatch("1273458234", new Object[]{gVar});
                    } else {
                        int[] iArr = new int[2];
                        popLayerAHEView.getLocationInWindow(iArr);
                        if (z && iArr[1] == 0) {
                            ViewGroup.LayoutParams layoutParams2 = gVar.k.getLayoutParams();
                            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                Activity activityC = kVar.c();
                                if (activityC == null) {
                                    Context context = gVar.a;
                                    if (context instanceof Activity) {
                                        activityC = (Activity) context;
                                    }
                                }
                                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = c40.e.a(activityC);
                                gVar.k.setLayoutParams(layoutParams2);
                            }
                        }
                        FrameLayout frameLayout2 = gVar.k;
                        frameLayout2.setTranslationY(-frameLayout2.getHeight());
                        gVar.k.setAlpha(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                        d1 d1VarA = ViewCompat.a(gVar.k);
                        d1VarA.a(1.0f);
                        d1VarA.h(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                        d1VarA.d(new h2.b());
                        d1VarA.c(300L);
                        d1VarA.e(new d());
                        d1VarA.g();
                    }
                }
                if (gVar.h) {
                    gVar.k(gVar.g(), false);
                }
                if (h.h(kVar)) {
                    gVar.k(false, true);
                }
            }
        } else {
            if (i != 1) {
                return false;
            }
            g gVar2 = (g) message.obj;
            gVar2.getClass();
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "421958776")) {
                iSurgeon4.surgeon$dispatch("421958776", new Object[]{gVar2});
                return true;
            }
            if (!gVar2.d.isClosed() && gVar2.l && (frameLayout = gVar2.k) != null) {
                gVar2.l = false;
                if (gVar2.i) {
                    frameLayout.setVisibility(8);
                }
                if (gVar2.g) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1003000989")) {
                        iSurgeon5.surgeon$dispatch("1003000989", new Object[]{gVar2});
                    } else {
                        d1 d1VarA2 = ViewCompat.a(gVar2.k);
                        d1VarA2.a(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                        d1VarA2.h(-gVar2.k.getHeight());
                        d1VarA2.d(new h2.b());
                        d1VarA2.c(300L);
                        d1VarA2.e(new e(gVar2));
                        d1VarA2.g();
                    }
                }
                if (gVar2.h) {
                    gVar2.e(gVar2.g(), false);
                }
                if (h.h(gVar2.b)) {
                    gVar2.e(false, true);
                    return true;
                }
            }
        }
        return true;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1268331507")) {
            iSurgeon.surgeon$dispatch("-1268331507", new Object[]{this});
        } else {
            this.m.removeCallbacksAndMessages(null);
        }
    }

    public final int d() {
        JSONObject jSONObject = this.c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620715985")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1620715985", new Object[]{this})).intValue();
        }
        try {
            if (this.b.x() == null && jSONObject.containsKey("marginBottom")) {
                return jSONObject.getIntValue("marginBottom");
            }
        } catch (Exception e) {
            l.a("getBottomMargin", e);
            LogUtil.e("Message", e, new Object[0]);
        }
        return 0;
    }

    public final void e(boolean z, boolean z2) {
        FrameLayout frameLayout = this.k;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810463952")) {
            iSurgeon.surgeon$dispatch("810463952", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        if (!z) {
            f(frameLayout);
            return;
        }
        d1 d1VarA = ViewCompat.a(frameLayout);
        d1VarA.a(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        float fD = wa0.c.d();
        View view = (View) d1VarA.a.get();
        if (view != null) {
            view.animate().translationX(fD);
        }
        d1VarA.d(new h2.b());
        d1VarA.c(300L);
        d1VarA.e(new a());
        d1VarA.g();
    }

    public final void f(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688607320")) {
            iSurgeon.surgeon$dispatch("1688607320", new Object[]{this, view});
            return;
        }
        if (AEHouyiProcessor.H()) {
            LogUtil.d("Message", "hideMeAndCloseParent, trackUuid: %s", this.f);
        }
        if (view.getVisibility() == 0) {
            view.setVisibility(4);
        }
        PopLayerAHEView popLayerAHEView = this.d;
        if (!popLayerAHEView.isDisplaying() || popLayerAHEView.isClosed()) {
            return;
        }
        popLayerAHEView.close();
    }

    public final boolean g() {
        JSONObject jSONObject = this.c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-342789083")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-342789083", new Object[]{this})).booleanValue();
        }
        try {
            if (jSONObject.containsKey("isEnableAnim")) {
                return jSONObject.getBooleanValue("isEnableAnim");
            }
        } catch (Exception e) {
            l.a("isEnableAnim", e);
            LogUtil.e("Message", e, new Object[0]);
        }
        return true;
    }

    public final void h(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79393912")) {
            iSurgeon.surgeon$dispatch("79393912", new Object[]{this, Integer.valueOf(i)});
        } else {
            c();
            i(i);
        }
    }

    public final void i(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995075944")) {
            iSurgeon.surgeon$dispatch("-995075944", new Object[]{this, Long.valueOf(j)});
        } else {
            Handler handler = this.m;
            handler.sendMessageDelayed(handler.obtainMessage(1, this), j);
        }
    }

    public final void j(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-802888421")) {
            iSurgeon.surgeon$dispatch("-802888421", new Object[]{this, Long.valueOf(j), 150L});
            return;
        }
        if (j <= 0) {
            j = 8000;
        }
        c();
        boolean zG = g();
        Handler handler = this.m;
        if (zG) {
            handler.sendMessageDelayed(handler.obtainMessage(0, this), 150L);
        } else {
            handler.sendMessageDelayed(handler.obtainMessage(0, this), 0L);
        }
        if (this.i || h.h(this.b)) {
            return;
        }
        i(j);
    }

    public final void k(final boolean z, boolean z2) {
        FrameLayout frameLayout = this.k;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-872226229")) {
            iSurgeon.surgeon$dispatch("-872226229", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        int iD = d();
        int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, iD);
        boolean zH = AEHouyiProcessor.H();
        PopLayerAHEView popLayerAHEView = this.d;
        if (zH) {
            Activity activityC = this.b.c();
            if (activityC == null) {
                Context context = this.a;
                if (context instanceof Activity) {
                    activityC = (Activity) context;
                }
            }
            int iA2 = c40.e.a(activityC);
            int[] iArr = new int[2];
            popLayerAHEView.getLocationInWindow(iArr);
            int[] iArr2 = new int[2];
            popLayerAHEView.getLocationOnScreen(iArr2);
            t30.f.a("bottomRightBannerAnimateIn, marginBottom: %sdp & %spx, mMessageView.getHeight: %s, mMessageView.getMeasuredHeight: %s, Globals.Screen.getScreenHeight:%s, parent.getHeight: %s, parent.getTop: %s, parent.getBottom: %s, statusBarHeight: %s, locationInWindow: %s, locationOnScreen: %s", Integer.valueOf(iD), Integer.valueOf(iA), Integer.valueOf(frameLayout.getHeight()), Integer.valueOf(frameLayout.getMeasuredHeight()), Integer.valueOf(wa0.c.a()), Integer.valueOf(popLayerAHEView.getHeight()), Integer.valueOf(popLayerAHEView.getTop()), Integer.valueOf(popLayerAHEView.getBottom()), Integer.valueOf(iA2), Arrays.toString(iArr), Arrays.toString(iArr2));
        }
        frameLayout.setTranslationY((popLayerAHEView.getHeight() - frameLayout.getHeight()) - iA);
        if (z2) {
            x30.f.b().c(frameLayout.getHeight(), InternalTriggerController.g() != null ? InternalTriggerController.g() : InitSecurityBridge.BLANK_STRING);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "326507299")) {
            iSurgeon2.surgeon$dispatch("326507299", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.m.post(new Runnable() { // from class: g40.b
                @Override // java.lang.Runnable
                public final void run() {
                    g.a(this.a, z);
                }
            });
        }
    }
}
