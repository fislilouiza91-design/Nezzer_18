package com.alibaba.android.prefetchx.core.data;

import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f9158a;

    public a(c cVar) {
        this.f9158a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String streamByUrl;
        String str;
        this.f9158a.f9167e.getClass();
        uh.a.C0212a.a("going to create data prefetch mapping. delayed ", Integer.valueOf(wh.b.b("data_init_mtop_config_delay", 10.0d).intValue() * 1000), " ms to start.");
        c cVar = this.f9158a;
        cVar.f9167e.getClass();
        String strC = wh.b.c("prefetchx_config", "data_json_mapping_url", "https://h5.m.taobao.com/app/prefetchmap/prefetch.js");
        String str2 = TextUtils.isEmpty(strC) ? "https://h5.m.taobao.com/app/prefetchmap/prefetch.js" : strC;
        cVar.f9167e.getClass();
        int iIntValue = wh.b.b("data_json_mapping_maxage", 300.0d).intValue();
        synchronized (c.class) {
            try {
                if (SystemClock.elapsedRealtime() - cVar.f9169g >= iIntValue * 1000 || cVar.f9168f == null) {
                    uh.f.a().f16522a.getClass();
                    try {
                        streamByUrl = v0.c.getStreamByUrl(str2);
                    } catch (Throwable unused) {
                        streamByUrl = CodeInputView.EMPTY_TEXT;
                    }
                    if (streamByUrl == null) {
                        str = "null";
                    } else {
                        str = streamByUrl.length() + " length";
                    }
                    uh.a.C0212a.a("mtop config from ZCache (", str2, ") is ", str);
                    if (TextUtils.isEmpty(streamByUrl)) {
                        if (cVar.f9168f != null) {
                            return;
                        } else {
                            uh.f.a().f16525d.a(new b(cVar, str2));
                        }
                    }
                    if (TextUtils.isEmpty(streamByUrl)) {
                        uh.b.a("-30006", android.taobao.windvane.embed.a.c("package cache get error by data_prefetch=true at ", str2), new Object[0]);
                    } else {
                        cVar.h(streamByUrl);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
