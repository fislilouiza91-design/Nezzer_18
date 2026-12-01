package kn1;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final Uri a;

    @NonNull
    public final Bundle b;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NonNull
        public Uri a;

        @NonNull
        public Bundle b;

        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-265628982") ? (d) iSurgeon.surgeon$dispatch("-265628982", new Object[]{this}) : new d(this);
        }
    }

    public d(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
    }

    @NonNull
    public final Bundle a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "210884753") ? (Bundle) iSurgeon.surgeon$dispatch("210884753", new Object[]{this}) : this.b;
    }

    @NonNull
    public final Uri b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "861326021") ? (Uri) iSurgeon.surgeon$dispatch("861326021", new Object[]{this}) : this.a;
    }
}
