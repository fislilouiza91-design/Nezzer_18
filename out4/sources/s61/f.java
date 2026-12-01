package s61;

import android.content.Context;
import android.graphics.Bitmap;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragmentV2;
import kotlin.Result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends te.d<Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyDetainUserDialogFragmentV2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(SkyDetainUserDialogFragmentV2 skyDetainUserDialogFragmentV2, Context context) {
        super(context);
        this.b = skyDetainUserDialogFragmentV2;
    }

    public final void c(Object obj) {
        kotlin.l lVar;
        Bitmap bitmap = (Bitmap) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212184790")) {
            iSurgeon.surgeon$dispatch("212184790", new Object[]{this, bitmap});
            return;
        }
        SkyDetainUserDialogFragmentV2 skyDetainUserDialogFragmentV2 = this.b;
        if (skyDetainUserDialogFragmentV2.isAdded()) {
            try {
                int i = com.aliexpress.service.utils.a.i(getContext()) - com.aliexpress.service.utils.a.a(getContext(), 76.0f);
                RemoteImageView remoteImageView = skyDetainUserDialogFragmentV2.l;
                if (remoteImageView != null) {
                    remoteImageView.setImageBitmap(com.aliexpress.sky.user.util.j.a(bitmap, i));
                    lVar = kotlin.l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }
}
