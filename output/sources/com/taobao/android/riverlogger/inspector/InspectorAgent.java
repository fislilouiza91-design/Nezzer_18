package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface InspectorAgent {
    void connectionChanged(boolean z12);

    Map<String, InspectorCommandHandler> getCommands();

    void sessionClosed(@NonNull String str);

    void sessionOpened(@NonNull String str);
}
