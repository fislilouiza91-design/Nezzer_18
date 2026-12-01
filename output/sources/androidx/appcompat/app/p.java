package androidx.appcompat.app;

import android.content.IntentFilter;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class p implements zg0.c {
    public static IntentFilter a(String str) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(str);
        return intentFilter;
    }

    @Override // zg0.c
    public void onConfigUpdate(String str, Map map) {
        wt.d.b(str, map);
    }
}
