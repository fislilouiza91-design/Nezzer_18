package iu;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.repo.repository.CartRepository$loadDifferenceProtocolDataIfNeeded$3;
import com.aliexpress.android.aeaicart.repo.repository.CartRepository$loadDifferenceProtocolDataIfNeeded$4;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$10;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$11;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$12;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$8;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$9;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$renderWithItem$4;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$renderWithItem$5;
import com.aliexpress.android.aeaicart.service.AiCartServiceImpl;
import com.aliexpress.android.aeaicart.usecase.combineorder.CombineOrderUseCase$queryCombineOrder$1;
import com.aliexpress.android.aeaicart.usecase.combineorder.CombineOrderUseCase$queryCombineOrder$2;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$collectStoreCoupon$2;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$collectStoreCoupon$3;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(p pVar, va0.a aVar, kv1.l lVar, BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1574376915")) {
                iSurgeon.surgeon$dispatch("1574376915", new Object[]{pVar, aVar, lVar, businessResult});
                return;
            }
            kotlin.jvm.internal.i.f(lVar, "$failure");
            Object data = businessResult != null ? businessResult.getData() : null;
            if (businessResult != null && businessResult.isSuccessful() && (data instanceof JSONObject)) {
                pVar.invoke(data, d.a(d.b(businessResult)));
                return;
            }
            String resultMsg = businessResult != null ? businessResult.getResultMsg() : null;
            if (resultMsg == null) {
                resultMsg = "CartRequest non-stream call failed: api=" + aVar.getApiName();
            }
            lVar.invoke(new Exception(resultMsg));
        }

        @JvmStatic
        public final void b(@NotNull Map map, @NotNull ProductAHEFloorViewModel$collectStoreCoupon$2 productAHEFloorViewModel$collectStoreCoupon$2, @NotNull ProductAHEFloorViewModel$collectStoreCoupon$3 productAHEFloorViewModel$collectStoreCoupon$3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "549351919")) {
                iSurgeon.surgeon$dispatch("549351919", new Object[]{this, map, productAHEFloorViewModel$collectStoreCoupon$2, productAHEFloorViewModel$collectStoreCoupon$3});
                return;
            }
            e eVar = new e(new String[]{"mtop.ae.ump.piggybank.couponCode.send", "mtop.ae.ump.piggybank.couponCode.send", "1.0", NetType.POST});
            d.c(eVar, map);
            h(600035, eVar, productAHEFloorViewModel$collectStoreCoupon$2, productAHEFloorViewModel$collectStoreCoupon$3);
        }

        @JvmStatic
        public final void c(@NotNull Map map, @NotNull AiCartServiceImpl.AnonymousClass1 anonymousClass1, @NotNull AiCartServiceImpl.AnonymousClass2 anonymousClass2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-533941194")) {
                iSurgeon.surgeon$dispatch("-533941194", new Object[]{this, map, anonymousClass1, anonymousClass2});
                return;
            }
            kotlin.jvm.internal.i.f(map, "params");
            f fVar = new f(new String[]{"mtop.aliexpress.trade.cart.add", "mtop.aliexpress.trade.cart.add", "1.0", NetType.POST});
            d.c(fVar, map);
            h(600035, fVar, anonymousClass1, anonymousClass2);
        }

        @JvmStatic
        public final void d(@NotNull LinkedHashMap linkedHashMap, @NotNull CartRequestQueueManager$asyncWithItem$11 cartRequestQueueManager$asyncWithItem$11, @NotNull CartRequestQueueManager$asyncWithItem$12 cartRequestQueueManager$asyncWithItem$12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1127282417")) {
                iSurgeon.surgeon$dispatch("-1127282417", new Object[]{this, linkedHashMap, cartRequestQueueManager$asyncWithItem$11, cartRequestQueueManager$asyncWithItem$12});
                return;
            }
            g gVar = new g(new String[]{"mtop.aliexpress.trade.cart.async", "mtop.aliexpress.trade.cart.async", "1.0", NetType.POST});
            d.c(gVar, linkedHashMap);
            h(600035, gVar, cartRequestQueueManager$asyncWithItem$11, cartRequestQueueManager$asyncWithItem$12);
        }

        @JvmStatic
        public final void e(@NotNull LinkedHashMap linkedHashMap, @NotNull CartRequestQueueManager$asyncWithItem$8 cartRequestQueueManager$asyncWithItem$8, @NotNull CartRequestQueueManager$asyncWithItem$9 cartRequestQueueManager$asyncWithItem$9, @NotNull CartRequestQueueManager$asyncWithItem$10 cartRequestQueueManager$asyncWithItem$10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1359418324")) {
                iSurgeon.surgeon$dispatch("1359418324", new Object[]{this, linkedHashMap, cartRequestQueueManager$asyncWithItem$8, cartRequestQueueManager$asyncWithItem$9, cartRequestQueueManager$asyncWithItem$10});
                return;
            }
            h hVar = new h("mtop.aliexpress.trade.cart.async", "mtop.aliexpress.trade.cart.async", "1.0", NetType.POST);
            d.d(hVar, linkedHashMap);
            hVar.asyncStreamModeRequest(new b(cartRequestQueueManager$asyncWithItem$8, cartRequestQueueManager$asyncWithItem$9, cartRequestQueueManager$asyncWithItem$10));
        }

        @JvmStatic
        public final void f(@NotNull Map<String, String> map, @NotNull p<? super JSONObject, ? super Map<String, ? extends Object>, kotlin.l> pVar, @NotNull kv1.l<? super Exception, kotlin.l> lVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "433120081")) {
                iSurgeon.surgeon$dispatch("433120081", new Object[]{this, map, pVar, lVar});
                return;
            }
            k kVar = new k(new String[]{"shopcart_processCartUpdate", "mtop.aliexpress.shopcart.detail.cartUpdate", "1.0", NetType.POST});
            d.c(kVar, map);
            String strG = tg0.e.q().g();
            if (strG == null) {
                strG = InitSecurityBridge.BLANK_STRING;
            }
            kVar.putRequest("buyerCountry", strG);
            kVar.putRequest("shopcartFrom", "mobile_app_android2");
            if (!map.containsKey("selectAll")) {
                kVar.putRequest("selectAll", "false");
            }
            h(600035, kVar, pVar, lVar);
        }

        @JvmStatic
        public final void g(@NotNull LinkedHashMap linkedHashMap, @NotNull CartRepository$loadDifferenceProtocolDataIfNeeded$3 cartRepository$loadDifferenceProtocolDataIfNeeded$3, @NotNull CartRepository$loadDifferenceProtocolDataIfNeeded$4 cartRepository$loadDifferenceProtocolDataIfNeeded$4) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-801269046")) {
                iSurgeon.surgeon$dispatch("-801269046", new Object[]{this, linkedHashMap, cartRepository$loadDifferenceProtocolDataIfNeeded$3, cartRepository$loadDifferenceProtocolDataIfNeeded$4});
                return;
            }
            kotlin.jvm.internal.i.f(cartRepository$loadDifferenceProtocolDataIfNeeded$4, "failure");
            i iVar = new i(new String[]{"mtop.aliexpress.trade.cart.recommend", "mtop.aliexpress.trade.cart.recommend", "1.0", NetType.POST});
            d.c(iVar, linkedHashMap);
            h(600036, iVar, cartRepository$loadDifferenceProtocolDataIfNeeded$3, cartRepository$loadDifferenceProtocolDataIfNeeded$4);
        }

        public final void h(int i, va0.a<JSONObject> aVar, p<? super JSONObject, ? super Map<String, ? extends Object>, kotlin.l> pVar, kv1.l<? super Exception, kotlin.l> lVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1112716971")) {
                iSurgeon.surgeon$dispatch("1112716971", new Object[]{this, Integer.valueOf(i), aVar, pVar, lVar});
            } else {
                hc.f.e(i).k(aVar).h(new iu.a(0, pVar, aVar, lVar), true).f().u();
            }
        }

        @JvmStatic
        public final void i(@NotNull Map map, @NotNull CombineOrderUseCase$queryCombineOrder$1 combineOrderUseCase$queryCombineOrder$1, @NotNull CombineOrderUseCase$queryCombineOrder$2 combineOrderUseCase$queryCombineOrder$2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-769380994")) {
                iSurgeon.surgeon$dispatch("-769380994", new Object[]{this, map, combineOrderUseCase$queryCombineOrder$1, combineOrderUseCase$queryCombineOrder$2});
                return;
            }
            kotlin.jvm.internal.i.f(map, "params");
            l lVar = new l(new String[]{"cart_combine_order_progress_info", "mtop.aliexpress.trade.progress.query", "1.0", NetType.POST});
            d.c(lVar, map);
            h(600035, lVar, combineOrderUseCase$queryCombineOrder$1, combineOrderUseCase$queryCombineOrder$2);
        }

        @JvmStatic
        public final void j(@NotNull LinkedHashMap linkedHashMap, @NotNull CartRequestQueueManager$renderWithItem$4 cartRequestQueueManager$renderWithItem$4, @NotNull CartRequestQueueManager$renderWithItem$5 cartRequestQueueManager$renderWithItem$5) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "857574227")) {
                iSurgeon.surgeon$dispatch("857574227", new Object[]{this, linkedHashMap, cartRequestQueueManager$renderWithItem$4, cartRequestQueueManager$renderWithItem$5});
                return;
            }
            j jVar = new j(new String[]{"mtop.aliexpress.trade.cart.render", "mtop.aliexpress.trade.cart.render", "1.0", NetType.POST});
            d.c(jVar, linkedHashMap);
            h(600035, jVar, cartRequestQueueManager$renderWithItem$4, cartRequestQueueManager$renderWithItem$5);
        }
    }
}
