package sh;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import rh.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public rh.a f15824a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k4.b f15825a;

        @Nullable
        public final View a(String str, Object... objArr) {
            if (objArr == null || objArr.length <= 0) {
                return null;
            }
            Object obj = objArr[0];
            if (obj instanceof View) {
                return this.f15825a.a((View) obj, str);
            }
            return null;
        }
    }

    public static class b implements h.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k4.f f15826a;

        @Override // rh.h.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull h.a aVar, @NonNull Map map) {
            this.f15826a.a(view, str, obj, aVar, map);
        }
    }
}
