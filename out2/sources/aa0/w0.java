package aa0;

import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.app.init.tasks.InitUserGrowthLifeCycleListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class w0 implements d61.f.a, zg0.c, ym.b {
    public final /* synthetic */ int a;

    public /* synthetic */ w0(int i) {
        this.a = i;
    }

    public static String a(kotlin.jvm.internal.m mVar, Class cls, StringBuilder sb) {
        sb.append(mVar.getOrCreateKotlinClass(cls));
        return sb.toString();
    }

    @Override // ym.b
    public EventStatus U(xm.a aVar) {
        return y8.a.a(aVar);
    }

    public void onConfigUpdate(String str, Map map) {
        bc0.o.a(str, map);
    }

    public Object run(d61.f.b bVar) {
        d61.f.e eVar = (d61.f.e) bVar;
        switch (this.a) {
            case 0:
                return x0.a(eVar);
            default:
                return InitUserGrowthLifeCycleListener.b.b(eVar);
        }
    }
}
