package com.aliexpress.component.marketing.presenter;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cb0.b;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.Pack;
import hc.f;
import java.util.HashMap;
import java.util.Map;
import sc0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends h {
    public final d a;

    public a(@NonNull d dVar) {
        super((b) null);
        this.a = dVar;
    }

    public final void a(@NonNull String str, @NonNull String str2, @Nullable HashMap map) {
        this.a.a();
        rc0.b bVar = new rc0.b(qc0.a.c);
        bVar.putRequest("promotionId", str);
        bVar.putRequest(AsacHolder.ASAC, TextUtils.isEmpty(null) ? "1E185090WV4HBRXM8XWF4O" : null);
        if (!TextUtils.isEmpty(str2)) {
            bVar.putRequest("scene", str2);
        }
        f fVar = new f(6202);
        fVar.l(((h) this).taskManager).k(bVar).g(this);
        if (map.size() > 0) {
            Pack pack = new Pack();
            for (Map.Entry entry : map.entrySet()) {
                pack.put((String) entry.getKey(), entry.getValue());
            }
            fVar.i(pack);
        }
        execute(fVar.f());
    }

    public final void onBusinessResultImpl(BusinessResult businessResult) {
        d dVar = this.a;
        dVar.E();
        dVar.c(businessResult);
        Intent intent = new Intent();
        intent.setAction("new_user_get_coupon_broadcast_event");
        l2.a.b(com.aidc.immortal.a.a).d(intent);
    }
}
