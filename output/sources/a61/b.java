package a61;

import android.database.Cursor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f248d;

    public b() {
        this.f247c = false;
        this.f248d = "";
        this.f249a = "";
    }

    public b(Cursor cursor) {
        this.f247c = false;
        this.f248d = "";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40141274")) {
            iSurgeon.surgeon$dispatch("40141274", new Object[]{this, cursor});
            return;
        }
        cursor.getInt(0);
        cursor.getString(1);
        cursor.getString(2);
        cursor.getDouble(3);
        cursor.getDouble(4);
        cursor.getLong(5);
        this.f249a = cursor.getString(8);
        cursor.getInt(9);
        this.f250b = cursor.getInt(10);
        cursor.getLong(11);
        if (cursor.isNull(12)) {
            return;
        }
        this.f248d = cursor.getString(12);
    }
}
