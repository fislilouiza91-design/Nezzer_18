package u3;

import android.text.TextUtils;
import aq0.a0;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f16381a = new AtomicInteger();

    public static String a(String str) {
        AtomicInteger atomicInteger = f16381a;
        if (atomicInteger.get() == Integer.MAX_VALUE) {
            atomicInteger.set(0);
        }
        if (!TextUtils.isEmpty(str)) {
            return q.b(str, ".AWCN", String.valueOf(atomicInteger.incrementAndGet()));
        }
        String strValueOf = String.valueOf(atomicInteger.incrementAndGet());
        return a0.b(new StringBuilder(strValueOf.length() + 4), "AWCN", strValueOf);
    }
}
