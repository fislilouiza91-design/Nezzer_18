package com.aliexpress.adc.adapter.prerender;

import android.annotation.SuppressLint;
import android.content.Context;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.util.AttributeSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.webview.AdcUCWebview;
import com.aliexpress.adc.webview.base.WebviewFetchType;
import com.aliexpress.adc.webview.base.prerender.PreRenderCallback;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\u001aJ\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00142\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\u00142\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b,\u0010+J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/aliexpress/adc/adapter/prerender/AdcUCPreRenderWebview;", "Lcom/aliexpress/adc/adapter/webview/AdcUCWebview;", "Lbs/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/taobao/windvane/extra/uc/WVUCWebView$Builder;", "builder", "(Landroid/taobao/windvane/extra/uc/WVUCWebView$Builder;)V", "Lbs/c;", "getPreRenderInfo", "()Lbs/c;", "Lcom/aliexpress/adc/webview/base/prerender/PreRenderCallback;", "callback", "Lkotlin/l;", "setCallback", "(Lcom/aliexpress/adc/webview/base/prerender/PreRenderCallback;)V", InitSecurityBridge.BLANK_STRING, "isPreRender", "setIsPreRender", "(Z)V", "isPreRenderSuccess", "()Z", "onAttachedToWindow", "()V", "reload", "preRenderSuccess", "setPreRenderSuccess", InitSecurityBridge.BLANK_STRING, "getExpireTime", "()J", "time", "setExpireTime", "(J)V", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "preRenderInit", "(Ljava/lang/String;)V", "setRealUrl", "Lcom/aliexpress/adc/webview/base/WebviewFetchType;", "fetchType", "setWebviewFetchType", "(Lcom/aliexpress/adc/webview/base/WebviewFetchType;)V", "Lfs/e;", "l", "Lkotlin/e;", "getPreRenderDelegate", "()Lfs/e;", "preRenderDelegate", "adc-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class AdcUCPreRenderWebview extends AdcUCWebview implements bs.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e preRenderDelegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdcUCPreRenderWebview(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.preRenderDelegate = kotlin.f.b(new kv1.a<fs.e>() { // from class: com.aliexpress.adc.adapter.prerender.AdcUCPreRenderWebview$preRenderDelegate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final fs.e m3invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1876698676") ? (fs.e) iSurgeon.surgeon$dispatch("1876698676", new Object[]{this}) : new fs.e(this.this$0);
            }
        });
    }

    private final fs.e getPreRenderDelegate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1060660068") ? (fs.e) iSurgeon.surgeon$dispatch("-1060660068", new Object[]{this}) : (fs.e) this.preRenderDelegate.getValue();
    }

    public long getExpireTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1127724021") ? ((Long) iSurgeon.surgeon$dispatch("1127724021", new Object[]{this})).longValue() : getPreRenderDelegate().getExpireTime();
    }

    @Override // bs.b
    @NotNull
    public bs.c getPreRenderInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "543373184") ? (bs.c) iSurgeon.surgeon$dispatch("543373184", new Object[]{this}) : getPreRenderDelegate().getPreRenderInfo();
    }

    public boolean isPreRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "63021272") ? ((Boolean) iSurgeon.surgeon$dispatch("63021272", new Object[]{this})).booleanValue() : getPreRenderDelegate().isPreRender();
    }

    public boolean isPreRenderSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1364879753") ? ((Boolean) iSurgeon.surgeon$dispatch("-1364879753", new Object[]{this})).booleanValue() : getPreRenderDelegate().isPreRenderSuccess();
    }

    @Override // com.aliexpress.adc.adapter.webview.AdcUCWebview, com.aliexpress.adc.webview.impl.uc.BaseUCWebview
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1645782297")) {
            iSurgeon.surgeon$dispatch("1645782297", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            getPreRenderDelegate().d();
        }
    }

    public void preRenderInit(@Nullable String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1377621924")) {
            iSurgeon.surgeon$dispatch("1377621924", new Object[]{this, url});
        } else {
            getPreRenderDelegate().preRenderInit(url);
        }
    }

    @Override // as.g
    public void reload() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688981166")) {
            iSurgeon.surgeon$dispatch("1688981166", new Object[]{this});
            return;
        }
        injectJsEarly("window._wv_preload=false;" + getPreRenderDelegate().c());
        super.reload();
    }

    @Override // bs.b
    public void setCallback(@NotNull PreRenderCallback callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64344359")) {
            iSurgeon.surgeon$dispatch("64344359", new Object[]{this, callback});
        } else {
            kotlin.jvm.internal.i.f(callback, "callback");
            getPreRenderDelegate().setCallback(callback);
        }
    }

    public void setExpireTime(long time) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-340415761")) {
            iSurgeon.surgeon$dispatch("-340415761", new Object[]{this, Long.valueOf(time)});
        } else {
            getPreRenderDelegate().setExpireTime(time);
        }
    }

    @Override // bs.b
    public void setIsPreRender(boolean isPreRender) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1422075546")) {
            iSurgeon.surgeon$dispatch("1422075546", new Object[]{this, Boolean.valueOf(isPreRender)});
        } else {
            getPreRenderDelegate().setIsPreRender(isPreRender);
        }
    }

    public void setPreRenderSuccess(boolean preRenderSuccess) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864188957")) {
            iSurgeon.surgeon$dispatch("1864188957", new Object[]{this, Boolean.valueOf(preRenderSuccess)});
        } else {
            getPreRenderDelegate().setPreRenderSuccess(preRenderSuccess);
        }
    }

    @Override // bs.b
    public void setRealUrl(@Nullable String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "111807266")) {
            iSurgeon.surgeon$dispatch("111807266", new Object[]{this, url});
        } else {
            getPreRenderDelegate().setRealUrl(url);
        }
    }

    @Override // com.aliexpress.adc.webview.impl.uc.BaseUCWebview, as.i
    public void setWebviewFetchType(@NotNull WebviewFetchType fetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322273072")) {
            iSurgeon.surgeon$dispatch("-322273072", new Object[]{this, fetchType});
            return;
        }
        kotlin.jvm.internal.i.f(fetchType, "fetchType");
        super.setWebviewFetchType(fetchType);
        if (fetchType == WebviewFetchType.PRE_RENDER) {
            getPreRenderDelegate().setIsPreRender(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdcUCPreRenderWebview(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.preRenderDelegate = kotlin.f.b(new kv1.a<fs.e>() { // from class: com.aliexpress.adc.adapter.prerender.AdcUCPreRenderWebview$preRenderDelegate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final fs.e m3invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1876698676") ? (fs.e) iSurgeon.surgeon$dispatch("1876698676", new Object[]{this}) : new fs.e(this.this$0);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdcUCPreRenderWebview(@NotNull WVUCWebView.Builder builder) {
        super(builder);
        kotlin.jvm.internal.i.f(builder, "builder");
        this.preRenderDelegate = kotlin.f.b(new kv1.a<fs.e>() { // from class: com.aliexpress.adc.adapter.prerender.AdcUCPreRenderWebview$preRenderDelegate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final fs.e m3invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1876698676") ? (fs.e) iSurgeon.surgeon$dispatch("1876698676", new Object[]{this}) : new fs.e(this.this$0);
            }
        });
    }
}
