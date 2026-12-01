package org.greenrobot.greendao;

import nz1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<?> f65055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65058e;

    public e(int i12, Class<?> cls, String str, boolean z12, String str2) {
        this.f65054a = i12;
        this.f65055b = cls;
        this.f65056c = str;
        this.f65057d = z12;
        this.f65058e = str2;
    }

    public final i.b a(Object obj) {
        return new i.b(this, "=?", obj);
    }

    public final i.b b(Long l12) {
        return new i.b(this, ">=?", l12);
    }

    public final i.b c(Object... objArr) {
        StringBuilder sb2 = new StringBuilder(" IN (");
        int length = objArr.length;
        int i12 = mz1.d.f62575a;
        for (int i13 = 0; i13 < length; i13++) {
            if (i13 < length - 1) {
                sb2.append("?,");
            } else {
                sb2.append('?');
            }
        }
        sb2.append(')');
        return new i.b(this, sb2.toString(), objArr);
    }

    public final i.b d(Long l12) {
        return new i.b(this, "<=?", l12);
    }

    public final i.b e(Object obj) {
        return new i.b(this, "<>?", obj);
    }
}
