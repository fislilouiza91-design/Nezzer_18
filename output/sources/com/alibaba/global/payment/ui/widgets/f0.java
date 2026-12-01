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
    public CardDateLayout.c f14453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public NumberPicker f14454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public NumberPicker f14455c;

    public static String b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1237774138") ? (String) iSurgeon.surgeon$dispatch("1237774138", new Object[]{Integer.valueOf(i12)}) : String.format(Locale.ENGLISH, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i12)}, 1));
    }

    public static void c(f0 this$0, DialogInterface dialogInterface) {
        View viewFindViewById;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137716378")) {
            iSurgeon.surgeon$dispatch("1137716378", new Object[]{this$0, dialogInterface});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        Window window = this$0.getWindow();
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
            this.f14453a = cVar;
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
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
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
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(@Nullable DialogInterface dialogInterface, int i12) {
        CardDateLayout.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1727273702")) {
            iSurgeon.surgeon$dispatch("-1727273702", new Object[]{this, dialogInterface, Integer.valueOf(i12)});
            return;
        }
        if (i12 == -2) {
            cancel();
            return;
        }
        if (i12 == -1 && (cVar = this.f14453a) != null) {
            NumberPicker numberPicker = this.f14455c;
            int value = numberPicker != null ? numberPicker.getValue() : 0;
            NumberPicker numberPicker2 = this.f14454b;
            cVar.a(value, numberPicker2 != null ? numberPicker2.getValue() : 0);
        }
    }
}
