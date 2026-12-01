package kotlinx.coroutines.future;

import java.util.concurrent.CompletionException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ boolean a(Throwable th) {
        return th instanceof CompletionException;
    }
}
