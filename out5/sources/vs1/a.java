package vs1;

import android.content.SharedPreferences;
import com.twitter.sdk.android.core.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public final SharedPreferences a;

    public a(l lVar) {
        this.a = lVar.getSharedPreferences("session_store", 0);
    }
}
