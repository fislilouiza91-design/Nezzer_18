package qg;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends AsyncTask<Void, Bitmap, Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f66465a;

    public c(b bVar) {
        this.f66465a = bVar;
    }

    @Override // android.os.AsyncTask
    public final Bitmap doInBackground(Void[] voidArr) {
        Void[] voidArr2 = voidArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1108950678")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1108950678", new Object[]{this, voidArr2});
        }
        String str = this.f66465a.f66461f;
        if (str == null) {
            return null;
        }
        return zi.c.a(str);
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-838482040")) {
            iSurgeon.surgeon$dispatch("-838482040", new Object[]{this, bitmap2});
            return;
        }
        b bVar = this.f66465a;
        if (bitmap2 != null) {
            bVar.f66462g = bitmap2;
            b.c(bVar, bitmap2);
        }
        bVar.e();
    }
}
