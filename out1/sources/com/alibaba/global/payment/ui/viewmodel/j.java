package com.alibaba.global.payment.ui.viewmodel;

import android.content.Context;
import androidx.p002lifecycle.C0250e0;
import com.alibaba.global.payment.cards.DTOBindCard;
import com.alibaba.global.payment.ui.pojo.AddCardData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentAddCardViewModel f11764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f11765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.aliexpress.android.search.activate.nav.view.a f11766c;

    public static final class a implements kk.a.InterfaceC0152a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // kk.a.InterfaceC0152a
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1367308548")) {
                iSurgeon.surgeon$dispatch("-1367308548", new Object[]{this});
            }
        }

        @Override // kk.a.InterfaceC0152a
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1164873978")) {
                iSurgeon.surgeon$dispatch("1164873978", new Object[]{this});
            }
        }
    }

    public j(com.alibaba.aliexpress.android.search.activate.nav.view.a aVar, e eVar, PaymentAddCardViewModel paymentAddCardViewModel) {
        this.f11764a = paymentAddCardViewModel;
        this.f11765b = eVar;
        this.f11766c = aVar;
    }

    public final void a(@NotNull String str, @Nullable DTOBindCard.DialogDTO dialogDTO, @Nullable String str2, @Nullable DTOBindCard.ErrorTip errorTip) {
        Context context;
        AddCardData addCardDataCopy;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-185030041")) {
            iSurgeon.surgeon$dispatch("-185030041", new Object[]{this, str, dialogDTO, str2, errorTip});
            return;
        }
        AddCardData addCardData = null;
        PaymentAddCardViewModel paymentAddCardViewModel = this.f11764a;
        if (errorTip != null) {
            AddCardData addCardDataD = paymentAddCardViewModel.o1().d();
            if (addCardDataD != null && (addCardDataCopy = addCardDataD.copy()) != null) {
                addCardDataCopy.cardNumberErrorTip = errorTip.cardNumberErrorTip;
                addCardDataCopy.nameErrorTip = errorTip.nameErrorTip;
                addCardDataCopy.expiredErrorTip = errorTip.expiredErrorTip;
                addCardDataCopy.cvvErrorTip = errorTip.cvvErrorTip;
                addCardData = addCardDataCopy;
            }
            paymentAddCardViewModel.o1().m(addCardData);
        } else if (dialogDTO == null || (context = paymentAddCardViewModel.f11670d) == null) {
            C0250e0<com.alibaba.arch.lifecycle.b<String>> c0250e0L = paymentAddCardViewModel.l();
            if (str2 == null) {
                Context context2 = paymentAddCardViewModel.f11670d;
                str2 = context2 != null ? context2.getString(2131890093) : null;
            }
            c0250e0L.j(new com.alibaba.arch.lifecycle.b<>(str2));
        } else {
            kk.a aVar = new kk.a(context, new a(), 0);
            aVar.h(dialogDTO.title);
            aVar.f(dialogDTO.content);
            aVar.d(dialogDTO.buttonText);
            aVar.b(8);
            aVar.c();
            aVar.i();
        }
        this.f11766c.run();
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1862643718")) {
            iSurgeon.surgeon$dispatch("-1862643718", new Object[]{this, str});
            return;
        }
        if (str != null) {
            PaymentAddCardViewModel paymentAddCardViewModel = this.f11764a;
            paymentAddCardViewModel.getData().writeFields("tempToken", str);
            paymentAddCardViewModel.f11679m.put("tempToken", str);
        }
        this.f11765b.run();
    }
}
