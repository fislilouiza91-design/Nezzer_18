package gg0;

import android.annotation.SuppressLint;
import android.support.v4.media.session.PlaybackStateCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @SuppressLint({"DefaultLocale"})
    public static String a(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531387253")) {
            return (String) iSurgeon.surgeon$dispatch("-1531387253", new Object[]{Long.valueOf(j12)});
        }
        if (j12 < 0) {
            return "shouldn't be less than zero!";
        }
        if (j12 < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            return String.format("%.3fB", Double.valueOf(j12));
        }
        if (j12 < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            return String.format("%.3fKB", Double.valueOf(j12 / 1024.0d));
        }
        return j12 < 1073741824 ? String.format("%.3fMB", Double.valueOf(j12 / 1048576.0d)) : String.format("%.3fGB", Double.valueOf(j12 / 1.073741824E9d));
    }
}
