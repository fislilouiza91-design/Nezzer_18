package c30;

import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {
    void onJumpPagePause(String str);

    void onJumpPageResume(String str);

    void startJump(BaseConfigItem baseConfigItem, Event event, String str, int i12);

    void updateJumpInfo(String str, String str2, String str3);
}
