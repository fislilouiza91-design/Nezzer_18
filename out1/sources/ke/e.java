package ke;

import android.app.Activity;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface e {
    void generateNewPageId();

    Activity getHostActivity();

    Map<String, String> getKvMap();

    String getPage();

    String getPageId();

    boolean needTrack();

    void setPage(String str);

    boolean skipViewPagerTrack();
}
