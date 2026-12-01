package androidx.core.content;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: androidx.core.content.a$a, reason: collision with other inner class name */
    @RequiresApi(16)
    public static class C0014a {
        @DoNotInline
        public static Cursor a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            return contentResolver.query(uri, strArr, str, strArr2, str2, cancellationSignal);
        }
    }

    @Nullable
    public static Cursor a(@NonNull ContentResolver contentResolver, @NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2, @Nullable androidx.core.os.h hVar) throws Exception {
        CancellationSignal cancellationSignal;
        if (hVar != null) {
            try {
                synchronized (hVar) {
                    try {
                        if (hVar.f1850c == null) {
                            CancellationSignal cancellationSignalB = androidx.core.os.h.a.b();
                            hVar.f1850c = cancellationSignalB;
                            if (hVar.f1848a) {
                                androidx.core.os.h.a.a(cancellationSignalB);
                            }
                        }
                        cancellationSignal = hVar.f1850c;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception e10) {
                if (e10 instanceof OperationCanceledException) {
                    throw new androidx.core.os.OperationCanceledException();
                }
                throw e10;
            }
        } else {
            cancellationSignal = null;
        }
        return C0014a.a(contentResolver, uri, strArr, str, strArr2, str2, cancellationSignal);
    }
}
