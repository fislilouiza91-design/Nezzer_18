package ho0;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @SuppressLint({"NewApi"})
    public static void a(WeakReference weakReference, do0.e eVar, TextView... textViewArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-604306230")) {
            iSurgeon.surgeon$dispatch("-604306230", new Object[]{weakReference, eVar, textViewArr});
            return;
        }
        if (weakReference.get() != null) {
            for (TextView textView : textViewArr) {
                textView.setCustomSelectionActionModeCallback(new c(weakReference, textView, eVar));
            }
        }
    }

    public static AlertDialog b(Context context, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1612747077") ? (AlertDialog) iSurgeon.surgeon$dispatch("-1612747077", new Object[]{context, str, str2}) : new AlertDialog.Builder(context).setTitle(str).setMessage(str2).setPositiveButton(2131887432, (DialogInterface.OnClickListener) null).create();
    }
}
