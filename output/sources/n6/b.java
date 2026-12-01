package n6;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static View a(int i12, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "670621925")) {
            return (View) iSurgeon.surgeon$dispatch("670621925", new Object[]{context, Integer.valueOf(i12)});
        }
        if (i12 <= 0) {
            return null;
        }
        return LayoutInflater.from(context).inflate(i12, (ViewGroup) null);
    }
}
