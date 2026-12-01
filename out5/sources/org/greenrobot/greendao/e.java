package org.greenrobot.greendao;

import nz1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public final int a;
    public final Class<?> b;
    public final String c;
    public final boolean d;
    public final String e;

    public e(int i, Class<?> cls, String str, boolean z, String str2) {
        this.a = i;
        this.b = cls;
        this.c = str;
        this.d = z;
        this.e = str2;
    }

    public final i.b a(Object obj) {
        return new i.b(this, "=?", obj);
    }

    public final i.b b(Long l) {
        return new i.b(this, ">=?", l);
    }

    public final i.b c(Object... objArr) {
        StringBuilder sb = new StringBuilder(" IN (");
        int length = objArr.length;
        int i = mz1.d.a;
        for (int i2 = 0; i2 < length; i2++) {
            if (i2 < length - 1) {
                sb.append("?,");
            } else {
                sb.append('?');
            }
        }
        sb.append(')');
        return new i.b(this, sb.toString(), objArr);
    }

    public final i.b d(Long l) {
        return new i.b(this, "<=?", l);
    }

    public final i.b e(Object obj) {
        return new i.b(this, "<>?", obj);
    }
}
