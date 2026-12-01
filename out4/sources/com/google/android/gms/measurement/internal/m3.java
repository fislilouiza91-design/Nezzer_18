package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import com.taobao.analysis.v3.Constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ p3 f;

    public m3(p3 p3Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f = p3Var;
        this.a = i;
        this.b = str;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d4 d4Var = this.f.a.h;
        x4.i(d4Var);
        if (!d4Var.b) {
            this.f.r();
            return;
        }
        p3 p3Var = this.f;
        if (p3Var.c == 0) {
            f fVar = p3Var.a.g;
            if (fVar.d == null) {
                synchronized (fVar) {
                    try {
                        if (fVar.d == null) {
                            ApplicationInfo applicationInfo = fVar.a.a.getApplicationInfo();
                            String strA = ei1.j.a();
                            if (applicationInfo != null) {
                                String str = applicationInfo.processName;
                                fVar.d = Boolean.valueOf(str != null && str.equals(strA));
                            }
                            if (fVar.d == null) {
                                fVar.d = Boolean.TRUE;
                                p3 p3Var2 = fVar.a.i;
                                x4.k(p3Var2);
                                p3Var2.f.a("My process not in the list of running processes");
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (fVar.d.booleanValue()) {
                p3 p3Var3 = this.f;
                p3Var3.a.getClass();
                p3Var3.c = 'C';
            } else {
                p3 p3Var4 = this.f;
                p3Var4.a.getClass();
                p3Var4.c = 'c';
            }
        }
        p3 p3Var5 = this.f;
        if (p3Var5.d < 0) {
            p3Var5.a.g.k();
            p3Var5.d = 79000L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.a);
        p3 p3Var6 = this.f;
        char c = p3Var6.c;
        long j = p3Var6.d;
        String strO = p3.o(true, this.b, this.c, this.d, this.e);
        StringBuilder sb = new StringBuilder("2");
        sb.append(cCharAt);
        sb.append(c);
        sb.append(j);
        String strB = aq0.a0.b(sb, Constants.Symbol.COLON, strO);
        if (strB.length() > 1024) {
            strB = this.b.substring(0, 1024);
        }
        b4 b4Var = d4Var.d;
        if (b4Var != null) {
            d4 d4Var2 = b4Var.e;
            d4Var2.g();
            if (b4Var.e.k().getLong(b4Var.a, 0L) == 0) {
                b4Var.a();
            }
            if (strB == null) {
                strB = "";
            }
            SharedPreferences sharedPreferencesK = d4Var2.k();
            String str2 = b4Var.b;
            long j2 = sharedPreferencesK.getLong(str2, 0L);
            String str3 = b4Var.c;
            if (j2 <= 0) {
                SharedPreferences.Editor editorEdit = d4Var2.k().edit();
                editorEdit.putString(str3, strB);
                editorEdit.putLong(str2, 1L);
                editorEdit.apply();
                return;
            }
            s9 s9Var = d4Var2.a.l;
            x4.i(s9Var);
            long jNextLong = s9Var.o().nextLong() & Long.MAX_VALUE;
            long j3 = j2 + 1;
            long j4 = Long.MAX_VALUE / j3;
            SharedPreferences.Editor editorEdit2 = d4Var2.k().edit();
            if (jNextLong < j4) {
                editorEdit2.putString(str3, strB);
            }
            editorEdit2.putLong(str2, j3);
            editorEdit2.apply();
        }
    }
}
