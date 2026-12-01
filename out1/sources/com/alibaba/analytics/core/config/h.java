package com.alibaba.analytics.core.config;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends m {
    @Override // com.alibaba.analytics.core.config.m
    public final String[] a() {
        return new String[]{"ut_bussiness"};
    }

    @Override // com.alibaba.analytics.core.config.m
    public final void b(String str, HashMap map) {
        String str2;
        String str3;
        if (!map.containsKey("tpk") || (str2 = (String) map.get("tpk")) == null) {
            return;
        }
        fh.c cVar = fh.c.E;
        cVar.f13377t = str2;
        if (cVar.f13377t != null) {
            str3 = CodeInputView.EMPTY_TEXT + cVar.f13377t.hashCode();
        } else {
            str3 = null;
        }
        j.b("tpk_md5", str3);
    }
}
