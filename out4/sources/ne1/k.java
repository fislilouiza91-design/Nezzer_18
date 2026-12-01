package ne1;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final GradientDrawable a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-241602491")) {
            return (GradientDrawable) iSurgeon.surgeon$dispatch("-241602491", new Object[0]);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 8.0f));
        gradientDrawable.setColor(androidx.core.content.res.a.b(com.aidc.immortal.a.a.getResources(), 2131101134, (Resources.Theme) null));
        return gradientDrawable;
    }

    public static final GradientDrawable b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1823385035")) {
            return (GradientDrawable) iSurgeon.surgeon$dispatch("-1823385035", new Object[0]);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 8.0f));
        gradientDrawable.setColor(androidx.core.content.res.a.b(com.aidc.immortal.a.a.getResources(), 2131100718, (Resources.Theme) null));
        return gradientDrawable;
    }
}
