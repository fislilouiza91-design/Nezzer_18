package o2;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Object[] f63643b;

    public a(String str, @Nullable Object[] objArr) {
        this.f63642a = str;
        this.f63643b = objArr;
    }

    @Override // o2.e
    public final String f() {
        return this.f63642a;
    }

    @Override // o2.e
    public final void h(d dVar) {
        Object[] objArr = this.f63643b;
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i12 = 0;
        while (i12 < length) {
            Object obj = objArr[i12];
            i12++;
            if (obj == null) {
                dVar.b0(i12);
            } else if (obj instanceof byte[]) {
                dVar.W(i12, (byte[]) obj);
            } else if (obj instanceof Float) {
                dVar.p(i12, ((Float) obj).floatValue());
            } else if (obj instanceof Double) {
                dVar.p(i12, ((Double) obj).doubleValue());
            } else if (obj instanceof Long) {
                dVar.T(i12, ((Long) obj).longValue());
            } else if (obj instanceof Integer) {
                dVar.T(i12, ((Integer) obj).intValue());
            } else if (obj instanceof Short) {
                dVar.T(i12, ((Short) obj).shortValue());
            } else if (obj instanceof Byte) {
                dVar.T(i12, ((Byte) obj).byteValue());
            } else if (obj instanceof String) {
                dVar.M(i12, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i12 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
                }
                dVar.T(i12, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }
}
