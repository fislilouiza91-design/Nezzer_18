package as;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface e {
    String getMethod();

    Map<String, String> getRequestHeaders();

    Uri getUrl();

    boolean isForMainFrame();
}
