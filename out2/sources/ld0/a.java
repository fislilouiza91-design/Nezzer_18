package ld0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.preview.MultiImagePreviewActivity;
import com.aliexpress.component.photopickerv2.bean.ImageItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ImageItem a;
    public final /* synthetic */ b b;

    public a(b bVar, ImageItem imageItem) {
        this.b = bVar;
        this.a = imageItem;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "384035577")) {
            iSurgeon.surgeon$dispatch("384035577", new Object[]{this, view});
            return;
        }
        Object obj = this.b.b;
        if (obj instanceof MultiImagePreviewActivity) {
            ((MultiImagePreviewActivity) obj).onPreviewItemClick(this.a);
        }
    }
}
