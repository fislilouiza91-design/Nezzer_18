package rh;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f67434c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f67435a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<a> f67436b = new CopyOnWriteArrayList<>();

    public interface a {
        boolean a();
    }
}
