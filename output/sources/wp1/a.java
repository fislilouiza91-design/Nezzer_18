package wp1;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Typeface f72298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<View, Void> f72299b = new WeakHashMap<>();

    public static Typeface a(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688215148")) {
            return (Typeface) iSurgeon.surgeon$dispatch("1688215148", new Object[]{textView});
        }
        if (f72298a == null) {
            try {
                f72298a = Typeface.createFromAsset(textView.getContext().getApplicationContext().getAssets(), "font/laz_common_icons.ttf");
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        f72299b.put(textView, null);
        return f72298a;
    }

    public static void b(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-900080291")) {
            iSurgeon.surgeon$dispatch("-900080291", new Object[]{textView});
            return;
        }
        WeakHashMap<View, Void> weakHashMap = f72299b;
        weakHashMap.remove(textView);
        if (weakHashMap.size() == 0) {
            f72298a = null;
        }
    }
}
