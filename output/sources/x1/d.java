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
    public final c f72626a;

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
            this.f72626a = new a(uri, clipDescription, uri2);
        } else {
            this.f72626a = new b(uri, clipDescription, uri2);
        }
    }

    @RequiresApi(25)
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final InputContentInfo f72627a;

        public a(@NonNull Object obj) {
            this.f72627a = (InputContentInfo) obj;
        }

        @Override // x1.d.c
        @NonNull
        public final Object a() {
            return this.f72627a;
        }

        @Override // x1.d.c
        @NonNull
        public final Uri b() {
            return this.f72627a.getContentUri();
        }

        @Override // x1.d.c
        public final void c() {
            this.f72627a.requestPermission();
        }

        @Override // x1.d.c
        @Nullable
        public final Uri d() {
            return this.f72627a.getLinkUri();
        }

        @Override // x1.d.c
        @NonNull
        public final ClipDescription getDescription() {
            return this.f72627a.getDescription();
        }

        public a(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f72627a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    public d(@NonNull a aVar) {
        this.f72626a = aVar;
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Uri f72628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final ClipDescription f72629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Uri f72630c;

        public b(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f72628a = uri;
            this.f72629b = clipDescription;
            this.f72630c = uri2;
        }

        @Override // x1.d.c
        @Nullable
        public final Object a() {
            return null;
        }

        @Override // x1.d.c
        @NonNull
        public final Uri b() {
            return this.f72628a;
        }

        @Override // x1.d.c
        @Nullable
        public final Uri d() {
            return this.f72630c;
        }

        @Override // x1.d.c
        @NonNull
        public final ClipDescription getDescription() {
            return this.f72629b;
        }

        @Override // x1.d.c
        public final void c() {
        }
    }
}
