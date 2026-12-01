package com.aliexpress.android.globalhouyiadapter.view;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.h1;
import c40.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class AEBasePopLayerView<I, R extends PopRequest> extends PopLayerBaseView<I, R> implements PopLayerBaseView.a, u30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ConcurrentHashMap<String, Long> t = new ConcurrentHashMap<>();
    public boolean m;
    public b n;
    public final int[] o;
    public View p;
    public Integer q;
    public a r;
    public int s;

    public AEBasePopLayerView(Context context) {
        super(context);
        this.m = false;
        this.o = new int[2];
        this.s = 0;
        setEventListener(this);
    }

    public static Long consumeExposeTime(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1099094981")) {
            return (Long) iSurgeon.surgeon$dispatch("-1099094981", new Object[]{str});
        }
        if (str == null) {
            return null;
        }
        return t.remove(str);
    }

    public static Long peekExposeTime(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598392598")) {
            return (Long) iSurgeon.surgeon$dispatch("-1598392598", new Object[]{str});
        }
        if (str == null) {
            return null;
        }
        return t.get(str);
    }

    public static boolean putExposeTimeIfAbsent(String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1062126121")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1062126121", new Object[]{str, Long.valueOf(j)})).booleanValue();
        }
        return str != null && t.putIfAbsent(str, Long.valueOf(j)) == null;
    }

    public void applySafeAreaBottomInset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-218114141")) {
            iSurgeon.surgeon$dispatch("-218114141", new Object[]{this});
        } else {
            if (Build.VERSION.SDK_INT < 35) {
                return;
            }
            this.m = true;
            if (isAttachedToWindow()) {
                i();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    public final void g() {
        int i = 0;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "285833492")) {
            iSurgeon.surgeon$dispatch("285833492", new Object[]{this});
            return;
        }
        try {
            WeakHashMap weakHashMap = ViewCompat.a;
            WindowInsetsCompat windowInsetsCompatA = Build.VERSION.SDK_INT >= 23 ? ViewCompat.j.a(this) : ViewCompat.i.j(this);
            if (windowInsetsCompatA == null) {
                return;
            }
            WindowInsetsCompat.k kVar = windowInsetsCompatA.a;
            int iMin = Math.min(kVar.f(2).d, kVar.f(64).d);
            if (iMin > 0) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1456657715")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1456657715", new Object[]{this, Integer.valueOf(iMin)})).booleanValue();
                } else {
                    View rootView = getRootView();
                    int height = rootView != null ? rootView.getHeight() : 0;
                    if (height <= 0) {
                        zBooleanValue = false;
                    } else {
                        int[] iArr = this.o;
                        getLocationInWindow(iArr);
                        if (getHeight() + iArr[1] < height - iMin) {
                            zBooleanValue = false;
                        }
                    }
                }
                if (zBooleanValue) {
                    i = iMin;
                }
            }
            if (getPaddingBottom() != i) {
                setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), i);
            }
        } catch (Throwable th) {
            l.b("AEBasePopLayerView_adjustBottomSafeAreaInset", th);
        }
    }

    public final boolean h(Window window, View view) {
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1487335070")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1487335070", new Object[]{this, window, view})).booleanValue();
        }
        try {
            Integer num = this.q;
            if (num != null && view.getPaddingTop() > (iIntValue = num.intValue())) {
                h1.a(window, false);
                view.setPadding(view.getPaddingLeft(), iIntValue, view.getPaddingRight(), view.getPaddingBottom());
                return true;
            }
        } catch (Throwable th) {
            l.b("AEBasePopLayerView_clampHostContentPaddingTop", th);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.aliexpress.android.globalhouyiadapter.view.b] */
    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1385734664")) {
            iSurgeon.surgeon$dispatch("1385734664", new Object[]{this});
            return;
        }
        if (this.n != null) {
            return;
        }
        try {
            this.n = new ViewTreeObserver.OnPreDrawListener() { // from class: com.aliexpress.android.globalhouyiadapter.view.b
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ConcurrentHashMap<String, Long> concurrentHashMap = AEBasePopLayerView.t;
                    this.a.g();
                    return true;
                }
            };
            getViewTreeObserver().addOnPreDrawListener(this.n);
            g();
        } catch (Throwable th) {
            l.b("AEBasePopLayerView_installBottomSafeAreaGuard", th);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void onActivityPaused(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-11361757")) {
            iSurgeon.surgeon$dispatch("-11361757", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super.onActivityPaused(z);
        if (z && isDisplaying()) {
            LogUtil.d("AEBasePopLayerView", "onActivityPaused, isFinishing, isDisplaying, isClosed: %s, trackUuid: %s", Boolean.valueOf(isClosed()), com.aliexpress.android.globalhouyi.trigger.k.D(this.mPopRequest));
            if (!isClosed()) {
                b40.f.m(this.mPopRequest);
            }
        }
        if (z) {
            try {
                AEHouyiProcessor.s().P(this);
            } catch (Exception e) {
                l.a("AEBasePopOnActivityPaused", e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [com.aliexpress.android.globalhouyiadapter.view.a] */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Activity activity;
        final Window window;
        final View viewFindViewById;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-460320673")) {
            iSurgeon.surgeon$dispatch("-460320673", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        if (this.m) {
            i();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-545990916")) {
            iSurgeon2.surgeon$dispatch("-545990916", new Object[]{this});
            return;
        }
        if (Build.VERSION.SDK_INT < 35) {
            return;
        }
        try {
            Context context = getContext();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon3, "1391104034")) {
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    } else {
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                            break;
                        }
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
            } else {
                activity = (Activity) iSurgeon3.surgeon$dispatch("1391104034", new Object[]{context});
            }
            if (activity != null && (window = activity.getWindow()) != null && (viewFindViewById = window.findViewById(R.id.content)) != null) {
                this.p = viewFindViewById;
                this.q = Integer.valueOf(viewFindViewById.getPaddingTop());
                this.r = new ViewTreeObserver.OnPreDrawListener() { // from class: com.aliexpress.android.globalhouyiadapter.view.a
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        int i;
                        ConcurrentHashMap<String, Long> concurrentHashMap = AEBasePopLayerView.t;
                        AEBasePopLayerView aEBasePopLayerView = this.a;
                        if (!aEBasePopLayerView.h(window, viewFindViewById) || (i = aEBasePopLayerView.s) >= 4) {
                            aEBasePopLayerView.s = 0;
                            return true;
                        }
                        aEBasePopLayerView.s = i + 1;
                        return false;
                    }
                };
                viewFindViewById.getViewTreeObserver().addOnPreDrawListener(this.r);
                h(window, viewFindViewById);
            }
        } catch (Throwable th) {
            l.b("AEBasePopLayerView_installHostDecorFitsGuard", th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-896087102")) {
            iSurgeon.surgeon$dispatch("-896087102", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1413798337")) {
            iSurgeon2.surgeon$dispatch("1413798337", new Object[]{this});
        } else {
            try {
                if (this.n != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.n);
                }
                if (getPaddingBottom() != 0) {
                    setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), 0);
                }
            } catch (Throwable th) {
                try {
                    l.b("AEBasePopLayerView_removeBottomSafeAreaGuard", th);
                } catch (Throwable th2) {
                    this.n = null;
                    throw th2;
                }
            }
            this.n = null;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "713805801")) {
            iSurgeon3.surgeon$dispatch("713805801", new Object[]{this});
        } else {
            try {
                View view = this.p;
                if (view != null && this.r != null) {
                    view.getViewTreeObserver().removeOnPreDrawListener(this.r);
                    if (this.q != null && view.getPaddingTop() > this.q.intValue()) {
                        view.setPadding(view.getPaddingLeft(), this.q.intValue(), view.getPaddingRight(), view.getPaddingBottom());
                    }
                }
            } catch (Throwable th3) {
                try {
                    l.b("AEBasePopLayerView_restoreHostDecorFitsGuard", th3);
                } catch (Throwable th4) {
                    this.r = null;
                    this.p = null;
                    this.q = null;
                    throw th4;
                }
            }
            this.r = null;
            this.p = null;
            this.q = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // u30.a
    public void onEnterBackground() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "877091094")) {
            iSurgeon.surgeon$dispatch("877091094", new Object[]{this});
        } else {
            b40.f.n(this.mPopRequest);
        }
    }

    @Override // u30.a
    public void onEnterForeground() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1505251553")) {
            iSurgeon.surgeon$dispatch("1505251553", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewDisplayed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1217320928")) {
            iSurgeon.surgeon$dispatch("-1217320928", new Object[]{this});
            return;
        }
        Request request = this.mPopRequest;
        if (request != 0) {
            c40.h.f(request.h(), com.aliexpress.android.globalhouyi.trigger.k.D(this.mPopRequest));
        }
        AEHouyiProcessor.s().j(this);
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewRemoved() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1527430335")) {
            iSurgeon.surgeon$dispatch("-1527430335", new Object[]{this});
            return;
        }
        Request request = this.mPopRequest;
        if (request != 0) {
            c40.h.g(request.h(), com.aliexpress.android.globalhouyi.trigger.k.D(this.mPopRequest));
        }
        AEHouyiProcessor.s().P(this);
    }
}
