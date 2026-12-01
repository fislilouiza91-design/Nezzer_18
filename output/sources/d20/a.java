package d20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f50692a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Object f50693b = i0.i(new Pair("az", "aer"), new Pair("am", "aer"), new Pair("by", "aer"), new Pair("ge", "aer"), new Pair("kz", "aer"), new Pair("kg", "aer"), new Pair("md", "aer"), new Pair("ru", "aer"), new Pair("tj", "aer"), new Pair("tm", "aer"), new Pair("uz", "aer"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Object f50694c = i0.i(new Pair("aer$mtop.aliexpress.trade.cart.render$1.0", "mtop.aliexpress.trade.cart.render$2.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.trade.cart.async$1.0", "mtop.aliexpress.trade.cart.async$2.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.shopcart.add$1.0", "mtop.aer.shopcart.add$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.itemdetail.gop.finditemdetail$1.0", "mtop.aliexpress.ru.itemdetail.gop.finditemdetail$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.itemdetail.getskupricelist$1.0", "mtop.aliexpress.ru.itemdetail.getskupricelist$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.itemdetail.query$1.0", "mtop.aliexpress.ru.itemdetail.query$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.itemdetail.getskuinfo$1.0", "mtop.aliexpress.ru.itemdetail.getskuinfo$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.itemdetail.finditemdetailinfo$1.0", "mtop.aliexpress.ru.itemdetail.finditemdetailinfo$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.itemdetail.findfullbundlesellinfo$1.0", "mtop.aliexpress.ru.itemdetail.findfullbundlesellinfo$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.itemdetail.findsimplebundlesell$1.0", "mtop.aliexpress.ru.itemdetail.findsimplebundlesellinfo$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.itemdetail.topseller$1.0", "mtop.aliexpress.ru.itemdetail.topseller$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.trade.orderlist.get$1.0", "mtop.aer.trade.orderlist.get$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.trade.ordersearch.get$1.0", "mtop.aer.trade.ordersearch.get$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.trade.orderdetail.get$1.0", "mtop.aer.trade.orderdetail.get$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.evaluation.getwaitevaluationwithorderdetail$1.0", "mtop.aer.evaluation.order.get$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.ae.myae.page.aggregate.data$1.0", "mtop.aer.myae.page.aggregate.data$1.0$aer.acs.aliexpress.ru"), new Pair("aer$buyerorderservice.extendprocessingtime$100", "mtop.aer.buyerOrderService.extendProcessingTime$2.0$aer.acs.aliexpress.ru"), new Pair("aer$buyerorderservice.cancelorder$100", "mtop.aer.buyerOrderService.cancelOrder$2.0$aer.acs.aliexpress.ru"), new Pair("aer$buyerorderservice.cancelnotpayorder$100", "mtop.aer.buyerOrderService.cancelNotPayOrder$2.0$aer.acs.aliexpress.ru"), new Pair("aer$buyerorderservice.cancelinriskorder$100", "mtop.aer.buyerOrderService.cancelInRiskOrder$2.0$aer.acs.aliexpress.ru"), new Pair("aer$buyerconfirmacceptgoods$100", "mtop.aer.buyerOrderService.buyerConfirmAcceptGoods$2.0$aer.acs.aliexpress.ru"), new Pair("aer$buyerorderservice.resumeorder$100", "mtop.aer.buyerOrderService.resumeOrder$2.0$aer.acs.aliexpress.ru"), new Pair("aer$ordermanage.deleteorder$100", "mtop.aer.ordermanage.deleteOrder$2.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.global.payment.ae.render$1.0", "mtop.aer.payment.render$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.global.payment.ae.async$1.0", "mtop.aer.payment.async$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.global.payment.ae.renderresult$1.0", "mtop.aer.payment.renderresult$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.global.payment.ae.asyncresult$1.0", "mtop.aer.payment.asyncresult$1.0$aer.acs.aliexpress.ru"), new Pair("aer$mtop.aliexpress.payment.apply$1.0", "mtop.aer.payment.apply$1.0$aer.acs.aliexpress.ru"));

    /* JADX INFO: renamed from: d20.a$a, reason: collision with other inner class name */
    public static final class C0479a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f50695a;

        public C0479a() {
            this(null, 7);
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1702147540") ? (String) iSurgeon.surgeon$dispatch("1702147540", new Object[]{this}) : this.f50695a;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1581172878")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1581172878", new Object[]{this})).booleanValue();
            }
            return false;
        }

        public C0479a(String region, int i12) {
            region = (i12 & 1) != 0 ? "aeg" : region;
            i.f(region, "region");
            this.f50695a = region;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f50696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f50697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f50698c;

        public b() {
            this(null, null, null);
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1368744695") ? (String) iSurgeon.surgeon$dispatch("1368744695", new Object[]{this}) : this.f50696a;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-550191711") ? (String) iSurgeon.surgeon$dispatch("-550191711", new Object[]{this}) : this.f50698c;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "473162165") ? (String) iSurgeon.surgeon$dispatch("473162165", new Object[]{this}) : this.f50697b;
        }

        public b(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.f50696a = str;
            this.f50697b = str2;
            this.f50698c = str3;
        }
    }

    @Override // d20.h
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-181801421")) {
            iSurgeon.surgeon$dispatch("-181801421", new Object[]{this});
        } else {
            i().a();
        }
    }

    @Override // d20.h
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-181831212")) {
            iSurgeon.surgeon$dispatch("-181831212", new Object[]{this});
        } else {
            i().b();
        }
    }

    @Override // d20.h
    @Nullable
    public final b c(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-560334863") ? (b) iSurgeon.surgeon$dispatch("-560334863", new Object[]{this, str, str2, str3}) : i().c(str, str2, str3);
    }

    @Override // d20.h
    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1995640033") ? (String) iSurgeon.surgeon$dispatch("-1995640033", new Object[]{this}) : i().d();
    }

    @Override // d20.h
    @Deprecated(message = "only for old version")
    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607854251")) {
            iSurgeon.surgeon$dispatch("-607854251", new Object[]{this, str});
        } else {
            i().e(str);
        }
    }

    @Override // d20.h
    @Deprecated(message = "only for old version")
    public final void f(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-753756608")) {
            iSurgeon.surgeon$dispatch("-753756608", new Object[]{this, Boolean.valueOf(z12), Boolean.TRUE});
        } else {
            i().f(z12);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "21291849") ? (Map) iSurgeon.surgeon$dispatch("21291849", new Object[]{this}) : f50693b;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-140422279") ? (Map) iSurgeon.surgeon$dispatch("-140422279", new Object[]{this}) : f50694c;
    }

    public final synchronized h i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-335448578")) {
            return (h) iSurgeon.surgeon$dispatch("-335448578", new Object[]{this});
        }
        return f.f50700a;
    }
}
