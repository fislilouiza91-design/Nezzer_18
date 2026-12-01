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
    public static Typeface a;
    public static final WeakHashMap<View, Void> b = new WeakHashMap<>();

    public static Typeface a(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688215148")) {
            return (Typeface) iSurgeon.surgeon$dispatch("1688215148", new Object[]{textView});
        }
        if (a == null) {
            try {
                a = Typeface.createFromAsset(textView.getContext().getApplicationContext().getAssets(), "font/laz_common_icons.ttf");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        b.put(textView, null);
        return a;
    }

    public static void b(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-900080291")) {
            iSurgeon.surgeon$dispatch("-900080291", new Object[]{textView});
            return;
        }
        WeakHashMap<View, Void> weakHashMap = b;
        weakHashMap.remove(textView);
        if (weakHashMap.size() == 0) {
            a = null;
        }
    }
}
