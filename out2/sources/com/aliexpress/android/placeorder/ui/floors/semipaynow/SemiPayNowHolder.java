package com.aliexpress.android.placeorder.ui.floors.semipaynow;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.placeorder.types.ordertotal.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import com.aliexpress.module.mytrace.pojo.MobileMyTraceItemVo;
import com.aliexpress.service.nav.Nav;
import d80.h;
import java.text.MessageFormat;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/semipaynow/SemiPayNowHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/placeorder/ui/floors/semipaynow/SemiPayNowViewModel;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SemiPayNowHolder extends ANCHolder<SemiPayNowViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FrameLayout a;

    @Nullable
    public AppCompatButton b;
    public long c;

    @NotNull
    public final kotlin.e d;

    public SemiPayNowHolder(@NotNull final View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131365450);
        i.e(viewFindViewById, "itemView.findViewById(R.…r_semi_pay_now_container)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.a = frameLayout;
        this.b = frameLayout.findViewById(2131365449);
        this.d = f.b(new kv1.a<com.aliexpress.android.placeorder.ui.floors.semitotal.c>() { // from class: com.aliexpress.android.placeorder.ui.floors.semipaynow.SemiPayNowHolder$consistencyDialogRenderer$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final com.aliexpress.android.placeorder.ui.floors.semitotal.c m885invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "960633350")) {
                    return (com.aliexpress.android.placeorder.ui.floors.semitotal.c) iSurgeon.surgeon$dispatch("960633350", new Object[]{this});
                }
                Context context = view.getContext();
                i.e(context, "itemView.context");
                return new com.aliexpress.android.placeorder.ui.floors.semitotal.c(context);
            }
        });
    }

    public static void S(SemiPayNowHolder semiPayNowHolder, SemiPayNowViewModel semiPayNowViewModel, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1566542800")) {
            iSurgeon.surgeon$dispatch("1566542800", new Object[]{semiPayNowHolder, semiPayNowViewModel, view});
            return;
        }
        i.f(semiPayNowHolder, "this$0");
        i.f(semiPayNowViewModel, "$vm");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - semiPayNowHolder.c < 300) {
            return;
        }
        semiPayNowHolder.c = jElapsedRealtime;
        semiPayNowViewModel.c1();
    }

    public static void T(SemiPayNowHolder semiPayNowHolder, SemiPayNowViewModel semiPayNowViewModel, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526920336")) {
            iSurgeon.surgeon$dispatch("-1526920336", new Object[]{semiPayNowHolder, semiPayNowViewModel, aVar});
            return;
        }
        i.f(semiPayNowHolder, "this$0");
        i.f(semiPayNowViewModel, "$vm");
        i.e(aVar, "state");
        semiPayNowHolder.U(semiPayNowViewModel, aVar);
    }

    public final void U(final SemiPayNowViewModel semiPayNowViewModel, a aVar) {
        Object obj;
        View viewFindViewById;
        AEFrontPaymentEngine aEFrontPaymentEngineU;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412003156")) {
            iSurgeon.surgeon$dispatch("-1412003156", new Object[]{this, semiPayNowViewModel, aVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "2052000169");
        FrameLayout frameLayout = this.a;
        if (zSupport) {
            viewFindViewById = (View) iSurgeon2.surgeon$dispatch("2052000169", new Object[]{this, semiPayNowViewModel});
        } else {
            try {
                h hVarU0 = semiPayNowViewModel.U0();
                obj = Result.constructor-impl((hVarU0 == null || (aEFrontPaymentEngineU = hVarU0.u()) == null) ? null : aEFrontPaymentEngineU.i(frameLayout, this.b));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            viewFindViewById = (View) obj;
        }
        if (viewFindViewById == null) {
            viewFindViewById = this.b;
            if (viewFindViewById == null) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                viewFindViewById = InstrumentAPI.support(iSurgeon3, "-1958697946") ? (View) iSurgeon3.surgeon$dispatch("-1958697946", new Object[]{this}) : LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext()).inflate(2131559526, frameLayout).findViewById(2131365449);
            }
            boolean z = viewFindViewById instanceof AppCompatButton;
            this.b = z ? (AppCompatButton) viewFindViewById : null;
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(aVar.c() ? 2131232136 : 2131232134);
            }
            AppCompatButton appCompatButton = z ? (AppCompatButton) viewFindViewById : null;
            if (appCompatButton != null) {
                appCompatButton.setText(aVar.b());
            }
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setEnabled(aVar.a());
        }
        if (viewFindViewById != null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1023152341")) {
                iSurgeon4.surgeon$dispatch("-1023152341", new Object[]{this, viewFindViewById, semiPayNowViewModel});
            } else {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.floors.semipaynow.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Object obj2 = semiPayNowViewModel;
                        Object obj3 = this;
                        switch (i) {
                            case 0:
                                SemiPayNowHolder.S((SemiPayNowHolder) obj3, (SemiPayNowViewModel) obj2, view);
                                break;
                            default:
                                Nav.d(((RemoteImageView) obj3).getContext()).z(MessageFormat.format("https://m.aliexpress.com/s/item/{0}.html", InitSecurityBridge.BLANK_STRING + ((MobileMyTraceItemVo) obj2).itemId));
                                break;
                        }
                    }
                });
            }
        }
    }

    public final void V(final SemiPayNowViewModel semiPayNowViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776898087")) {
            iSurgeon.surgeon$dispatch("1776898087", new Object[]{this, semiPayNowViewModel});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-421557599")) {
            iSurgeon2.surgeon$dispatch("-421557599", new Object[]{this, semiPayNowViewModel});
        } else {
            x context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            x xVar = context instanceof x ? context : null;
            if (xVar == null) {
                a aVar = (a) semiPayNowViewModel.b1().d();
                if (aVar != null) {
                    U(semiPayNowViewModel, aVar);
                }
            } else {
                semiPayNowViewModel.b1().l(xVar);
                semiPayNowViewModel.b1().f(xVar, new f0() { // from class: com.aliexpress.android.placeorder.ui.floors.semipaynow.c
                    public final void onChanged(Object obj) {
                        SemiPayNowHolder.T(this.a, semiPayNowViewModel, (a) obj);
                    }
                });
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "598528894")) {
            iSurgeon3.surgeon$dispatch("598528894", new Object[]{this, semiPayNowViewModel});
            return;
        }
        DialogData dialogDataA1 = semiPayNowViewModel.a1();
        if (dialogDataA1 != null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon4, "283231262") ? (com.aliexpress.android.placeorder.ui.floors.semitotal.c) iSurgeon4.surgeon$dispatch("283231262", new Object[]{this}) : (com.aliexpress.android.placeorder.ui.floors.semitotal.c) this.d.getValue()).f(dialogDataA1, this.a);
        }
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        Object obj;
        SemiPayNowViewModel semiPayNowViewModel = (SemiPayNowViewModel) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180308216")) {
            iSurgeon.surgeon$dispatch("-1180308216", new Object[]{this, semiPayNowViewModel});
            return;
        }
        if (semiPayNowViewModel == null) {
            return;
        }
        try {
            V(semiPayNowViewModel);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.android.placeorder.viewmodel.i.b.a(th2);
        }
    }
}
