package sc0;

import com.aliexpress.framework.base.h;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.Pack;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends h {
    public final d a;

    public b(@Nullable d dVar) {
        super((cb0.b) null);
        this.a = dVar;
    }

    public final void onBusinessResultImpl(@Nullable BusinessResult businessResult) {
        d dVar = this.a;
        if (dVar != null) {
            dVar.E();
        }
        if (dVar != null) {
            dVar.c(businessResult);
        }
    }

    public final void receiveShoppingCoupon(@NotNull Map<String, String> map, @Nullable Map<String, ? extends Object> map2) {
        d dVar = this.a;
        if (dVar != null) {
            dVar.a();
        }
        String[] strArr = qc0.a.i;
        rc0.c cVar = new rc0.c(strArr[0], strArr[1], strArr[2], strArr[3]);
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            cVar.putRequest((String) entry.getKey(), entry.getValue() == null ? "null" : entry.getValue().toString());
        }
        hc.f fVar = new hc.f(6251);
        fVar.l(((h) this).taskManager).k(cVar).g(this);
        HashMap map3 = (HashMap) map2;
        if (map3.size() > 0) {
            Pack pack = new Pack();
            for (Map.Entry entry2 : map3.entrySet()) {
                pack.put((String) entry2.getKey(), entry2.getValue());
            }
            fVar.i(pack);
        }
        execute(fVar.f());
    }
}
