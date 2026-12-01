package o2;

import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import androidx.annotation.RequiresApi;
import java.io.Closeable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b extends Closeable {
    @RequiresApi(api = 16)
    Cursor I(e eVar, CancellationSignal cancellationSignal);

    void U(Object[] objArr) throws SQLException;

    void a();

    void b(String str) throws SQLException;

    boolean c0();

    void e();

    @RequiresApi(api = 16)
    boolean e0();

    void g();

    boolean isOpen();

    f j(String str);

    Cursor l(e eVar);

    Cursor query(String str);

    void t();
}
