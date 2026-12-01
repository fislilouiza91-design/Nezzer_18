package ud0;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.Button;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends Dialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Button a;
    public Button b;
    public com.aliexpress.component.photopickerv2.activity.multi.c.a c;
    public com.aliexpress.component.photopickerv2.activity.multi.c.b d;

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675525010")) {
            iSurgeon.surgeon$dispatch("-1675525010", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131559113);
        this.a = (Button) findViewById(2131362431);
        this.b = (Button) findViewById(2131362396);
        com.aliexpress.component.photopickerv2.activity.multi.c.a aVar = this.c;
        if (aVar != null) {
            this.a.setOnClickListener(aVar);
        }
        com.aliexpress.component.photopickerv2.activity.multi.c.b bVar = this.d;
        if (bVar != null) {
            this.b.setOnClickListener(bVar);
        }
    }
}
