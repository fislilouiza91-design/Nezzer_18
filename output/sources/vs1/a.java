package vs1;

import android.content.SharedPreferences;
import com.twitter.sdk.android.core.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f71714a;

    public a(l lVar) {
        this.f71714a = lVar.getSharedPreferences("session_store", 0);
    }
}
