package android.taobao.windvane.extra.uc.interfaces;

import com.uc.webview.base.annotations.Reflection;
import java.util.Map;
import k0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Reflection
public interface INetwork {
    public static final int ALINETWORK = 1;
    public static final int THIRDNETWORK = 2;
    public static final int UCNETWORK = 0;

    IRequest formatRequest(EventHandler eventHandler, String str, String str2, boolean z12, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j12, int i12, int i13);

    int getNetworkType();

    String getVersion();

    boolean requestURL(EventHandler eventHandler, String str, String str2, boolean z12, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j12, int i12, int i13);

    boolean sendRequest(IRequest iRequest, g gVar);
}
