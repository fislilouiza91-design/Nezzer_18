package y40;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.annotation.NonNull;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f73751a;

    public final void a(MediaExtractor mediaExtractor) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171039602")) {
            iSurgeon.surgeon$dispatch("-1171039602", new Object[]{this, mediaExtractor});
            return;
        }
        String str = this.f73751a;
        if (str != null) {
            mediaExtractor.setDataSource(str);
        } else {
            mediaExtractor.setDataSource((Context) null, (Uri) null, (Map<String, String>) null);
        }
    }

    public final void b(MediaMetadataRetriever mediaMetadataRetriever) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "835098251")) {
            iSurgeon.surgeon$dispatch("835098251", new Object[]{this, mediaMetadataRetriever});
            return;
        }
        String str = this.f73751a;
        if (str != null) {
            mediaMetadataRetriever.setDataSource(str);
        } else {
            mediaMetadataRetriever.setDataSource((Context) null, (Uri) null);
        }
    }

    @NonNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-972778509") ? (String) iSurgeon.surgeon$dispatch("-972778509", new Object[]{this}) : a0.b(new StringBuilder("MediaSource{inputPath='"), this.f73751a, "', inputUri=null}");
    }
}
