package a4;

import anetwork.channel.aidl.DefaultFinishEvent;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface a {
    void onDataReceiveSize(int i10, int i11, a3.a aVar);

    void onFinish(DefaultFinishEvent defaultFinishEvent);

    void onResponseCode(int i10, Map<String, List<String>> map);
}
