package r0;

import android.taobao.windvane.WindvaneException;
import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b {
    u0.b getGlobalConfig();

    void requestFullConfigNextTime();

    boolean saveLocalConfig(u0.b bVar);

    void updateGlobalConfig(boolean z12, ValueCallback<u0.b> valueCallback, ValueCallback<WindvaneException> valueCallback2, String str, String str2);
}
