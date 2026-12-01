package androidx.fragment.app;

import android.os.Handler;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.PrintWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class y<E> extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final FragmentActivity f2720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FragmentActivity f2721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Handler f2722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i0 f2723d;

    public y(@NonNull FragmentActivity fragmentActivity) {
        Handler handler = new Handler();
        this.f2723d = new i0();
        this.f2720a = fragmentActivity;
        this.f2721b = fragmentActivity;
        this.f2722c = handler;
    }

    public abstract void d(@NonNull PrintWriter printWriter, @Nullable String[] strArr);

    @Nullable
    public abstract FragmentActivity e();

    @NonNull
    public abstract LayoutInflater f();

    public abstract boolean g(@NonNull String str);

    public abstract void h();
}
