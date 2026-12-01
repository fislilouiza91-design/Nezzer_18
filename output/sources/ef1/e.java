package ef1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import aq0.a0;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f52176e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f52177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b<T> f52178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile byte[] f52180d;

    public interface b<T> {
        void a(@NonNull byte[] bArr, @NonNull T t7, @NonNull MessageDigest messageDigest);
    }

    public e(@NonNull String str, @Nullable T t7, @NonNull b<T> bVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f52179c = str;
        this.f52177a = t7;
        this.f52178b = bVar;
    }

    @NonNull
    public static e a(@NonNull Object obj, @NonNull String str) {
        return new e(str, obj, f52176e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f52179c.equals(((e) obj).f52179c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f52179c.hashCode();
    }

    public final String toString() {
        return a0.b(new StringBuilder("Option{key='"), this.f52179c, "'}");
    }

    public class a implements b<Object> {
        @Override // ef1.e.b
        public final void a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }
}
