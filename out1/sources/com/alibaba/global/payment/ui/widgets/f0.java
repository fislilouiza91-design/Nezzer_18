package com.alibaba.global.payment.ui.widgets;

import android.R;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.NumberPicker;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nExpireDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpireDatePicker.kt\ncom/alibaba/global/payment/ui/widgets/ExpireDatePicker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final class f0 extends AlertDialog implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public CardDateLayout.c f12336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public NumberPicker f12337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public NumberPicker f12338c;

    public static String b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1237774138") ? (String) iSurgeon.surgeon$dispatch("1237774138", new Object[]{Integer.valueOf(i10)}) : String.format(Locale.ENGLISH, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1));
    }

    public static void c(f0 f0Var, DialogInterface dialogInterface) {
        View viewFindViewById;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137716378")) {
            iSurgeon.surgeon$dispatch("1137716378", new Object[]{f0Var, dialogInterface});
            return;
        }
        kotlin.jvm.internal.i.f(f0Var, "this$0");
        Window window = f0Var.getWindow();
        if (window == null || (viewFindViewById = window.findViewById(R.id.content)) == null) {
            return;
        }
        com.alibaba.global.payment.ui.edge.a.d(viewFindViewById);
    }

    public final void d(@Nullable CardDateLayout.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-144955387")) {
            iSurgeon.surgeon$dispatch("-144955387", new Object[]{this, cVar});
        } else {
            this.f12336a = cVar;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "469513148")) {
            iSurgeon.surgeon$dispatch("469513148", new Object[]{this});
            return;
        }
        try {
            super.dismiss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Override // android.app.Dialog
    public final void hide() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1077055874")) {
            iSurgeon.surgeon$dispatch("1077055874", new Object[]{this});
            return;
        }
        try {
            super.hide();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(@Nullable DialogInterface dialogInterface, int i10) {
        CardDateLayout.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1727273702")) {
            iSurgeon.surgeon$dispatch("-1727273702", new Object[]{this, dialogInterface, Integer.valueOf(i10)});
            return;
        }
        if (i10 == -2) {
            cancel();
            return;
        }
        if (i10 == -1 && (cVar = this.f12336a) != null) {
            NumberPicker numberPicker = this.f12338c;
            int value = numberPicker != null ? numberPicker.getValue() : 0;
            NumberPicker numberPicker2 = this.f12337b;
            cVar.a(value, numberPicker2 != null ? numberPicker2.getValue() : 0);
        }
    }
}
