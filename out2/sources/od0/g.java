package od0;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.component.photopickerv2.bean.MimeType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements j2.a.a<Cursor> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public WeakReference<FragmentActivity> a;
    public j2.a b;
    public com.aliexpress.component.photopickerv2.activity.multi.c.d c;
    public boolean d;
    public boolean e;
    public Set<MimeType> f;

    public static g d(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565828911")) {
            return (g) iSurgeon.surgeon$dispatch("-565828911", new Object[]{fragmentActivity});
        }
        g gVar = new g();
        gVar.f = MimeType.ofAll();
        WeakReference<FragmentActivity> weakReference = new WeakReference<>(fragmentActivity);
        gVar.a = weakReference;
        gVar.b = weakReference.get().getSupportLoaderManager();
        return gVar;
    }

    public final void a(@NonNull k2.c<Cursor> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1844666881")) {
            iSurgeon.surgeon$dispatch("1844666881", new Object[]{this, cVar});
        }
    }

    public final void b(@NonNull k2.c cVar, Object obj) {
        int columnIndexOrThrow;
        int iIntValue;
        Cursor cursor = (Cursor) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161646494")) {
            iSurgeon.surgeon$dispatch("-161646494", new Object[]{this, cVar, cursor});
            return;
        }
        FragmentActivity fragmentActivity = this.a.get();
        if (fragmentActivity == null) {
            return;
        }
        ArrayList<ImageSet> arrayList = new ArrayList<>();
        if (!fragmentActivity.isDestroyed() && cursor.moveToFirst() && !cursor.isClosed()) {
            do {
                ImageSet imageSet = new ImageSet();
                imageSet.id = e(cursor, "bucket_id");
                imageSet.name = e(cursor, "bucket_display_name");
                imageSet.coverPath = e(cursor, "uri");
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "556051153")) {
                    iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("556051153", new Object[]{this, cursor, "count"})).intValue();
                } else {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-485835754")) {
                        columnIndexOrThrow = ((Integer) iSurgeon3.surgeon$dispatch("-485835754", new Object[]{this, cursor, "count"})).intValue();
                    } else {
                        try {
                            columnIndexOrThrow = cursor.getColumnIndexOrThrow("count");
                        } catch (Exception unused) {
                            columnIndexOrThrow = -1;
                        }
                    }
                    iIntValue = columnIndexOrThrow != -1 ? cursor.getInt(columnIndexOrThrow) : 0;
                }
                imageSet.count = iIntValue;
                arrayList.add(imageSet);
                if (fragmentActivity.isDestroyed() || !cursor.moveToNext()) {
                    break;
                }
            } while (!cursor.isClosed());
        }
        com.aliexpress.component.photopickerv2.activity.multi.c.d dVar = this.c;
        if (dVar != null) {
            dVar.a(arrayList);
        }
        j2.a aVar = this.b;
        if (aVar != null) {
            aVar.a(1);
        }
    }

    @NonNull
    public final k2.c c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1122507367") ? (k2.c) iSurgeon.surgeon$dispatch("1122507367", new Object[]{this, Integer.valueOf(i), null}) : h.o(this.a.get(), this.f, this.d, this.e);
    }

    public final String e(Cursor cursor, String str) {
        int columnIndexOrThrow;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "156951430")) {
            return (String) iSurgeon.surgeon$dispatch("156951430", new Object[]{this, cursor, str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-485835754")) {
            columnIndexOrThrow = ((Integer) iSurgeon2.surgeon$dispatch("-485835754", new Object[]{this, cursor, str})).intValue();
        } else {
            try {
                columnIndexOrThrow = cursor.getColumnIndexOrThrow(str);
            } catch (Exception unused) {
                columnIndexOrThrow = -1;
            }
        }
        return columnIndexOrThrow != -1 ? cursor.getString(columnIndexOrThrow) : InitSecurityBridge.BLANK_STRING;
    }

    public final void f(com.aliexpress.component.photopickerv2.activity.multi.c.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892773796")) {
            iSurgeon.surgeon$dispatch("892773796", new Object[]{this, dVar});
        } else {
            this.c = dVar;
            this.b.d(1, this);
        }
    }

    public final g g(Set<MimeType> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-197307043")) {
            return (g) iSurgeon.surgeon$dispatch("-197307043", new Object[]{this, set});
        }
        this.f = set;
        for (MimeType mimeType : set) {
            if (MimeType.ofVideo().contains(mimeType)) {
                this.d = true;
            }
            if (MimeType.ofImage().contains(mimeType)) {
                this.e = true;
            }
        }
        return this;
    }
}
