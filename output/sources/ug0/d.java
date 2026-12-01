package ug0;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d extends c.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ug0.c.InterfaceC0996c
    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2121954586")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2121954586", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // ug0.c.b, ug0.c.InterfaceC0996c
    @SuppressLint({"SetTextI18n"})
    public final View c(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1544866615")) {
            return (View) iSurgeon.surgeon$dispatch("1544866615", new Object[]{this, view});
        }
        TextView textView = new TextView(view.getContext());
        textView.setId(d());
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        textView.setText("show error msg view: call ExtrasView#init to adapter");
        return textView;
    }

    @Override // ug0.c.InterfaceC0996c
    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1259356041")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1259356041", new Object[]{this})).intValue();
        }
        return 2131363335;
    }
}
