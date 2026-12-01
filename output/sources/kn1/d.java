package kn1;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Uri f57885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Bundle f57886b;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public Uri f57887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public Bundle f57888b;

        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-265628982") ? (d) iSurgeon.surgeon$dispatch("-265628982", new Object[]{this}) : new d(this);
        }
    }

    public d(a aVar) {
        this.f57885a = aVar.f57887a;
        this.f57886b = aVar.f57888b;
    }

    @NonNull
    public final Bundle a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "210884753") ? (Bundle) iSurgeon.surgeon$dispatch("210884753", new Object[]{this}) : this.f57886b;
    }

    @NonNull
    public final Uri b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "861326021") ? (Uri) iSurgeon.surgeon$dispatch("861326021", new Object[]{this}) : this.f57885a;
    }
}
