package ob;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.v0;
import androidx.p002lifecycle.z0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15055a = CodeInputView.EMPTY_TEXT;

    public static String N0(Activity activity) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405744259")) {
            return (String) iSurgeon.surgeon$dispatch("-1405744259", new Object[]{activity});
        }
        if (!(activity instanceof FragmentActivity)) {
            return CodeInputView.EMPTY_TEXT;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-115242964")) {
            aVar = (a) iSurgeon2.surgeon$dispatch("-115242964", new Object[]{fragmentActivity});
        } else {
            try {
                aVar = (a) new z0(fragmentActivity).a(a.class);
            } catch (Exception unused) {
                aVar = null;
            }
        }
        return aVar == null ? CodeInputView.EMPTY_TEXT : aVar.f15055a;
    }
}
