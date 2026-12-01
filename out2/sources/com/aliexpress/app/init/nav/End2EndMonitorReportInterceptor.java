package com.aliexpress.app.init.nav;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.b;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.common.util.ToastUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u90.c;
import u90.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/app/init/nav/End2EndMonitorReportInterceptor;", "Lgh0/a;", "<init>", "()V", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class End2EndMonitorReportInterceptor implements gh0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final End2EndMonitorReportInterceptor a = new End2EndMonitorReportInterceptor();

    public static final class a implements zt0.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static l b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "954419942")) {
                return (l) iSurgeon.surgeon$dispatch("954419942", new Object[0]);
            }
            ToastUtil.b(com.aidc.immortal.a.a, 0, "已开启端到端全链路埋点 uniqueId 关联，请重启 App");
            return l.a;
        }

        public static l c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1464954119")) {
                return (l) iSurgeon.surgeon$dispatch("1464954119", new Object[0]);
            }
            ToastUtil.b(com.aidc.immortal.a.a, 0, "请检查后重试");
            return l.a;
        }

        public final void a(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-117744599")) {
                iSurgeon.surgeon$dispatch("-117744599", new Object[]{this, Boolean.valueOf(z)});
            } else {
                if (!z) {
                    b.d(new c());
                    return;
                }
                b.d(new d());
                anet.channel.b.c();
                ib0.a.c().u("enableEnd2EndMonitorUniqueId", true);
            }
        }
    }

    private End2EndMonitorReportInterceptor() {
    }

    public final boolean a(@NotNull Context context, @Nullable h hVar, @NotNull String str, @Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068518695")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1068518695", new Object[]{this, context, hVar, str, uri})).booleanValue();
        }
        i.f(context, "context");
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (!t.t(str, "https://m.aliexpress.com/e2e/monitor/report", false)) {
            return false;
        }
        zt0.b.a.b(new a());
        return true;
    }
}
