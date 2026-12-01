package jd0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.multi.config.CustomPreviewControllerView;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CustomPreviewControllerView a;

    public a(CustomPreviewControllerView customPreviewControllerView) {
        this.a = customPreviewControllerView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613378234")) {
            iSurgeon.surgeon$dispatch("613378234", new Object[]{this, view});
            return;
        }
        CustomPreviewControllerView customPreviewControllerView = this.a;
        if (customPreviewControllerView.h.contains(customPreviewControllerView.i)) {
            customPreviewControllerView.h.remove(customPreviewControllerView.i);
        } else {
            if (customPreviewControllerView.h.size() >= customPreviewControllerView.g.getMaxCount()) {
                customPreviewControllerView.f.overMaxCountTip(customPreviewControllerView.getContext(), customPreviewControllerView.g.getMaxCount());
                return;
            }
            if (!customPreviewControllerView.i.isVideo()) {
                Iterator it = customPreviewControllerView.h.iterator();
                while (it.hasNext()) {
                    if (((ImageItem) it.next()).isVideo()) {
                        return;
                    }
                }
                if (!customPreviewControllerView.h.contains(customPreviewControllerView.i)) {
                    customPreviewControllerView.h.add(customPreviewControllerView.i);
                    customPreviewControllerView.i.setSelectIndex(customPreviewControllerView.j);
                    if (customPreviewControllerView.a.getVisibility() == 8) {
                        customPreviewControllerView.singleTap();
                    }
                }
            } else if (!customPreviewControllerView.h.isEmpty()) {
                return;
            } else {
                customPreviewControllerView.h.add(customPreviewControllerView.i);
            }
        }
        customPreviewControllerView.e.v(customPreviewControllerView.h);
        customPreviewControllerView.b();
    }
}
