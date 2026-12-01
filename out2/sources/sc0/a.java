package sc0;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.marketing.presenter.MarketingReceiveCouponPresenter;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.Pack;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends h {
    public boolean a;
    public final MarketingReceiveCouponPresenter.a b;

    public a(@NotNull MarketingReceiveCouponPresenter.a aVar) {
        super((cb0.b) null);
        this.b = aVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void a(@Nullable String str, @Nullable HashMap map) throws TypeCastException {
        this.b.a();
        rc0.a aVar = new rc0.a(qc0.a.f);
        try {
            JSONObject object = JSON.parseObject(str);
            for (String str2 : object.keySet()) {
                String string = object.getString(str2);
                if (!TextUtils.isEmpty(string)) {
                    aVar.putRequest(str2, string);
                }
            }
        } catch (Exception unused) {
        }
        hc.f fVar = new hc.f(6209);
        fVar.l(((h) this).taskManager).k(aVar).g(this);
        if (!map.isEmpty()) {
            Pack pack = new Pack();
            for (Object obj : map.entrySet()) {
                if (obj == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map.Entry<*, *>");
                }
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getKey() instanceof String) {
                    Object key = entry.getKey();
                    if (key == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                    }
                    String str3 = (String) key;
                    if (entry.getValue() != null) {
                        pack.put(str3, entry.getValue());
                    }
                }
            }
            fVar.i(pack);
        }
        execute(fVar.f());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void b(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable HashMap map) throws TypeCastException {
        this.b.a();
        String[] strArr = qc0.a.d;
        rc0.a aVar = new rc0.a(strArr[0], strArr[1], strArr[2], strArr[3]);
        aVar.putRequest("promotionCode", str);
        aVar.putRequest(AsacHolder.ASAC, str2);
        aVar.putRequest("assignChannel", str3);
        try {
            aVar.putRequest("shipTo", tg0.e.q().g());
        } catch (Exception e) {
            l.a("Marketing", "on get promotion by code", new Object[]{e});
        }
        hc.f fVar = new hc.f(6209);
        fVar.l(((h) this).taskManager).k(aVar).g(this);
        if (map.size() > 0) {
            Pack pack = new Pack();
            for (Object obj : map.entrySet()) {
                if (obj == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map.Entry<*, *>");
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                if (key == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
                String str4 = (String) key;
                Object value = entry.getValue();
                if (value == null) {
                    i.m();
                    throw null;
                }
                pack.put(str4, value);
            }
            fVar.i(pack);
        }
        execute(fVar.f());
    }

    public final void c(@Nullable String str, @Nullable String str2, @Nullable HashMap map) {
        this.a = true;
        this.b.a();
        rc0.a aVar = new rc0.a(qc0.a.e);
        if (!TextUtils.isEmpty(str)) {
            aVar.putRequest("promotionCode", str);
        }
        if (!TextUtils.isEmpty(DialogData.ActionBtn.ACTION_URL)) {
            aVar.putRequest("assignChannel", DialogData.ActionBtn.ACTION_URL);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "1E185090WV4HBRXM8XWF4O";
        }
        aVar.putRequest(AsacHolder.ASAC, str2);
        try {
            aVar.putRequest("shipTo", tg0.e.q().g());
        } catch (Exception e) {
            l.a("Marketing", "on get promotion by code", new Object[]{e});
        }
        hc.f fVar = new hc.f(6210);
        fVar.l(((h) this).taskManager).k(aVar).g(this);
        if (!map.isEmpty()) {
            Pack pack = new Pack();
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                Object value = entry.getValue();
                if (str3 != null && value != null) {
                    pack.put(str3, value);
                }
            }
            fVar.i(pack);
        }
        execute(fVar.f());
    }

    public final void onBusinessResultImpl(@NotNull BusinessResult businessResult) {
        i.g(businessResult, "result");
        MarketingReceiveCouponPresenter.a aVar = this.b;
        aVar.E();
        aVar.handleResult(businessResult);
        if (this.a) {
            l2.a.b(com.aidc.immortal.a.a).d(android.taobao.windvane.jsbridge.api.c.b("new_user_get_coupon_broadcast_event"));
        }
    }
}
