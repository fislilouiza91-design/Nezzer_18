package com.aliexpress.adc.module.embedview.search;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.taobao.windvane.embed.BaseEmbedView;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.h;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.aliexpress.search.service.ISearchServiceV2;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0015\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001f\u001a\u00020\u00172\u0010\u0010\u001d\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u001c2\u0010\u0010\u001e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/aliexpress/adc/module/embedview/search/AEAdcSearchbarProxy;", "Landroid/taobao/windvane/embed/BaseEmbedView;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "isPreRenderWebView", "()Z", InitSecurityBridge.BLANK_STRING, "getViewType", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "Landroid/view/View;", "generateView", "(Landroid/content/Context;)Landroid/view/View;", "getView", "()Landroid/view/View;", "action", "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "Lkotlin/l;", "onDestroy", "Landroid/graphics/Bitmap;", "getSnapShot", "()Landroid/graphics/Bitmap;", InitSecurityBridge.BLANK_STRING, "strings", "strings1", "onParamChanged", "([Ljava/lang/String;[Ljava/lang/String;)V", "onAttachedToWebView", "onDetachedFromWebView", InitSecurityBridge.BLANK_STRING, "i", "onVisibilityChanged", "(I)V", "Luq/a;", "target", "Luq/a;", "module-adc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AEAdcSearchbarProxy extends BaseEmbedView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private uq.a target;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public AEAdcSearchbarProxy() {
        try {
            ISearchServiceV2 serviceInstance = c.getServiceInstance(ISearchServiceV2.class);
            uq.a adcSearchBox = serviceInstance != null ? serviceInstance.getAdcSearchBox() : null;
            i.c(adcSearchBox);
            this.target = adcSearchBox;
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    private final boolean isPreRenderWebView() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1169877584")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1169877584", new Object[]{this})).booleanValue();
        }
        try {
            h hVar = ((BaseEmbedView) this).webView;
            Context context = hVar != null ? hVar.getContext() : null;
            if (context != null) {
                if (context instanceof MutableContextWrapper) {
                    Context context2 = ((BaseEmbedView) this).webView.getContext();
                    i.d(context2, "null cannot be cast to non-null type android.content.MutableContextWrapper");
                    context = ((MutableContextWrapper) context2).getBaseContext();
                }
                z = !(context instanceof Activity);
            }
            Result.constructor-impl(l.a);
            return z;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return z;
        }
    }

    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1314954316")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1314954316", new Object[]{this, action, params, callback})).booleanValue();
        }
        a aVar = new a();
        uq.a aVar2 = this.target;
        if (aVar2 != null) {
            return aVar2.a(action, params, aVar);
        }
        i.o("target");
        throw null;
    }

    @NotNull
    public View generateView(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1033616430")) {
            return (View) iSurgeon.surgeon$dispatch("1033616430", new Object[]{this, context});
        }
        try {
            uq.a aVar = this.target;
            if (aVar == null) {
                i.o("target");
                throw null;
            }
            Map<String, ? extends Object> map = ((BaseEmbedView) this).params.mObjectParam;
            i.d(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            h hVar = ((BaseEmbedView) this).webView;
            i.d(hVar, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewB = aVar.b(context, map, (ViewGroup) hVar);
            i.d(viewB, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewB;
            Object obj = ((BaseEmbedView) this).params.mObjectParam.get("backgroundColor");
            if (obj == null) {
                return viewGroup;
            }
            viewGroup.setBackgroundColor(Color.parseColor((String) obj));
            return viewGroup;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return new View(context);
        }
    }

    @NotNull
    public Bitmap getSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-442891848")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-442891848", new Object[]{this});
        }
        uq.a aVar = this.target;
        if (aVar != null) {
            return aVar.getSnapShot();
        }
        i.o("target");
        throw null;
    }

    @Nullable
    public View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146952453")) {
            return (View) iSurgeon.surgeon$dispatch("-1146952453", new Object[]{this});
        }
        try {
            if (!isPreRenderWebView()) {
                return super.getView();
            }
            View view = ((BaseEmbedView) this).view;
            if (view != null) {
                return view;
            }
            d.c("PreRender", "AEPhaSearchbarProxy generateView");
            View viewGenerateView = generateView(new MutableContextWrapper(com.aidc.immortal.a.a));
            ((BaseEmbedView) this).view = viewGenerateView;
            return viewGenerateView;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return super.getView();
        }
    }

    @NotNull
    public String getViewType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "582852897") ? (String) iSurgeon.surgeon$dispatch("582852897", new Object[]{this}) : "AESearchBar";
    }

    public void onAttachedToWebView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487440857")) {
            iSurgeon.surgeon$dispatch("487440857", new Object[]{this});
            return;
        }
        uq.a aVar = this.target;
        if (aVar != null) {
            aVar.onAttachedToWebView();
        } else {
            i.o("target");
            throw null;
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1971377977")) {
            iSurgeon.surgeon$dispatch("1971377977", new Object[]{this});
            return;
        }
        uq.a aVar = this.target;
        if (aVar != null) {
            aVar.onDestroy();
        } else {
            i.o("target");
            throw null;
        }
    }

    public void onDetachedFromWebView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-465297130")) {
            iSurgeon.surgeon$dispatch("-465297130", new Object[]{this});
            return;
        }
        uq.a aVar = this.target;
        if (aVar != null) {
            aVar.onDetachedFromWebView();
        } else {
            i.o("target");
            throw null;
        }
    }

    public void onParamChanged(@Nullable String[] strings, @Nullable String[] strings1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1533210384")) {
            iSurgeon.surgeon$dispatch("1533210384", new Object[]{this, strings, strings1});
            return;
        }
        uq.a aVar = this.target;
        if (aVar != null) {
            aVar.onParamChanged(strings, strings1);
        } else {
            i.o("target");
            throw null;
        }
    }

    public void onVisibilityChanged(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1974703026")) {
            iSurgeon.surgeon$dispatch("1974703026", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        uq.a aVar = this.target;
        if (aVar != null) {
            aVar.onVisibilityChanged(i);
        } else {
            i.o("target");
            throw null;
        }
    }
}
