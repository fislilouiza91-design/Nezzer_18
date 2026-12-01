package qk;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    public static void a(String str, String str2) {
        AppMonitor.Alarm.commitFail("resourcePatch", str, CodeInputView.EMPTY_TEXT, String.valueOf(100), str2);
    }
}
