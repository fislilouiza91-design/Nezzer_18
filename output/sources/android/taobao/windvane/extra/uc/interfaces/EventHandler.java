package android.taobao.windvane.extra.uc.interfaces;

import com.uc.webview.base.annotations.Reflection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Reflection
public interface EventHandler {
    void data(byte[] bArr, int i12);

    void endData();

    void error(int i12, String str);

    int getResourceType();

    void headers(Object obj);

    void headers(Map<String, List<String>> map);

    boolean isSynchronous();

    void setRequest(IRequest iRequest);

    void setResourceType(int i12);

    void status(int i12, int i13, int i14, String str);
}
