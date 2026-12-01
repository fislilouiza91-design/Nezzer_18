package com.huawei.hms.base.log;

import android.content.Context;
import android.util.Log;
import androidx.core.app.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f46892b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46891a = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f46893c = new e();

    public void a(Context context, int i12, String str) {
        this.f46891a = i12;
        this.f46892b = str;
        this.f46893c.a(context, "HMSCore");
    }

    public void b(int i12, String str, String str2, Throwable th2) {
        if (a(i12)) {
            c cVarA = a(i12, str, str2, th2);
            String str3 = cVarA.c() + cVarA.a();
            b bVar = this.f46893c;
            StringBuilder sbB = q.b(str2, '\n');
            sbB.append(Log.getStackTraceString(th2));
            bVar.a(str3, i12, str, sbB.toString());
        }
    }

    public b a() {
        return this.f46893c;
    }

    public void a(b bVar) {
        this.f46893c = bVar;
    }

    public boolean a(int i12) {
        return i12 >= this.f46891a;
    }

    public void a(int i12, String str, String str2) {
        if (a(i12)) {
            c cVarA = a(i12, str, str2, null);
            this.f46893c.a(cVarA.c() + cVarA.a(), i12, str, str2);
        }
    }

    public void a(String str, String str2) {
        c cVarA = a(4, str, str2, null);
        this.f46893c.a(cVarA.c() + '\n' + cVarA.a(), 4, str, str2);
    }

    public final c a(int i12, String str, String str2, Throwable th2) {
        c cVar = new c(8, this.f46892b, i12, str);
        cVar.a(str2);
        cVar.a(th2);
        return cVar;
    }
}
