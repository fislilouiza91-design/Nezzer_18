package com.alibaba.android.prefetchx.core.data;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f9160b;

    public class a extends hj.a {
        public a() {
        }

        @Override // hj.a
        public final void a(vh.g gVar) throws Throwable {
            String str;
            b bVar = b.this;
            try {
                byte[] bArr = gVar.f16689b;
                String str2 = bVar.f9159a;
                if (bArr == null) {
                    uh.a.C0212a.a("mtop config from network (", str2, ") is null. No http response,  statusCode:" + gVar.f16688a + " errorCode:" + gVar.f16690c + " errorMsg:" + gVar.f16691d);
                    return;
                }
                String str3 = null;
                if (TextUtils.isEmpty(null)) {
                    str3 = new String(gVar.f16689b, "utf-8");
                }
                if (str3 == null) {
                    str = "null";
                } else {
                    str = str3.length() + " length";
                }
                uh.a.C0212a.a("mtop config from network (", str2, ") is ", str);
                bVar.f9160b.h(str3);
            } catch (Throwable th2) {
                uh.a.c(th2);
            }
        }
    }

    public b(c cVar, String str) {
        this.f9160b = cVar;
        this.f9159a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uh.f.a().f16523b.d(this.f9159a, new a());
    }
}
