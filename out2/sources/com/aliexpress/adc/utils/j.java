package com.aliexpress.adc.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.common.util.ToastUtil;
import com.taobao.orange.util.MD5Util;
import java.util.Set;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @SourceDebugExtension({"SMAP\nContainerUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContainerUtil.kt\ncom/aliexpress/adc/utils/ContainerUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n1855#2,2:190\n1855#2,2:192\n*S KotlinDebug\n*F\n+ 1 ContainerUtil.kt\ncom/aliexpress/adc/utils/ContainerUtil$Companion\n*L\n93#1:190,2\n125#1:192,2\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final String a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-881915502")) {
                return (String) iSurgeon.surgeon$dispatch("-881915502", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            String strMd5 = MD5Util.md5(str);
            kotlin.jvm.internal.i.e(strMd5, "md5(url)");
            return strMd5;
        }

        @JvmStatic
        @NotNull
        public final String b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-751288594") ? (String) iSurgeon.surgeon$dispatch("-751288594", new Object[]{this, str}) : String.valueOf(str.hashCode());
        }

        @JvmStatic
        @SuppressLint({"InternalInsetResource"})
        public final int c(@Nullable Activity activity) {
            int dimensionPixelSize;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1626004749")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1626004749", new Object[]{this, activity})).intValue();
            }
            if (activity == null) {
                return 0;
            }
            try {
                Resources resources = activity.getResources();
                kotlin.jvm.internal.i.e(resources, "activity.resources");
                int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                if (dimensionPixelSize <= 0) {
                    try {
                        Rect rect = new Rect();
                        View decorView = activity.getWindow().getDecorView();
                        kotlin.jvm.internal.i.e(decorView, "activity.window.decorView");
                        decorView.getWindowVisibleDisplayFrame(rect);
                        dimensionPixelSize = decorView.getRootView().getHeight() - rect.bottom;
                    } catch (Throwable th) {
                        th = th;
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                th = th2;
                dimensionPixelSize = 0;
            }
            if (dimensionPixelSize <= 0) {
                return 0;
            }
            return dimensionPixelSize;
        }

        @JvmStatic
        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-489650815") ? ((Integer) iSurgeon.surgeon$dispatch("-489650815", new Object[]{this})).intValue() : com.aidc.immortal.a.a.getResources().getDisplayMetrics().heightPixels;
        }

        @JvmStatic
        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1558600514") ? ((Integer) iSurgeon.surgeon$dispatch("1558600514", new Object[]{this})).intValue() : com.aidc.immortal.a.a.getResources().getDisplayMetrics().widthPixels;
        }

        public final boolean f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "268771186")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("268771186", new Object[]{this})).booleanValue();
            }
            return y51.c.b().a() != null && (av0.b.a() || d.a.b());
        }

        public final boolean g(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2061175929")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2061175929", new Object[]{this, Boolean.valueOf(z)})).booleanValue();
            }
            if (!z) {
                try {
                    if (!j.a.f()) {
                        Result.constructor-impl(kotlin.l.a);
                        return false;
                    }
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            return ((za0.g) za0.k.d(za0.g.class)).n();
        }

        @JvmStatic
        public final boolean h(@NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1475723569")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1475723569", new Object[]{this, str, str2})).booleanValue();
            }
            kotlin.jvm.internal.i.f(str, "configUrl");
            kotlin.jvm.internal.i.f(str2, "targetUrl");
            try {
                if (kotlin.text.t.t(str, "://", false)) {
                    str = "https".concat(str);
                } else if (!kotlin.text.t.t(str, "http", false)) {
                    str = "https://".concat(str);
                }
                Uri uri = Uri.parse(str);
                Uri uri2 = Uri.parse(str2);
                boolean zA = kotlin.jvm.internal.i.a(uri.getPath(), uri2.getPath());
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                kotlin.jvm.internal.i.e(queryParameterNames, "configUri.queryParameterNames");
                boolean z = true;
                for (String str3 : queryParameterNames) {
                    if (!kotlin.jvm.internal.i.a(uri.getQueryParameters(str3), uri2.getQueryParameters(str3))) {
                        z = false;
                    }
                }
                return z && zA;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return false;
            }
        }

        @JvmStatic
        public final void i() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2009976180")) {
                iSurgeon.surgeon$dispatch("-2009976180", new Object[]{this, "命中CSR快照"});
            } else if (f()) {
                ToastUtil.b(com.aidc.immortal.a.a, 0, "命中CSR快照");
            }
        }

        @JvmStatic
        public final boolean j(@Nullable Uri uri) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "728441201")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("728441201", new Object[]{this, uri})).booleanValue();
            }
            return AdcConfigManager.a.e("adc_enable_manifest_preset", true) && er.a.a.j(uri) != null;
        }
    }
}
