package com.alibaba.aliexpress.android.search.core.refine;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.x;
import com.alibaba.aliexpress.android.search.core.refine.adc.AdcFilterDialogFragment;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\fJ#\u0010\u000e\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ-\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/refine/FilterPlugin;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "Lkotlin/l;", "getFilterData", "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", "closeWindow", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", SearchEventType.CAR_CLICK_TO_REFRESH_PAGE, "registerFilterRefresh", "action", CodeInputView.EMPTY_TEXT, "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FilterPlugin extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f7161a;

        public b(WVCallBackContext wVCallBackContext) {
            this.f7161a = wVCallBackContext;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1873879197")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1873879197", new Object[]{this})).booleanValue();
            }
            return true;
        }

        public final void b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1295671143")) {
                iSurgeon.surgeon$dispatch("-1295671143", new Object[]{this, str});
                return;
            }
            WVResult wVResult = new WVResult();
            wVResult.setData(new JSONObject(str));
            WVCallBackContext wVCallBackContext = this.f7161a;
            if (wVCallBackContext != null) {
                wVCallBackContext.success(wVResult);
            }
        }

        public final void c(@NotNull com.alibaba.fastjson.JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1936503692")) {
                iSurgeon.surgeon$dispatch("1936503692", new Object[]{this, jSONObject});
                return;
            }
            WVResult wVResult = new WVResult();
            wVResult.setData(new JSONObject(jSONObject.toJSONString()));
            WVCallBackContext wVCallBackContext = this.f7161a;
            if (wVCallBackContext != null) {
                wVCallBackContext.success(wVResult);
            }
        }

        public final void d(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-598503361")) {
                iSurgeon.surgeon$dispatch("-598503361", new Object[]{this, Boolean.TRUE});
            }
        }

        public final void e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "714809104")) {
                iSurgeon.surgeon$dispatch("714809104", new Object[]{this, Boolean.FALSE});
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    private final void closeWindow(WVCallBackContext callback) {
        com.alibaba.aliexpress.android.search.core.refine.b bVarA;
        l<rb.d, kotlin.l> format;
        android.taobao.windvane.webview.h webview;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785917022")) {
            iSurgeon.surgeon$dispatch("-1785917022", new Object[]{this, callback});
            return;
        }
        FragmentActivity fragmentActivity = null;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        if (context instanceof MutableContextWrapper) {
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) context;
            if (mutableContextWrapper.getBaseContext() instanceof FragmentActivity) {
                Context baseContext = mutableContextWrapper.getBaseContext();
                i.d(baseContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                fragmentActivity = (FragmentActivity) baseContext;
            } else if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            }
        } else if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        }
        if (fragmentActivity == null || (bVarA = com.alibaba.aliexpress.android.search.core.refine.b.f7169a.a(fragmentActivity)) == null || (format = bVarA.getFormat()) == null) {
            return;
        }
        format.invoke(new rb.d(SearchEventType.CLOSE_FILTER_WINDOW, null, null, new Object[0], 6));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    private final void getFilterData(String params, WVCallBackContext callback) {
        FragmentActivity fragmentActivity;
        y9.e eVarN0;
        Object obj;
        Object obj2;
        android.taobao.windvane.webview.h webview;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379494916")) {
            iSurgeon.surgeon$dispatch("-1379494916", new Object[]{this, params, callback});
            return;
        }
        kotlin.l lVar = null;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        if (context instanceof MutableContextWrapper) {
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) context;
            if (mutableContextWrapper.getBaseContext() instanceof FragmentActivity) {
                Context baseContext = mutableContextWrapper.getBaseContext();
                i.d(baseContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                fragmentActivity = (FragmentActivity) baseContext;
            } else if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
        } else if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            return;
        }
        Object objB = fragmentActivity.getSupportFragmentManager().B("adc_dialog");
        if (objB instanceof AdcFilterDialogFragment) {
            AdcFilterDialogFragment adcFilterDialogFragment = (AdcFilterDialogFragment) objB;
            if (adcFilterDialogFragment.F2()) {
                String strE2 = adcFilterDialogFragment.E2();
                if (TextUtils.isEmpty(strE2)) {
                    adcFilterDialogFragment.G2(new a());
                    return;
                }
                try {
                    WVResult wVResult = new WVResult();
                    wVResult.setData(new JSONObject(strE2));
                    if (callback != null) {
                        callback.success(wVResult);
                        lVar = kotlin.l.a;
                    }
                    obj2 = Result.constructor-impl(lVar);
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th2));
                }
                Throwable th3 = Result.exceptionOrNull-impl(obj2);
                if (th3 != null) {
                    th3.printStackTrace();
                    return;
                }
                return;
            }
        }
        x xVarB = fragmentActivity.getSupportFragmentManager().B("SrpPageFragment");
        if (!(xVarB instanceof com.alibaba.aliexpress.android.search.core.refine.v2.b)) {
            com.alibaba.aliexpress.android.search.core.refine.b bVarA = com.alibaba.aliexpress.android.search.core.refine.b.f7169a.a(fragmentActivity);
            if (bVarA == null || (eVarN0 = bVarA.N0()) == null) {
                return;
            }
            f fVar = new f(eVarN0);
            fVar.d(new b(callback));
            fVar.g(params);
            return;
        }
        com.alibaba.aliexpress.android.search.core.refine.v2.b bVar = (com.alibaba.aliexpress.android.search.core.refine.v2.b) xVarB;
        com.alibaba.fastjson.JSONObject jSONObjectB = bVar.b();
        if (jSONObjectB == null) {
            bVar.c();
            return;
        }
        try {
            WVResult wVResult2 = new WVResult();
            wVResult2.setData(new JSONObject(jSONObjectB.toJSONString()));
            ((com.alibaba.aliexpress.android.search.core.refine.v2.b) xVarB).a();
            if (callback != null) {
                callback.success(wVResult2);
                lVar = kotlin.l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th4) {
            obj = Result.constructor-impl(kotlin.g.a(th4));
        }
        Throwable th5 = Result.exceptionOrNull-impl(obj);
        if (th5 != null) {
            th5.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    private final void refreshWhenNextPageAppear(WVCallBackContext callback) {
        com.alibaba.aliexpress.android.search.core.refine.b bVarA;
        l<rb.d, kotlin.l> format;
        android.taobao.windvane.webview.h webview;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446237374")) {
            iSurgeon.surgeon$dispatch("446237374", new Object[]{this, callback});
            return;
        }
        FragmentActivity fragmentActivity = null;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        if (context instanceof MutableContextWrapper) {
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) context;
            if (mutableContextWrapper.getBaseContext() instanceof FragmentActivity) {
                Context baseContext = mutableContextWrapper.getBaseContext();
                i.d(baseContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                fragmentActivity = (FragmentActivity) baseContext;
            } else if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            }
        } else if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        }
        if (fragmentActivity == null || (bVarA = com.alibaba.aliexpress.android.search.core.refine.b.f7169a.a(fragmentActivity)) == null || (format = bVarA.getFormat()) == null) {
            return;
        }
        format.invoke(new rb.d(SearchEventType.CAR_CLICK_TO_REFRESH_PAGE, null, null, new Object[0], 6));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    private final void registerFilterRefresh(String params, WVCallBackContext callback) {
        l<rb.d, kotlin.l> format;
        android.taobao.windvane.webview.h webview;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1940543020")) {
            iSurgeon.surgeon$dispatch("-1940543020", new Object[]{this, params, callback});
            return;
        }
        FragmentActivity fragmentActivity = null;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        if (context instanceof MutableContextWrapper) {
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) context;
            if (mutableContextWrapper.getBaseContext() instanceof FragmentActivity) {
                Context baseContext = mutableContextWrapper.getBaseContext();
                i.d(baseContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                fragmentActivity = (FragmentActivity) baseContext;
            } else if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            }
        } else if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        }
        if (fragmentActivity == null) {
            return;
        }
        c.f7170a.a(callback);
        com.alibaba.aliexpress.android.search.core.refine.b bVarA = com.alibaba.aliexpress.android.search.core.refine.b.f7169a.a(fragmentActivity);
        if (bVarA == null || (format = bVarA.getFormat()) == null) {
            return;
        }
        format.invoke(new rb.d(SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_JSON, params, null, new Object[0], 4));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1334603091")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1334603091", new Object[]{this, action, params, callback})).booleanValue();
        }
        if (action != null) {
            switch (action.hashCode()) {
                case -1851299016:
                    if (action.equals("getFilterData")) {
                        getFilterData(params, callback);
                        return true;
                    }
                    break;
                case 277236744:
                    if (action.equals("closeWindow")) {
                        closeWindow(callback);
                        return true;
                    }
                    break;
                case 532294240:
                    if (action.equals("registerFilterRefresh")) {
                        registerFilterRefresh(params, callback);
                        return true;
                    }
                    break;
                case 618856556:
                    if (action.equals(SearchEventType.CAR_CLICK_TO_REFRESH_PAGE)) {
                        refreshWhenNextPageAppear(callback);
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
