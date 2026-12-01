package x1;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f16849a;

    public interface c {
        @Nullable
        Object a();

        @NonNull
        Uri b();

        void c();

        @Nullable
        Uri d();

        @NonNull
        ClipDescription getDescription();
    }

    public d(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f16849a = new a(uri, clipDescription, uri2);
        } else {
            this.f16849a = new b(uri, clipDescription, uri2);
        }
    }

    @RequiresApi(25)
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final InputContentInfo f16850a;

        public a(@NonNull Object obj) {
            this.f16850a = (InputContentInfo) obj;
        }

        @Override // x1.d.c
        @NonNull
        public final Object a() {
            return this.f16850a;
        }

        @Override // x1.d.c
        @NonNull
        public final Uri b() {
            return this.f16850a.getContentUri();
        }

        @Override // x1.d.c
        public final void c() {
            this.f16850a.requestPermission();
        }

        @Override // x1.d.c
        @Nullable
        public final Uri d() {
            return this.f16850a.getLinkUri();
        }

        @Override // x1.d.c
        @NonNull
        public final ClipDescription getDescription() {
            return this.f16850a.getDescription();
        }

        public a(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f16850a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    public d(@NonNull a aVar) {
        this.f16849a = aVar;
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Uri f16851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final ClipDescription f16852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Uri f16853c;

        public b(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f16851a = uri;
            this.f16852b = clipDescription;
            this.f16853c = uri2;
        }

        @Override // x1.d.c
        @Nullable
        public final Object a() {
            return null;
        }

        @Override // x1.d.c
        @NonNull
        public final Uri b() {
            return this.f16851a;
        }

        @Override // x1.d.c
        @Nullable
        public final Uri d() {
            return this.f16853c;
        }

        @Override // x1.d.c
        @NonNull
        public final ClipDescription getDescription() {
            return this.f16852b;
        }

        @Override // x1.d.c
        public final void c() {
        }
    }
}
