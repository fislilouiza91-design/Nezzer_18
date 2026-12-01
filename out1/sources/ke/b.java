package ke;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String strC = c.c();
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        HashMap<String, String> mapE = c.e(strC);
        if (mapE.containsKey("isOpen")) {
            c.f14419f = mapE.get("isOpen");
        }
        c.f14418e = new ConcurrentHashMap<>();
    }
}
