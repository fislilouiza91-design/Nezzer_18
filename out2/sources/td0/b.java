package td0;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends rf1.d<Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Activity d;
    public final /* synthetic */ String e;
    public final /* synthetic */ com.aliexpress.component.photopickerv2.activity.d.a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Activity activity, String str, com.aliexpress.component.photopickerv2.activity.d.a aVar) {
        super(0);
        this.d = activity;
        this.e = str;
        this.f = aVar;
    }

    public final void d(Object obj, sf1.f fVar) {
        Bitmap bitmap = (Bitmap) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114566179")) {
            iSurgeon.surgeon$dispatch("114566179", new Object[]{this, bitmap, fVar});
        } else {
            d61.e.b().b(new a(this, bitmap));
        }
    }

    public final void h(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-894731523")) {
            iSurgeon.surgeon$dispatch("-894731523", new Object[]{this, drawable});
        }
    }
}
