package dm1;

import android.content.Context;
import android.os.AsyncTask;
import ax1.f;
import java.io.FileInputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends AsyncTask<Context, Integer, Boolean> {
    @Override // android.os.AsyncTask
    public final Boolean doInBackground(Context[] contextArr) {
        FileInputStream fileInputStreamH;
        Context[] contextArr2 = contextArr;
        System.currentTimeMillis();
        try {
            fileInputStreamH = a.h(contextArr2[0]);
        } catch (Exception e12) {
            e12.getMessage();
            fileInputStreamH = null;
        }
        System.currentTimeMillis();
        if (fileInputStreamH == null) {
            return Boolean.FALSE;
        }
        f.a(fileInputStreamH);
        return Boolean.TRUE;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Boolean bool) {
        bool.booleanValue();
    }

    @Override // android.os.AsyncTask
    public final void onProgressUpdate(Integer[] numArr) {
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
    }
}
