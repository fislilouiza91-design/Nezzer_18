package androidx.core.util;

import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(19)
public final class b {
    @DoNotInline
    public static boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    @DoNotInline
    public static int b(Object... objArr) {
        return Objects.hash(objArr);
    }
}
