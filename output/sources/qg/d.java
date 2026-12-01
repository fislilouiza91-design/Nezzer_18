package qg;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends AsyncTask<Void, Bitmap, Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f66466a;

    public d(e eVar) {
        this.f66466a = eVar;
    }

    @Override // android.os.AsyncTask
    public final Bitmap doInBackground(Void[] voidArr) {
        Void[] voidArr2 = voidArr;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-696570630") ? (Bitmap) iSurgeon.surgeon$dispatch("-696570630", new Object[]{this, voidArr2}) : zi.c.a(this.f66466a.f66467d);
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "836798968")) {
            iSurgeon.surgeon$dispatch("836798968", new Object[]{this, bitmap2});
        } else {
            e.b(this.f66466a, bitmap2);
        }
    }
}
