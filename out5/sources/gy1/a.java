package gy1;

import android.text.TextUtils;
import com.taobao.mtop.IssrService;
import com.taobao.mtop.SsrRequest;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class a implements IssrService {
    public ConcurrentHashMap<String, f> a;

    @Override // com.taobao.mtop.IssrService
    public boolean cancel(SsrRequest ssrRequest) {
        f fVarRemove;
        if (ssrRequest != null && !TextUtils.isEmpty(ssrRequest.url) && (fVarRemove = this.a.remove(ssrRequest.url)) != null && !fVarRemove.i) {
            fVarRemove.a();
        }
        return false;
    }
}
