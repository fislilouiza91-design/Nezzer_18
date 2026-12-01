package sc0;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import com.aliexpress.component.marketing.presenter.MarketingReceiveCouponPresenter;
import com.aliexpress.component.marketing.service.IMarketingService;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nonnull;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements MarketingReceiveCouponPresenter.a, f.a {
    public final ConcurrentLinkedQueue a;
    public final AtomicInteger b;
    public int c;
    public final String d;
    public final WeakReference<Context> e;
    public final ArrayList f;
    public final WeakReference<IMarketingService.a> g;

    public d(@Nonnull @NotNull WeakReference weakReference, @Nullable ArrayList arrayList, @Nullable WeakReference weakReference2) {
        this.e = weakReference;
        this.f = arrayList;
        this.g = weakReference2;
        new ArrayList();
        this.a = new ConcurrentLinkedQueue();
        this.b = new AtomicInteger(0);
        this.d = "Marketing MultiPresenter";
    }

    @Override // com.aliexpress.component.marketing.presenter.MarketingReceiveCouponPresenter.a
    public final void E() {
        IMarketingService.a aVar;
        WeakReference<IMarketingService.a> weakReference = this.g;
        if (weakReference == null || (aVar = weakReference.get()) == null) {
            return;
        }
        aVar.setLoadingStatus(3);
    }

    @Override // com.aliexpress.component.marketing.presenter.MarketingReceiveCouponPresenter.a, sc0.f.a
    public final void a() {
        IMarketingService.a aVar;
        WeakReference<IMarketingService.a> weakReference = this.g;
        if (weakReference == null || (aVar = weakReference.get()) == null) {
            return;
        }
        aVar.setLoadingStatus(1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void b() throws TypeCastException {
        WeakReference<IMarketingService.a> weakReference = this.g;
        IMarketingService.a aVar = weakReference.get();
        if (aVar != null) {
            aVar.setLoadingStatus(1);
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.a;
        ArrayList arrayList = this.f;
        if (arrayList.size() <= 0) {
            IMarketingService.a aVar2 = weakReference.get();
            if (aVar2 != null) {
                aVar2.handleResult(concurrentLinkedQueue);
            }
            IMarketingService.a aVar3 = weakReference.get();
            if (aVar3 != null) {
                aVar3.setLoadingStatus(3);
                return;
            }
            return;
        }
        ArrayList<JSONObject> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            JSONObject jSONObject = (JSONObject) obj;
            Object obj2 = jSONObject != null ? jSONObject.get("couponType") : null;
            if (i.a(obj2, 1) || i.a(obj2, 2) || i.a(obj2, 5) || i.a(obj2, 6) || i.a(obj2, 7)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.size() <= 0) {
            IMarketingService.a aVar4 = weakReference.get();
            if (aVar4 != null) {
                aVar4.handleResult(concurrentLinkedQueue);
            }
            IMarketingService.a aVar5 = weakReference.get();
            if (aVar5 != null) {
                aVar5.setLoadingStatus(3);
                return;
            }
            return;
        }
        this.c = arrayList2.size();
        for (JSONObject jSONObject2 : arrayList2) {
            if (jSONObject2 != null && jSONObject2.containsKey("couponType")) {
                Object obj3 = jSONObject2.get("couponType");
                if (i.a(obj3, 2)) {
                    MarketingReceiveCouponPresenter marketingReceiveCouponPresenter = new MarketingReceiveCouponPresenter(this);
                    String strValueOf = String.valueOf(jSONObject2.get("sellerAdminId"));
                    String strValueOf2 = String.valueOf(jSONObject2.get("promotionId"));
                    Object obj4 = jSONObject2.get("sellerCouponActivityType");
                    if (obj4 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                    int iIntValue = ((Integer) obj4).intValue();
                    HashMap map = new HashMap();
                    map.put(CouponCodeRepository.EXTRA_COUPON_INFO, jSONObject2);
                    marketingReceiveCouponPresenter.a(strValueOf, map, strValueOf2, iIntValue);
                } else if (i.a(obj3, 1)) {
                    String strValueOf3 = String.valueOf(jSONObject2.get("sellerId"));
                    String strValueOf4 = String.valueOf(jSONObject2.get("productId"));
                    HashMap map2 = new HashMap();
                    map2.put(CouponCodeRepository.EXTRA_COUPON_INFO, jSONObject2);
                    new f(this, strValueOf3, strValueOf4, null, map2).a();
                } else if (i.a(obj3, 5)) {
                    String strValueOf5 = String.valueOf(jSONObject2.get("promotionId"));
                    String strValueOf6 = String.valueOf(jSONObject2.get("scene"));
                    com.aliexpress.component.marketing.presenter.a aVar6 = new com.aliexpress.component.marketing.presenter.a(this);
                    HashMap map3 = new HashMap();
                    map3.put(CouponCodeRepository.EXTRA_COUPON_INFO, jSONObject2);
                    aVar6.a(strValueOf5, strValueOf6, map3);
                } else if (i.a(obj3, 6)) {
                    IMarketingService.a aVar7 = weakReference.get();
                    if (aVar7 != null) {
                        aVar7.setLoadingStatus(1);
                    }
                    String string = jSONObject2.getString("promotionCode");
                    String str = InitSecurityBridge.BLANK_STRING;
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    String string2 = jSONObject2.getString(AsacHolder.ASAC);
                    if (string2 == null) {
                        string2 = InitSecurityBridge.BLANK_STRING;
                    }
                    String string3 = jSONObject2.getString("assignChannel");
                    if (string3 != null) {
                        str = string3;
                    }
                    a aVar8 = new a(this);
                    HashMap map4 = new HashMap();
                    map4.put(CouponCodeRepository.EXTRA_COUPON_INFO, jSONObject2);
                    aVar8.b(string, string2, str, map4);
                } else if (i.a(obj3, 7)) {
                    IMarketingService.a aVar9 = weakReference.get();
                    if (aVar9 != null) {
                        aVar9.setLoadingStatus(1);
                    }
                    b bVar = new b(this);
                    HashMap map5 = new HashMap();
                    if (jSONObject2.containsKey("promotionCode")) {
                        map5.put("shoppingCouponPromotionCode", String.valueOf(jSONObject2.get("promotionCode")));
                    }
                    HashMap map6 = new HashMap();
                    map6.put(CouponCodeRepository.EXTRA_COUPON_INFO, jSONObject2);
                    bVar.receiveShoppingCoupon(map5, map6);
                }
            }
        }
    }

    public final void c(@Nullable BusinessResult businessResult) {
        BaseInitApplication baseInitApplication;
        BaseInitApplication baseInitApplication2;
        BaseInitApplication baseInitApplication3;
        BaseInitApplication baseInitApplication4;
        int iAddAndGet = this.b.addAndGet(1);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.a;
        String str = this.d;
        if (businessResult != null) {
            int i = businessResult.id;
            if (i != 6202) {
                if (i != 6204) {
                    if (i == 6209) {
                        if (businessResult.isSuccessful()) {
                            try {
                                Object data = businessResult.getData();
                                if (data instanceof PromotionBaseResult) {
                                    if (!((PromotionBaseResult) data).resultFlag && (baseInitApplication = com.aidc.immortal.a.a) != null) {
                                        ToastUtil.b(baseInitApplication, 1, ((PromotionBaseResult) data).resultMSG);
                                    }
                                    concurrentLinkedQueue.add(data);
                                    Object obj = businessResult.get(CouponCodeRepository.EXTRA_COUPON_INFO);
                                    if (obj == null) {
                                        throw new TypeCastException("null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                                    }
                                    ((JSONObject) obj).put("requestResult", data);
                                }
                            } catch (Exception unused) {
                                l.c(str, "on handle result", new Object[0]);
                            }
                        }
                        if (!businessResult.isSuccessful() && (baseInitApplication2 = com.aidc.immortal.a.a) != null) {
                            ToastUtil.b(baseInitApplication2, 1, businessResult.getException().getMessage());
                        }
                    } else if (i == 6251) {
                        if (businessResult.isSuccessful()) {
                            try {
                                Object data2 = businessResult.getData();
                                if (data2 instanceof PromotionBaseResult) {
                                    if (!((PromotionBaseResult) data2).resultFlag && (baseInitApplication3 = com.aidc.immortal.a.a) != null) {
                                        ToastUtil.b(baseInitApplication3, 1, ((PromotionBaseResult) data2).resultMSG);
                                    }
                                    concurrentLinkedQueue.add(data2);
                                    Object obj2 = businessResult.get(CouponCodeRepository.EXTRA_COUPON_INFO);
                                    if (obj2 == null) {
                                        throw new TypeCastException("null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                                    }
                                    ((JSONObject) obj2).put("requestResult", data2);
                                }
                            } catch (Exception unused2) {
                                l.c(str, "on handle result", new Object[0]);
                            }
                        }
                        if (!businessResult.isSuccessful() && (baseInitApplication4 = com.aidc.immortal.a.a) != null) {
                            ToastUtil.b(baseInitApplication4, 1, businessResult.getException().getMessage());
                        }
                    }
                } else if (businessResult.isSuccessful()) {
                    try {
                        Object data3 = businessResult.getData();
                        if (data3 instanceof PromotionBaseResult) {
                            concurrentLinkedQueue.add(data3);
                            Object obj3 = businessResult.get(CouponCodeRepository.EXTRA_COUPON_INFO);
                            if (obj3 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                            }
                            ((JSONObject) obj3).put("requestResult", data3);
                        }
                    } catch (Exception e) {
                        l.b(str, "on handle result", e, new Object[0]);
                    }
                }
            } else if (businessResult.isSuccessful()) {
                try {
                    Object data4 = businessResult.getData();
                    if (data4 instanceof PromotionBaseResult) {
                        concurrentLinkedQueue.add(data4);
                        Object obj4 = businessResult.get(CouponCodeRepository.EXTRA_COUPON_INFO);
                        if (obj4 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                        }
                        ((JSONObject) obj4).put("requestResult", data4);
                    }
                } catch (Exception e2) {
                    l.b(str, "on handle result", e2, new Object[0]);
                }
            }
        }
        if (iAddAndGet >= this.c) {
            try {
                IMarketingService.a aVar = this.g.get();
                if (aVar != null) {
                    aVar.handleResult(concurrentLinkedQueue);
                }
            } catch (Exception e3) {
                l.b(str, "onHandleResult", e3, new Object[0]);
            }
        }
    }

    @Override // com.aliexpress.component.marketing.presenter.MarketingReceiveCouponPresenter.a
    public final void handleResult(@Nullable BusinessResult businessResult) {
        c(businessResult);
    }

    @Override // sc0.f.a
    public final void m(@Nullable String str) {
        Context context;
        WeakReference<Context> weakReference = this.e;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return;
        }
        ToastUtil.b(context, 0, str);
    }

    @Override // sc0.f.a
    public final void n() {
        IMarketingService.a aVar;
        WeakReference<IMarketingService.a> weakReference = this.g;
        if (weakReference == null || (aVar = weakReference.get()) == null) {
            return;
        }
        aVar.setLoadingStatus(1);
    }

    @Override // sc0.f.a
    public final void q() {
        IMarketingService.a aVar;
        WeakReference<IMarketingService.a> weakReference = this.g;
        if (weakReference == null || (aVar = weakReference.get()) == null) {
            return;
        }
        aVar.setLoadingStatus(3);
    }

    @Override // sc0.f.a
    public final void v(boolean z, @Nullable String str, @Nullable BusinessResult businessResult) {
        c(businessResult);
    }
}
