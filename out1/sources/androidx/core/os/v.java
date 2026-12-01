package androidx.core.os;

import android.os.Message;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f1861a = true;

    @RequiresApi(22)
    public static class a {
        @DoNotInline
        public static boolean a(Message message) {
            return message.isAsynchronous();
        }

        @DoNotInline
        public static void b(Message message, boolean z10) {
            message.setAsynchronous(z10);
        }
    }
}
