package com.alibaba.analytics.core.config;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public final class c implements f.a {
    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        boolean z10;
        if ("sw_plugin".equalsIgnoreCase(str)) {
            try {
                z10 = Boolean.parseBoolean(str2);
            } catch (Exception e10) {
                e10.printStackTrace();
                z10 = false;
            }
            if (z10) {
                fh.c cVar = fh.c.E;
            }
        }
    }
}
