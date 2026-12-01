package p00;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.widget.r;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends j00.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "searchPopup";

    @Nullable
    public iy.a d;

    @Nullable
    public View e;

    public static void p(e eVar, d dVar, AlertDialog alertDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466567438")) {
            iSurgeon.surgeon$dispatch("1466567438", new Object[]{eVar, dVar, alertDialog, view});
            return;
        }
        i.f(dVar, "this$0");
        ke.i.F(InitSecurityBridge.BLANK_STRING, "Adult_Confirm_Click", (Map) null);
        eVar.V0();
        View view2 = dVar.e;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        alertDialog.dismiss();
    }

    public static void q(d dVar, Activity activity, AlertDialog alertDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "814533517")) {
            iSurgeon.surgeon$dispatch("814533517", new Object[]{dVar, activity, alertDialog, view});
            return;
        }
        i.f(dVar, "this$0");
        i.e(alertDialog, "dialog");
        dVar.t(activity, alertDialog);
    }

    public static boolean r(d dVar, Activity activity, AlertDialog alertDialog, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938767382")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1938767382", new Object[]{dVar, activity, alertDialog, dialogInterface, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        i.f(dVar, "this$0");
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        dVar.t(activity, alertDialog);
        return true;
    }

    public static void s(final AlertDialog alertDialog, final e eVar, final d dVar, Activity activity, DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "475353116")) {
            iSurgeon.surgeon$dispatch("475353116", new Object[]{alertDialog, eVar, dVar, activity, dialogInterface});
            return;
        }
        i.f(dVar, "this$0");
        ke.i.F(InitSecurityBridge.BLANK_STRING, "Adult_Forbidden_Exposure", (Map) null);
        Button button = alertDialog.getButton(-1);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: p00.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.p(eVar, dVar, alertDialog, view);
                }
            });
        }
        Button button2 = alertDialog.getButton(-2);
        if (button2 != null) {
            button2.setOnClickListener(new r(1, dVar, activity, alertDialog));
        }
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1570719919") ? (String) iSurgeon.surgeon$dispatch("1570719919", new Object[]{this}) : this.c;
    }

    @Override // j00.c
    public final void f(@NotNull j00.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560224035")) {
            iSurgeon.surgeon$dispatch("-560224035", new Object[]{this, dVar});
            return;
        }
        iy.a aVar = new iy.a(dVar.d());
        this.d = aVar;
        this.e = aVar.b(2131368334);
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "786399750")) {
            iSurgeon.surgeon$dispatch("786399750", new Object[]{this});
        } else {
            this.e = null;
            this.d = null;
        }
    }

    @Override // j00.c
    public final void m(@Nullable wx.b bVar) {
        r00.a aVarU0;
        String strB;
        r00.a aVarT0;
        String strB2;
        View viewC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898438192")) {
            iSurgeon.surgeon$dispatch("898438192", new Object[]{this, bVar});
            return;
        }
        final e eVar = bVar instanceof e ? (e) bVar : null;
        if (eVar == null) {
            return;
        }
        eVar.P0(new q00.c());
        if (eVar.X0()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-613282274")) {
                iSurgeon2.surgeon$dispatch("-613282274", new Object[]{this, eVar});
                return;
            }
            iy.a aVar = this.d;
            Context context = (aVar == null || (viewC = aVar.c()) == null) ? null : viewC.getContext();
            final Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null || activity.isFinishing() || (aVarU0 = eVar.U0()) == null || (strB = aVarU0.b()) == null || (aVarT0 = eVar.T0()) == null || (strB2 = aVarT0.b()) == null) {
                return;
            }
            View view = this.e;
            if (view != null) {
                view.setVisibility(0);
            }
            final AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).setMessage(eVar.S0()).setPositiveButton(strB, (DialogInterface.OnClickListener) null).setNegativeButton(strB2, (DialogInterface.OnClickListener) null).setCancelable(false).create();
            alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: p00.a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Activity activity2 = activity;
                    d.s(alertDialogCreate, eVar, this, activity2, dialogInterface);
                }
            });
            alertDialogCreate.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: p00.b
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return d.r(this.a, activity, alertDialogCreate, dialogInterface, i, keyEvent);
                }
            });
            alertDialogCreate.show();
        }
    }

    public final void t(Activity activity, AlertDialog alertDialog) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64979664")) {
            iSurgeon.surgeon$dispatch("64979664", new Object[]{this, activity, alertDialog});
            return;
        }
        ke.i.F(InitSecurityBridge.BLANK_STRING, "Adult_Leave_Click", (Map) null);
        alertDialog.dismiss();
        if (activity.isFinishing()) {
            return;
        }
        activity.finish();
    }
}
