package s90;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends ug0.c.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37613393")) {
            return ((Integer) iSurgeon.surgeon$dispatch("37613393", new Object[]{this})).intValue();
        }
        return 2131559151;
    }

    public final void b(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208840665")) {
            iSurgeon.surgeon$dispatch("-208840665", new Object[]{this, view});
            return;
        }
        super/*ug0.c.a*/.b(view);
        ((ImageView) view.findViewById(2131363339)).setImageDrawable(null);
        TextView textView = (TextView) view.findViewById(2131363337);
        String str = ((ug0.c.b) this).c;
        if (str != null) {
            textView.setText(str);
            com.alibaba.aliexpress.android.search.widget.b bVar = ((ug0.c.b) this).d;
            if (bVar != null) {
                textView.setOnClickListener(bVar);
            }
        } else {
            textView.setVisibility(8);
        }
        ((Button) view.findViewById(2131363336)).setVisibility(8);
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780444480")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1780444480", new Object[]{this})).intValue();
        }
        return 2131363338;
    }
}
