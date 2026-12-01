package a3;

import java.util.Arrays;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeSet<a3.a> f58a = new TreeSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a3.a f59b = new a3.a(null, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Random f60c = new Random();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f61d = 0;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f62a = new b();
    }

    public final synchronized a3.a a(int i12) {
        try {
            if (i12 >= 524288) {
                return new a3.a(null, i12);
            }
            a3.a aVar = this.f59b;
            aVar.f56b = i12;
            a3.a aVarCeiling = this.f58a.ceiling(aVar);
            if (aVarCeiling == null) {
                aVarCeiling = new a3.a(null, i12);
            } else {
                Arrays.fill(aVarCeiling.f55a, (byte) 0);
                aVarCeiling.f57c = 0;
                this.f58a.remove(aVarCeiling);
                this.f61d -= (long) aVarCeiling.f56b;
            }
            return aVarCeiling;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
