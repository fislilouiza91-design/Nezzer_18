package com.alibaba.android.prefetchx.core.data;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.ability.result.ExecuteError;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.facebook.m;
import com.taobao.weaver.prefetch.PrefetchDataCallback;
import com.taobao.weaver.prefetch.PrefetchDataResponse;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements c.InterfaceC0081c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PrefetchDataCallback f9187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f9188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f9189d;

    public f(c cVar, boolean z10, long j10, String str, PrefetchDataCallback prefetchDataCallback, Map map) {
        this.f9189d = cVar;
        this.f9186a = str;
        this.f9187b = prefetchDataCallback;
        this.f9188c = map;
    }

    public final void a(@Nullable String str) throws Throwable {
        c cVar = this.f9189d;
        if (cVar.f9163a != null && uh.d.b()) {
            if (str == null || !str.equals(str)) {
                uh.a.c(new Throwable[0]);
            } else {
                uh.a.C0212a.a("onMtopReturn() in error with no change");
            }
        }
        String str2 = this.f9186a;
        cVar.g("got_response_fail", str2);
        uh.b.a("-101", "error in parseObject(prefetch). use last storage to save again.", new Object[0]);
        uh.f.a().f16525d.a(new d(cVar, str2));
        if (str != null) {
            uh.b.a("-30003", m.c("mtop fail. error msg is", str, "|", str2), new Object[0]);
        } else {
            uh.b.a("-30003", android.taobao.windvane.embed.a.c("system error. |", str2), new Object[0]);
        }
        uh.a.C0212a.a("received mtop failed. params is ", str2, ",error msg is ", str != null ? str : "system error");
        PrefetchDataCallback prefetchDataCallback = this.f9187b;
        if (prefetchDataCallback != null) {
            prefetchDataCallback.onError(ExecuteError.abilityInternalError, str);
        }
    }

    public final void b(@NonNull String str) throws Throwable {
        String str2;
        c cVar = this.f9189d;
        if (cVar.f9163a != null && uh.d.b() && !str.equals(str)) {
            uh.a.c(new Throwable[0]);
        }
        Map map = this.f9188c;
        if (map.get("startTime") instanceof Long) {
            str2 = (SystemClock.uptimeMillis() - ((Long) map.get("startTime")).longValue()) + "ms";
        } else {
            str2 = CodeInputView.EMPTY_TEXT;
        }
        String strC = !TextUtils.isEmpty(str2) ? android.taobao.windvane.embed.a.c("total cost ", str2) : CodeInputView.EMPTY_TEXT;
        String str3 = this.f9186a;
        uh.a.C0212a.a(CodeInputView.EMPTY_TEXT, "going to save storage. ", strC, " key is ", str3, " | value is ", str);
        uh.f.a().f16525d.a(new e(cVar, str, str3));
        cVar.g("got_response", str3);
        PrefetchDataCallback prefetchDataCallback = this.f9187b;
        if (prefetchDataCallback != null) {
            PrefetchDataResponse prefetchDataResponse = new PrefetchDataResponse();
            prefetchDataResponse.data = JSON.parseObject(str);
            uh.a.C0212a.a("prefetchDataCallback is ", prefetchDataResponse);
            prefetchDataCallback.onComplete(prefetchDataResponse);
        }
        AppMonitor.Alarm.commitSuccess("PrefetchX", "PrefetchX_Data");
    }
}
