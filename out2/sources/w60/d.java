package w60;

import androidx.credentials.d1;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.usecase.wish.WishUseCase$1;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$toggleWishState$1;
import com.aliexpress.common.apibase.exception.AeNeedLoginException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.module.wish.service.IWishService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.a<IWishService> a;

    public d(int i) {
        WishUseCase$1 wishUseCase$1 = new kv1.a<IWishService>() { // from class: com.aliexpress.android.moduleaidetail.usecase.wish.WishUseCase$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final IWishService m771invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-160992254") ? (IWishService) iSurgeon.surgeon$dispatch("-160992254", new Object[]{this}) : c.getServiceInstance(IWishService.class);
            }
        };
        i.f(wishUseCase$1, "wishServiceProvider");
        this.a = wishUseCase$1;
    }

    public static void a(d dVar, String str, AIProductDetailViewModel$toggleWishState$1 aIProductDetailViewModel$toggleWishState$1, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1170617641")) {
            iSurgeon.surgeon$dispatch("-1170617641", new Object[]{dVar, str, aIProductDetailViewModel$toggleWishState$1, businessResult});
            return;
        }
        i.f(dVar, "this$0");
        a aVarE = dVar.e(businessResult);
        if (aVarE instanceof a.d) {
            dVar.d(2, str);
        }
        aIProductDetailViewModel$toggleWishState$1.invoke(aVarE);
    }

    public static void b(d dVar, String str, AIProductDetailViewModel$toggleWishState$1 aIProductDetailViewModel$toggleWishState$1, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868091648")) {
            iSurgeon.surgeon$dispatch("868091648", new Object[]{dVar, str, aIProductDetailViewModel$toggleWishState$1, businessResult});
            return;
        }
        i.f(dVar, "this$0");
        a aVarE = dVar.e(businessResult);
        if (aVarE instanceof a.d) {
            dVar.d(1, str);
        }
        aIProductDetailViewModel$toggleWishState$1.invoke(aVarE);
    }

    public final void c(boolean z, @NotNull final String str, @Nullable String str2, @Nullable String str3, @NotNull final AIProductDetailViewModel$toggleWishState$1 aIProductDetailViewModel$toggleWishState$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1302696812")) {
            iSurgeon.surgeon$dispatch("1302696812", new Object[]{this, Boolean.valueOf(z), str, str2, str3, aIProductDetailViewModel$toggleWishState$1});
            return;
        }
        IWishService iWishService = (IWishService) this.a.invoke();
        if (iWishService == null) {
            aIProductDetailViewModel$toggleWishState$1.invoke(a.c.a);
            return;
        }
        if (!z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1522978984")) {
                iSurgeon2.surgeon$dispatch("1522978984", new Object[]{this, iWishService, str, aIProductDetailViewModel$toggleWishState$1});
                return;
            } else {
                iWishService.delProductFromWishList(4001, str, "pdp", new b61.b() { // from class: w60.b
                    public final void onBusinessResult(BusinessResult businessResult) {
                        d.a(this.a, str, aIProductDetailViewModel$toggleWishState$1, businessResult);
                    }
                });
                return;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1598216430")) {
            iSurgeon3.surgeon$dispatch("-1598216430", new Object[]{this, iWishService, str, str2, str3, aIProductDetailViewModel$toggleWishState$1});
            return;
        }
        LinkedHashMap linkedHashMapC = d1.c("productId", str);
        if (str2 != null) {
            String str4 = str2.length() > 0 ? str2 : null;
            if (str4 != null) {
            }
        }
        if (str3 != null) {
            String str5 = str3.length() > 0 ? str3 : null;
            if (str5 != null) {
            }
        }
        linkedHashMapC.put("bizFrom", "pdp");
        iWishService.addWishListWithGroupList(linkedHashMapC, new b61.b() { // from class: w60.c
            public final void onBusinessResult(BusinessResult businessResult) {
                d.b(this.a, str, aIProductDetailViewModel$toggleWishState$1, businessResult);
            }
        });
    }

    public final void d(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1022207477")) {
            iSurgeon.surgeon$dispatch("1022207477", new Object[]{this, "wishlist", Integer.valueOf(i), str});
            return;
        }
        try {
            EventCenter.b().d(EventBean.build(EventType.build("wishlist", i), str));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final a e(BusinessResult businessResult) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548035255")) {
            return (a) iSurgeon.surgeon$dispatch("-548035255", new Object[]{this, businessResult});
        }
        if (businessResult == null) {
            return new a.C0225a("response_null");
        }
        if (businessResult.mResultCode == 0) {
            return new a.d(businessResult.getData());
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "57056420")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("57056420", new Object[]{this, businessResult})).booleanValue();
        } else {
            Object data = businessResult.getData();
            zBooleanValue = (data instanceof AkException ? (AkException) data : null) instanceof AeNeedLoginException;
        }
        if (zBooleanValue) {
            return a.b.a;
        }
        String resultMsg = businessResult.getResultMsg();
        if (resultMsg == null) {
            resultMsg = "wish_request_failed";
        }
        return new a.C0225a(resultMsg);
    }
}
