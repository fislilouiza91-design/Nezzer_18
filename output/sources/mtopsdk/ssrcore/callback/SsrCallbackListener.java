package mtopsdk.ssrcore.callback;

import com.taobao.mtop.SsrRequest;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.common.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface SsrCallbackListener extends b {
    void onFinish(SsrFinishEvent ssrFinishEvent);

    void onReceiveData(SsrRequest ssrRequest, byte[] bArr);

    void onResponse(SsrRequest ssrRequest, int i12, Map<String, List<String>> map);
}
