package androidx.core.view;

import android.content.Context;
import android.view.GestureDetector;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1965a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final GestureDetector f1966a;

        public a(Context context, GestureDetector.OnGestureListener onGestureListener) {
            this.f1966a = new GestureDetector(context, onGestureListener, null);
        }
    }

    public n(@NonNull Context context, @NonNull GestureDetector.OnGestureListener onGestureListener) {
        this.f1965a = new a(context, onGestureListener);
    }
}
