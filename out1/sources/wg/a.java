package wg;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;
import rf1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements com.bumptech.glide.request.f<Drawable> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f16809a;

    public a(b bVar) {
        this.f16809a = bVar;
    }

    public final boolean a(Object obj, Object obj2, j jVar, DataSource dataSource, boolean z10) {
        Drawable drawable = (Drawable) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1020506438")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1020506438", new Object[]{this, drawable, obj2, jVar, dataSource, Boolean.valueOf(z10)})).booleanValue();
        }
        float intrinsicWidth = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        b bVar = this.f16809a;
        int i10 = (int) (bVar.f16810a.getResources().getDisplayMetrics().widthPixels / intrinsicWidth);
        View viewFindViewById = bVar.findViewById(2131363560);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        i.e(layoutParams, "imageContainer.layoutParams");
        layoutParams.height = i10;
        viewFindViewById.setLayoutParams(layoutParams);
        return false;
    }

    public final boolean b(@Nullable GlideException glideException, @Nullable Object obj, @Nullable j<Drawable> jVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827819032")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1827819032", new Object[]{this, glideException, obj, jVar, Boolean.valueOf(z10)})).booleanValue();
        }
        HashMap map = new HashMap();
        map.put(AHESnapshotModel.KEY_ERROR_MSG, i.l(CodeInputView.EMPTY_TEXT, glideException == null ? null : glideException.getMessage()));
        aj1.j.f("Page_Push", "Failed_Load_Img", map);
        return false;
    }
}
