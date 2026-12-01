package c80;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.repo.b;
import com.aliexpress.android.placeorder.repo.k;
import com.aliexpress.android.placeorder.repo.o;
import com.aliexpress.android.placeorder.repo.q;
import com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase;
import com.aliexpress.android.placeorder.usecase.c;
import com.aliexpress.android.placeorder.usecase.d;
import com.aliexpress.android.placeorder.usecase.half.e;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel;
import com.aliexpress.android.placeorder.viewmodel.half.SemiRenderViewModel;
import d80.g;
import d80.h;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public final com.aliexpress.android.placeorder.usecase.a a(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1126008102")) {
            return (com.aliexpress.android.placeorder.usecase.a) iSurgeon.surgeon$dispatch("1126008102", new Object[]{this, bVar});
        }
        i.f(bVar, "repository");
        return new com.aliexpress.android.placeorder.usecase.a(bVar);
    }

    @NotNull
    public final com.aliexpress.android.placeorder.usecase.b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1258661748") ? (com.aliexpress.android.placeorder.usecase.b) iSurgeon.surgeon$dispatch("1258661748", new Object[]{this}) : new com.aliexpress.android.placeorder.usecase.b(i());
    }

    @NotNull
    public final y80.b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "340436139") ? (y80.b) iSurgeon.surgeon$dispatch("340436139", new Object[]{this}) : new y80.b();
    }

    @NotNull
    public final c d(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895400474")) {
            return (c) iSurgeon.surgeon$dispatch("-895400474", new Object[]{this, bVar});
        }
        i.f(bVar, "repository");
        return new c(bVar);
    }

    @NotNull
    public final d e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-861233260") ? (d) iSurgeon.surgeon$dispatch("-861233260", new Object[]{this}) : new d();
    }

    @NotNull
    public final e90.a f(@NotNull b80.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1977992396") ? (e90.a) iSurgeon.surgeon$dispatch("-1977992396", new Object[]{this, dVar}) : new e90.a(dVar);
    }

    @NotNull
    public final o g(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "642655517") ? (o) iSurgeon.surgeon$dispatch("642655517", new Object[]{this, context}) : new o(context);
    }

    @NotNull
    public final b80.d h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1235945263") ? (b80.d) iSurgeon.surgeon$dispatch("1235945263", new Object[]{this}) : new b80.d();
    }

    @NotNull
    public final b i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1271558804") ? (b) iSurgeon.surgeon$dispatch("1271558804", new Object[]{this}) : new k();
    }

    @NotNull
    public final SemiRenderViewModel j(@NotNull Context context, @Nullable com.aliexpress.android.placeorder.usecase.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1469069174")) {
            return (SemiRenderViewModel) iSurgeon.surgeon$dispatch("1469069174", new Object[]{this, context, bVar});
        }
        b bVarI = i();
        return new SemiRenderViewModel(new e(new q(), e()), e(), d(bVarI), a(bVarI), new SubmitOrderUseCase(bVarI), new h(), new g(), context, bVar);
    }

    @NotNull
    public final PlaceOrderViewModel k(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "257453530")) {
            return (PlaceOrderViewModel) iSurgeon.surgeon$dispatch("257453530", new Object[]{this, context});
        }
        b bVarI = i();
        return new PlaceOrderViewModel(e(), d(bVarI), a(bVarI), new SubmitOrderUseCase(bVarI), new h(), new g(), context, new com.aliexpress.android.placeorder.usecase.b(bVarI), true);
    }
}
