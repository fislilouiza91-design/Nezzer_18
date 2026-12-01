package a3;

import java.util.Arrays;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeSet<a3.a> f17a = new TreeSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a3.a f18b = new a3.a(null, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Random f19c = new Random();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f20d = 0;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21a = new b();
    }

    public final synchronized a3.a a(int i10) {
        try {
            if (i10 >= 524288) {
                return new a3.a(null, i10);
            }
            a3.a aVar = this.f18b;
            aVar.f15b = i10;
            a3.a aVarCeiling = this.f17a.ceiling(aVar);
            if (aVarCeiling == null) {
                aVarCeiling = new a3.a(null, i10);
            } else {
                Arrays.fill(aVarCeiling.f14a, (byte) 0);
                aVarCeiling.f16c = 0;
                this.f17a.remove(aVarCeiling);
                this.f20d -= (long) aVarCeiling.f15b;
            }
            return aVarCeiling;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
