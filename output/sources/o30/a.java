package o30;

import com.aliexpress.android.globalhouyi.utils.Monitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public interface a {
    void a();

    boolean b();

    void clearKeyCodeMap(String str);

    String getCurActivityInfo();

    String getCurActivityKeyCode();

    String getCurFragmentName();

    String getCurKeyCode();

    String getCurUri();

    String getPreFragmentName(String str);

    boolean isCurActivityMainProcess();

    boolean isPreActivityFinishing();

    void updateCurPageInfo(String str, String str2, String str3, String str4, String str5, boolean z12);

    void updateIsCurActivityMainProcess(boolean z12);

    void updateIsPreActivityFinishing(boolean z12);
}
