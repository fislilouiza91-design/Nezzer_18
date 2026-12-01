package th1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class m implements n.a, d61.f.a {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m(Object obj, Serializable serializable, Object obj2) {
        this.a = obj;
        this.b = serializable;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e A[PHI: r5
      0x002e: PHI (r5v12 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason) = 
      (r5v5 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r5v6 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r5v7 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r5v8 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r5v9 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r5v10 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
     binds: [B:9:0x002c, B:12:0x0036, B:15:0x003f, B:18:0x0048, B:21:0x0051, B:24:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // th1.n.a
    public Object apply(Object obj) {
        HashMap map;
        Cursor cursor = (Cursor) obj;
        n nVar = (n) this.a;
        nVar.getClass();
        while (true) {
            boolean zMoveToNext = cursor.moveToNext();
            map = (HashMap) this.b;
            if (!zMoveToNext) {
                break;
            }
            String string = cursor.getString(0);
            int i = cursor.getInt(1);
            LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
            if (i != reason.getNumber()) {
                LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
                if (i == reason2.getNumber()) {
                    reason = reason2;
                } else {
                    reason2 = LogEventDropped.Reason.CACHE_FULL;
                    if (i == reason2.getNumber()) {
                        reason = reason2;
                    } else {
                        reason2 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
                        if (i == reason2.getNumber()) {
                            reason = reason2;
                        } else {
                            reason2 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
                            if (i == reason2.getNumber()) {
                                reason = reason2;
                            } else {
                                reason2 = LogEventDropped.Reason.INVALID_PAYLOD;
                                if (i == reason2.getNumber()) {
                                    reason = reason2;
                                } else {
                                    reason2 = LogEventDropped.Reason.SERVER_ERROR;
                                    if (i == reason2.getNumber()) {
                                        reason = reason2;
                                    } else {
                                        qh1.a.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(new LogEventDropped(j, reason));
        }
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ph1.a.C0110a c0110a = (ph1.a.C0110a) this.c;
            if (!zHasNext) {
                long jC = nVar.b.c();
                SQLiteDatabase sQLiteDatabaseN = nVar.n();
                sQLiteDatabaseN.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseN.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        ph1.e eVar = new ph1.e(cursorRawQuery.getLong(0), jC);
                        cursorRawQuery.close();
                        sQLiteDatabaseN.setTransactionSuccessful();
                        sQLiteDatabaseN.endTransaction();
                        c0110a.a = eVar;
                        c0110a.c = new ph1.b(new ph1.d(nVar.n().compileStatement("PRAGMA page_size").simpleQueryForLong() * nVar.n().compileStatement("PRAGMA page_count").simpleQueryForLong(), e.a.b));
                        c0110a.d = (String) nVar.e.get();
                        return new ph1.a(c0110a.a, Collections.unmodifiableList(c0110a.b), c0110a.c, c0110a.d);
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    sQLiteDatabaseN.endTransaction();
                    throw th2;
                }
            }
            Map.Entry entry = (Map.Entry) it.next();
            int i2 = ph1.c.c;
            new ArrayList();
            c0110a.b.add(new ph1.c((String) entry.getKey(), Collections.unmodifiableList((List) entry.getValue())));
        }
    }

    public Object run(d61.f.b bVar) {
        return up0.c.b((up0.c) this.a, this.b, (CountDownLatch) this.c, (d61.f.e) bVar);
    }
}
