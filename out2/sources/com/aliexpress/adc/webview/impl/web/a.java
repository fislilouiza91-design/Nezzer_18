package com.aliexpress.adc.webview.impl.web;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.PermissionRequest;
import androidx.fragment.app.Fragment;
import as.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import com.aliexpress.adc.ui.model.mvvm.AdcPageViewModel;
import com.aliexpress.adc.utils.y;
import com.aliexpress.adc.webview.impl.page.AdcWebPageView;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements as.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AdcWebPageView a;
    public int b;

    @NotNull
    public final kotlin.e c = f.b(new kv1.a<e>() { // from class: com.aliexpress.adc.webview.impl.web.DefaultWebChromeClient$mRefreshLayoutStatusDelegate$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final e m56invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-628683868") ? (e) iSurgeon.surgeon$dispatch("-628683868", new Object[]{this}) : new e(this.this$0.a);
        }
    });

    public a(@NotNull AdcWebPageView adcWebPageView) {
        this.a = adcWebPageView;
    }

    @Override // as.d
    public final void a(@NotNull g gVar, @Nullable String str) {
        AdcPageViewModel adcPageViewModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1227738299")) {
            iSurgeon.surgeon$dispatch("1227738299", new Object[]{this, gVar, str});
            return;
        }
        i.f(gVar, "view");
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "857470362") ? (e) iSurgeon2.surgeon$dispatch("857470362", new Object[]{this}) : (e) this.c.getValue()).h(str);
        Fragment fragmentB = this.a.b();
        if (fragmentB == null || (adcPageViewModel = (AdcPageViewModel) y.a(fragmentB, AdcPageViewModel.class)) == null) {
            return;
        }
        adcPageViewModel.onReceivedTitle(str);
    }

    @Override // as.d
    public final void b(@Nullable PermissionRequest permissionRequest) {
        String[] resources;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "906122575")) {
            iSurgeon.surgeon$dispatch("906122575", new Object[]{this, permissionRequest});
            return;
        }
        if (permissionRequest == null || (resources = permissionRequest.getResources()) == null || resources.length == 0) {
            return;
        }
        View view = this.a.getView();
        Context context = view != null ? view.getContext() : null;
        if (context == null) {
            return;
        }
        String[] resources2 = permissionRequest.getResources();
        i.e(resources2, "request.resources");
        for (String str : resources2) {
            String str2 = i.a(str, "android.webkit.resource.VIDEO_CAPTURE") ? "android.permission.CAMERA" : i.a(str, "android.webkit.resource.AUDIO_CAPTURE") ? "android.permission.RECORD_AUDIO" : null;
            if (str2 == null || !f61.b.c(context, new String[]{str2})) {
                permissionRequest.deny();
            } else {
                permissionRequest.grant(new String[]{str});
            }
        }
    }

    @Override // as.d
    public final void c(@NotNull g gVar, @Nullable Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1554293860")) {
            iSurgeon.surgeon$dispatch("-1554293860", new Object[]{this, gVar, bitmap});
        } else {
            i.f(gVar, "view");
        }
    }

    @Override // as.d
    public final boolean d(@Nullable ConsoleMessage consoleMessage) {
        String strSubstring;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1961115233")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1961115233", new Object[]{this, consoleMessage})).booleanValue();
        }
        if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
            String str = consoleMessage.lineNumber() + ": " + consoleMessage.message();
            String strMessage = consoleMessage.message();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1858474645")) {
                iSurgeon2.surgeon$dispatch("1858474645", new Object[]{this, strMessage});
            } else if (strMessage != null && !TextUtils.isEmpty(strMessage) && this.b <= 3) {
                if (strMessage.length() > 100) {
                    strSubstring = strMessage.substring(0, 100);
                    i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    strSubstring = strMessage;
                }
                ADCError aDCError = (WhiteDetectConfig.d.B() && w.u(strMessage, "render error", true)) ? new ADCError(ADCErrorType.JS_EXECUTE_ERROR, strSubstring, ErrorCode.ERROR_JS_RENDER_ERROR.getCode()) : new ADCError(ADCErrorType.JS_EXECUTE_ERROR, strSubstring, ErrorCode.ERROR_JS_RUNTIME_CONSOLE.getCode());
                g webview = this.a.getWebview();
                if (webview != null) {
                    webview.addAdcError(aDCError);
                }
                this.b++;
            }
            com.aliexpress.adc.utils.d.i("WebChromeClient", str);
        }
        return false;
    }

    @Override // as.d
    public final void m(@NotNull g gVar, int i) {
        AdcPageViewModel adcPageViewModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344618562")) {
            iSurgeon.surgeon$dispatch("344618562", new Object[]{this, gVar, Integer.valueOf(i)});
            return;
        }
        i.f(gVar, "view");
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "857470362") ? (e) iSurgeon2.surgeon$dispatch("857470362", new Object[]{this}) : (e) this.c.getValue()).f(i);
        Fragment fragmentB = this.a.b();
        if (fragmentB != null && (adcPageViewModel = (AdcPageViewModel) y.a(fragmentB, AdcPageViewModel.class)) != null) {
            adcPageViewModel.updateLoadProgress(i);
        }
        if (i > 10) {
            gVar.getWebviewState().i();
        }
    }
}
