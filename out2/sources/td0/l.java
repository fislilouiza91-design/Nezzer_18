package td0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static long a;

    public static int a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-56821863")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-56821863", new Object[]{context, Float.valueOf(80.0f)})).intValue();
        }
        if (context == null) {
            return 0;
        }
        return (int) (((double) (80.0f * context.getResources().getDisplayMetrics().density)) + 0.5d);
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147569596")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1147569596", new Object[0])).booleanValue();
        }
        boolean z = System.currentTimeMillis() - a > 300;
        a = System.currentTimeMillis();
        return !z;
    }

    public static void c(FrameLayout frameLayout, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124309017")) {
            iSurgeon.surgeon$dispatch("-124309017", new Object[]{frameLayout, Integer.valueOf(i), Float.valueOf(1.0f)});
            return;
        }
        WeakReference weakReference = new WeakReference(frameLayout);
        if (weakReference.get() != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(i, (int) (i / 1.0f));
            } else {
                if (i != -1) {
                    layoutParams.width = i;
                }
                layoutParams.height = (int) (i / 1.0f);
            }
            ((View) weakReference.get()).setLayoutParams(layoutParams);
        }
    }
}
