package qd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import com.aliexpress.component.photopickerv2.widget.cropimage.CropImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(CropImageView cropImageView, IPickerPresenter iPickerPresenter, ImageItem imageItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1242592021")) {
            iSurgeon.surgeon$dispatch("-1242592021", new Object[]{Boolean.FALSE, cropImageView, iPickerPresenter, imageItem});
        } else if (iPickerPresenter != null) {
            if (id0.a.c()) {
                iPickerPresenter.displayImage(cropImageView, imageItem, cropImageView.getWidth(), false);
            } else {
                iPickerPresenter.displayImage(cropImageView, imageItem, cropImageView.getWidth(), imageItem.isOver2KImage());
            }
        }
    }
}
