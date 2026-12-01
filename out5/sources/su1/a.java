package su1;

import android.content.Context;
import androidx.annotation.NonNull;
import com.uploader.export.IUploaderEnvironment;
import com.uploader.export.IUploaderLog;
import com.uploader.export.UploaderGlobal;
import hu1.f;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements hu1.d {
    public static Context d;
    public final IUploaderEnvironment a;
    public final d b;
    public final e c;

    public a(Context context, IUploaderEnvironment iUploaderEnvironment) {
        d dVar = new d();
        dVar.a = 31;
        e eVar = new e();
        eVar.a = new AtomicBoolean(true);
        if (context == null) {
            d = UploaderGlobal.d();
        } else {
            d = context;
        }
        this.a = iUploaderEnvironment;
        this.b = dVar;
        this.c = eVar;
    }

    @Override // hu1.d
    public final IUploaderLog a() {
        return this.b;
    }

    @Override // hu1.d
    public final f b() {
        return this.c;
    }

    @Override // hu1.d
    @NonNull
    public final IUploaderEnvironment getEnvironment() {
        return this.a;
    }
}
