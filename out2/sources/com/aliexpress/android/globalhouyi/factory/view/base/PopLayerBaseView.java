package com.aliexpress.android.globalhouyi.factory.view.base;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import b30.e;
import c30.b;
import com.alibaba.aliexpresshd.home.ui.p0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.utils.t;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.info.pageControll.PopPageControlManager;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.layermanager.d;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyi.trigger.o;
import com.aliexpress.android.globalhouyi.utils.ConsoleLogger$Level;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import l30.c;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class PopLayerBaseView<InnerView, Request extends PopRequest> extends PenetrateFrame {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String POPLAYER_VIEW_TAG = "poplayer_view_tag";
    public boolean f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;
    protected ImageView mBtnClose;
    protected a mEventListener;
    protected InnerView mInnerView;
    protected Request mPopRequest;

    public interface a {
        void onPopLayerViewDisplayed();

        void onPopLayerViewRemoved();
    }

    public PopLayerBaseView(Context context) {
        super(context);
        this.f = false;
        this.g = 0L;
        this.h = 0L;
        this.i = 0;
        this.j = false;
        this.k = false;
        this.l = false;
    }

    public void addInnerView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1285404325")) {
            iSurgeon.surgeon$dispatch("-1285404325", new Object[]{this});
            return;
        }
        InnerView innerview = this.mInnerView;
        if (innerview == null || !(innerview instanceof View)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ((View) this.mInnerView).setId(2131363692);
        addView((View) this.mInnerView, layoutParams);
    }

    public void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1244194781")) {
            iSurgeon.surgeon$dispatch("1244194781", new Object[]{this});
        } else {
            close(OnePopModule.OnePopLoseReasonCode.OnViewJSClose, "commonJsClose", null, null);
        }
    }

    public final void consoleLog(String str, ConsoleLogger$Level consoleLogger$Level) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "657531067")) {
            iSurgeon.surgeon$dispatch("657531067", new Object[]{this, str, consoleLogger$Level});
        } else {
            f.f("%s.%s.%s", "Console", Character.valueOf(consoleLogger$Level.sign), str);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PenetrateFrame
    public /* bridge */ /* synthetic */ void destroy() {
        super.destroy();
    }

    public void destroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1012601526")) {
            iSurgeon.surgeon$dispatch("1012601526", new Object[]{this});
            return;
        }
        this.l = true;
        PopLayer.m().t(this);
        if (this.mEventListener != null) {
            synchronized (PopLayerBaseView.class) {
                this.mEventListener.onPopLayerViewRemoved();
            }
        }
    }

    public void displayMe() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1031963803")) {
            iSurgeon.surgeon$dispatch("1031963803", new Object[]{this});
            return;
        }
        if (isDisplaying()) {
            return;
        }
        this.j = true;
        setVisibility(0);
        if (!this.k) {
            e();
        }
        this.k = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mPopRequest.i().q = a50.a.d(new StringBuilder(), jElapsedRealtime - this.mPopRequest.i().L, InitSecurityBridge.BLANK_STRING);
        this.mPopRequest.i().h = "true";
        f.f("PopLayerBaseView.displayMe.invisibleTime=%s", this.mPopRequest.i().q);
        this.g = jElapsedRealtime;
        this.f = true;
        if (this.mPopRequest instanceof k) {
            PopPageControlManager.m().updatePageFreq(k.v(this.mPopRequest), k.z(this.mPopRequest));
        }
        try {
            this.mPopRequest.i().i = d.f().g(this.mPopRequest);
        } catch (Throwable th) {
            f.h("PopLayerBaseView.displayMe.notifyDisplay.error.", th);
        }
        onReceiveEvent("PopLayer.Displayed", null);
        PopLayer.m().u(this);
        if (this.mEventListener != null) {
            synchronized (PopLayerBaseView.class) {
                this.mEventListener.onPopLayerViewDisplayed();
            }
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1855347587")) {
            iSurgeon.surgeon$dispatch("-1855347587", new Object[]{this});
            return;
        }
        BaseConfigItem baseConfigItemV = k.v(this.mPopRequest);
        if (baseConfigItemV == null || baseConfigItemV.closeOnTime <= 1) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new t(this, 2), baseConfigItemV.closeOnTime * SecExceptionCode.SEC_ERROR_ATLAS_ENC);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531561434")) {
            iSurgeon.surgeon$dispatch("-1531561434", new Object[]{this});
            return;
        }
        Request request = this.mPopRequest;
        if (request instanceof k) {
            k kVar = (k) request;
            c.d(kVar);
            if (kVar.i().B == OnePopModule.OnePopLoseReasonCode.OnViewErrorClose || kVar.i().B == OnePopModule.OnePopLoseReasonCode.OnViewJSClose) {
                c.e(kVar);
            }
        }
    }

    public void finishPop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130237271")) {
            iSurgeon.surgeon$dispatch("2130237271", new Object[]{this});
        } else {
            this.mPopRequest.b();
        }
    }

    public SpannableStringBuilder getInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "776013524") ? (SpannableStringBuilder) iSurgeon.surgeon$dispatch("776013524", new Object[]{this}) : new SpannableStringBuilder("simpleInfo");
    }

    public String getNativeNotifyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "430879983") ? (String) iSurgeon.surgeon$dispatch("430879983", new Object[]{this}) : "null";
    }

    public Request getPopRequest() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-429974986") ? (Request) iSurgeon.surgeon$dispatch("-429974986", new Object[]{this}) : this.mPopRequest;
    }

    public String getUUID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2067139076") ? (String) iSurgeon.surgeon$dispatch("-2067139076", new Object[]{this}) : k.E(getPopRequest());
    }

    public void hide() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "363259283")) {
            iSurgeon.surgeon$dispatch("363259283", new Object[]{this});
        } else {
            setVisibility(4);
        }
    }

    public void increaseReadTimes() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865206503")) {
            iSurgeon.surgeon$dispatch("1865206503", new Object[]{this});
            return;
        }
        this.mPopRequest.n();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1935501164")) {
            iSurgeon2.surgeon$dispatch("-1935501164", new Object[]{this});
        } else {
            try {
                e.L(PopLayer.m().f(), ((k) this.mPopRequest).y().uri, ((k) this.mPopRequest).w().globalExtension.interactionType);
            } catch (Exception e) {
                e.printStackTrace();
                f.h("updateLayerShowTimeAndCountWithPageUriAndLayerType.error.", e);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1797856071")) {
            iSurgeon3.surgeon$dispatch("-1797856071", new Object[]{this});
        } else {
            try {
                BaseConfigItem baseConfigItemW = ((k) this.mPopRequest).w();
                BaseConfigItem.GlobalExtension globalExtension = baseConfigItemW.globalExtension;
                if (globalExtension != null && !TextUtils.isEmpty(globalExtension.interactionType)) {
                    e.F(PopLayer.m().f(), baseConfigItemW.globalExtension.interactionType);
                }
            } catch (Exception e2) {
                f.h("updateGlobalShowCountOneDay.error.", e2);
            }
        }
        e.D(getUUID());
    }

    public void init(Context context, Request request) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488366780")) {
            iSurgeon.surgeon$dispatch("-488366780", new Object[]{this, context, request});
            return;
        }
        this.l = false;
        request.i().e = "true";
        request.i().f = "true";
        request.i().g = "true";
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        request.i().getClass();
        request.i().L = jElapsedRealtime;
        f.f("PopLayerBaseView.init.start.loadStartTimeStamp=%s", Long.valueOf(jElapsedRealtime));
    }

    public boolean isClosed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2063559459") ? ((Boolean) iSurgeon.surgeon$dispatch("2063559459", new Object[]{this})).booleanValue() : this.l;
    }

    public boolean isDisplaying() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "418864431") ? ((Boolean) iSurgeon.surgeon$dispatch("418864431", new Object[]{this})).booleanValue() : this.j;
    }

    public void navToUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1985411154")) {
            iSurgeon.surgeon$dispatch("-1985411154", new Object[]{this, str});
        } else {
            syncJumpToUrlInfo(str);
            PopLayer.m().h().navToUrl(getContext(), str);
        }
    }

    public void onActivityPaused(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2035839429")) {
            iSurgeon.surgeon$dispatch("-2035839429", new Object[]{this, Boolean.valueOf(z)});
        } else if (isDisplaying()) {
            this.h = (SystemClock.elapsedRealtime() - this.g) + this.h;
            this.f = false;
        }
    }

    public void onActivityResumed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747300428")) {
            iSurgeon.surgeon$dispatch("1747300428", new Object[]{this});
        } else if (isDisplaying()) {
            this.g = SystemClock.elapsedRealtime();
            this.f = true;
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PenetrateFrame, android.view.ViewGroup
    public /* bridge */ /* synthetic */ boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void onReceiveEvent(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1974873843")) {
            iSurgeon.surgeon$dispatch("1974873843", new Object[]{this, str, str2});
        } else {
            f.f("PopLayerBaseView.onReceiveEvent:{eventName:%s,params:%s},You should overwrite this method to hold event.", str, str2);
        }
    }

    @Deprecated
    public void onViewAdded(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-482773809")) {
            iSurgeon.surgeon$dispatch("-482773809", new Object[]{this, context});
        }
    }

    @Deprecated
    public void onViewRemoved(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1786434863")) {
            iSurgeon.surgeon$dispatch("1786434863", new Object[]{this, context});
        }
    }

    public void onViewUIAdded() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784838829")) {
            iSurgeon.surgeon$dispatch("1784838829", new Object[]{this});
            return;
        }
        try {
            this.i++;
            this.mPopRequest.i().a = false;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (isDisplaying()) {
                this.g = jElapsedRealtime;
                this.h = 0L;
                if (this.i > 1) {
                    this.mPopRequest.i().q = null;
                }
            } else if (this.i > 1) {
                this.mPopRequest.i().L = jElapsedRealtime;
            }
        } catch (Throwable th) {
            f.h("PopLayerBaseView.onViewUIAdded.error.", th);
        }
        f.g("pageLifeCycle", k.E(this.mPopRequest), "PopLayerBaseView.onViewAdded.", new Object[0]);
        onReceiveEvent("PopLayer.onViewAdded", null);
        o.d(this);
    }

    public void onViewUIRemoved() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "48847181")) {
            iSurgeon.surgeon$dispatch("48847181", new Object[]{this});
            return;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (isDisplaying()) {
                if (this.f) {
                    this.h = (jElapsedRealtime - this.g) + this.h;
                }
                this.mPopRequest.i().r = this.h + InitSecurityBridge.BLANK_STRING;
                f.f("PopLayerBaseView.onViewUIRemoved.retainTime=%s", Long.valueOf(this.h));
            } else {
                this.mPopRequest.i().q = (jElapsedRealtime - this.mPopRequest.i().L) + InitSecurityBridge.BLANK_STRING;
                f.f("PopLayerBaseView.onViewUIRemoved.invisibleTime=%s", this.mPopRequest.i().q);
            }
            f();
        } catch (Throwable th) {
            f.h("PopLayerBaseView.onViewUIRemoved.error.", th);
        }
        f.g("pageLifeCycle", k.E(this.mPopRequest), "PopLayerBaseView.onViewRemoved.", new Object[0]);
        onReceiveEvent("PopLayer.onViewRemoved", null);
        o.e(this);
    }

    public void putOnePopExtras(JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1154058440")) {
            iSurgeon.surgeon$dispatch("-1154058440", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null || jSONObject.isEmpty()) {
            return;
        }
        try {
            for (String str : jSONObject.keySet()) {
                if (!TextUtils.isEmpty(str) && (obj = jSONObject.get(str)) != null) {
                    this.mPopRequest.i().M.put(str, obj);
                }
            }
        } catch (Throwable th) {
            f.h("PopLayerBaseView.putOnePopExtras.error.", th);
        }
    }

    public void removeCloseButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2093634287")) {
            iSurgeon.surgeon$dispatch("2093634287", new Object[]{this});
            return;
        }
        ImageView imageView = this.mBtnClose;
        if (imageView == null) {
            f.f("removeCloseButton.Not use closeButton.", new Object[0]);
            return;
        }
        removeView(imageView);
        this.mBtnClose = null;
        f.f("PopLayerBaseView.removeCloseButton.", new Object[0]);
    }

    @Deprecated
    public void selectAndOperate(org.json.JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899743342")) {
            iSurgeon.surgeon$dispatch("-899743342", new Object[]{this, jSONObject});
        }
    }

    public void setContentId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885436755")) {
            iSurgeon.surgeon$dispatch("-885436755", new Object[]{this, str});
        } else {
            this.mPopRequest.i().A = str;
        }
    }

    public void setEventListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10154011")) {
            iSurgeon.surgeon$dispatch("10154011", new Object[]{this, aVar});
        } else {
            this.mEventListener = aVar;
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PenetrateFrame
    public /* bridge */ /* synthetic */ void setFindTextureSurfaceViewRectWhenTouch(boolean z) {
        super.setFindTextureSurfaceViewRectWhenTouch(z);
    }

    public void setPopRequest(Request request) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1952610890")) {
            iSurgeon.surgeon$dispatch("-1952610890", new Object[]{this, request});
        } else {
            this.mPopRequest = request;
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PenetrateFrame
    public /* bridge */ /* synthetic */ void setUseCacheMark(boolean z) {
        super.setUseCacheMark(z);
    }

    public void setViewTimeLineTime(long j, long j2, long j3, long j4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795970336")) {
            iSurgeon.surgeon$dispatch("795970336", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4)});
            return;
        }
        if (j > 0) {
            this.mPopRequest.i().s = String.valueOf(j);
        }
        if (j2 > 0) {
            this.mPopRequest.i().t = String.valueOf(j2);
        }
        if (j3 > 0) {
            this.mPopRequest.i().u = String.valueOf(j3);
        }
        if (j4 > 0) {
            this.mPopRequest.i().v = String.valueOf(j4);
        }
    }

    public void show() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1517931000")) {
            iSurgeon.surgeon$dispatch("1517931000", new Object[]{this});
        } else if (this.j) {
            setVisibility(0);
            if (!this.k) {
                e();
            }
            this.k = true;
        }
    }

    public void showCloseButton(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-48061908")) {
            iSurgeon.surgeon$dispatch("-48061908", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (!z && this.mBtnClose == null) {
            f.f("showCloseButton.Not use closeButton.", Boolean.valueOf(z));
            return;
        }
        int i = z ? 0 : 8;
        if (this.mBtnClose == null) {
            ImageView imageView = new ImageView(getContext());
            this.mBtnClose = imageView;
            imageView.setBackgroundResource(2131232091);
            this.mBtnClose.setContentDescription("关闭弹窗");
            this.mBtnClose.setOnClickListener(new p0(this, 2));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(80, 80);
            layoutParams.rightMargin = t30.k.a(getContext());
            layoutParams.topMargin = t30.k.a(getContext());
            layoutParams.gravity = 53;
            addView(this.mBtnClose, layoutParams);
        }
        this.mBtnClose.setVisibility(i);
        f.f("PopLayerBaseView.showCloseButton.show{%s}", Boolean.valueOf(z));
    }

    public void syncJumpToUrlInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "53700774")) {
            iSurgeon.surgeon$dispatch("53700774", new Object[]{this, str});
            return;
        }
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("poplayer")) {
                return;
            }
            this.mPopRequest.i().c(str);
            if (this.mPopRequest instanceof k) {
                b.a().startJump(((k) this.mPopRequest).w(), ((k) this.mPopRequest).y(), this.mPopRequest.k(), this.mPopRequest.i().a());
            }
        } catch (Throwable th) {
            f.h("syncJumpToUrlInfo.error.", th);
        }
    }

    public void close(OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode, String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096024384")) {
            iSurgeon.surgeon$dispatch("-1096024384", new Object[]{this, onePopLoseReasonCode, str, str2, str3});
            return;
        }
        try {
            this.l = true;
            Request request = this.mPopRequest;
            if (request != null) {
                request.i().B = onePopLoseReasonCode;
                this.mPopRequest.i().C = str;
                this.mPopRequest.i().D = str2;
                this.mPopRequest.i().E = str3;
            }
            PopLayer.m().R(this.mPopRequest);
            f();
            f.f("close.success", new Object[0]);
        } catch (Throwable th) {
            f.h("close.error.", th);
        }
    }
}
