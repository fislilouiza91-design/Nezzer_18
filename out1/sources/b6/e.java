package b6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface e<ExposeKey, ExposeData> {
    void a();

    void b(@NonNull Integer num, String str);

    void c(@Nullable Integer num, String str, boolean z10);

    void d(@Nullable Integer num, String str);

    void destroy();

    Map<ExposeKey, ExposeData> e();

    void f(@NonNull ExposeKey exposekey, @Nullable ExposeData exposedata, String str);

    void g(@NonNull String str);

    void h(@NonNull String str);

    void i(@NonNull Integer num, @Nullable WeakReference weakReference);

    void prepare();
}
