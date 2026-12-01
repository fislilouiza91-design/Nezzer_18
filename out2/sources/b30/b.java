package b30;

import com.alibaba.aliexpress.android.search.core.refine.f;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.aliexpress.app.optimize.startup.tasks.InitPainterExtra;
import com.aliexpress.sky.user.util.AEWVPasskey;
import java.util.HashMap;
import o61.f0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((c) this.c).c((String) this.b);
                break;
            case 1:
                InitPainterExtra.b.d((String) this.b, (HashMap) this.c);
                break;
            case 2:
                f.a((f) this.c, (JSONObject) this.b);
                break;
            default:
                f0.b((AEWVPasskey.b) this.c, (PasskeyChallengeResult.ReturnObjectBean) this.b);
                break;
        }
    }

    public /* synthetic */ b(String str, HashMap map) {
        this.a = 1;
        this.b = str;
        this.c = map;
    }
}
