package wh;

import android.text.TextUtils;
import com.alibaba.android.prefetchx.core.jsmodule.d;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.orange.OConfigListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements OConfigListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f16819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b.C0224b f16820b;

    public c(b.C0224b c0224b, d.a aVar) {
        this.f16820b = c0224b;
        this.f16819a = aVar;
    }

    public final void onConfigUpdate(String str, Map<String, String> map) throws Throwable {
        if ("prefetchx_jsmodule_content".equals(str)) {
            boolean zEquals = "true".equals(map.get("fromCache"));
            String strC = b.c("prefetchx_jsmodule_content", "configV2", CodeInputView.EMPTY_TEXT);
            String strC2 = b.c("prefetchx_jsmodule_content", "version", CodeInputView.EMPTY_TEXT);
            synchronized (this) {
                try {
                    if (!TextUtils.equals(this.f16820b.f16818a, strC2)) {
                        this.f16819a.a(strC, strC2, zEquals);
                        this.f16820b.f16818a = strC2;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
