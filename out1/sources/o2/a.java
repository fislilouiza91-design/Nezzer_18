package o2;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Object[] f14957b;

    public a(String str, @Nullable Object[] objArr) {
        this.f14956a = str;
        this.f14957b = objArr;
    }

    @Override // o2.e
    public final String f() {
        return this.f14956a;
    }

    @Override // o2.e
    public final void h(d dVar) {
        Object[] objArr = this.f14957b;
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i10 = 0;
        while (i10 < length) {
            Object obj = objArr[i10];
            i10++;
            if (obj == null) {
                dVar.b0(i10);
            } else if (obj instanceof byte[]) {
                dVar.W(i10, (byte[]) obj);
            } else if (obj instanceof Float) {
                dVar.p(i10, ((Float) obj).floatValue());
            } else if (obj instanceof Double) {
                dVar.p(i10, ((Double) obj).doubleValue());
            } else if (obj instanceof Long) {
                dVar.T(i10, ((Long) obj).longValue());
            } else if (obj instanceof Integer) {
                dVar.T(i10, ((Integer) obj).intValue());
            } else if (obj instanceof Short) {
                dVar.T(i10, ((Short) obj).shortValue());
            } else if (obj instanceof Byte) {
                dVar.T(i10, ((Byte) obj).byteValue());
            } else if (obj instanceof String) {
                dVar.M(i10, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
                }
                dVar.T(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }
}
