package th1;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class i implements n.a, d61.f.a {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override // th1.n.a
    public Object apply(Object obj) {
        long jInsert;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        n nVar = (n) this.a;
        long jSimpleQueryForLong = nVar.n().compileStatement("PRAGMA page_size").simpleQueryForLong() * nVar.n().compileStatement("PRAGMA page_count").simpleQueryForLong();
        e eVar = nVar.d;
        long jE = eVar.e();
        nh1.m mVar = (nh1.m) this.b;
        if (jSimpleQueryForLong >= jE) {
            nVar.k(1L, LogEventDropped.Reason.CACHE_FULL, mVar.g());
            return -1L;
        }
        nh1.j jVar = (nh1.j) this.c;
        Long lR = n.r(sQLiteDatabase, jVar);
        if (lR != null) {
            jInsert = lR.longValue();
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("backend_name", jVar.a);
            contentValues.put(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(wh1.a.a(jVar.c)));
            contentValues.put("next_request_ms", (Integer) 0);
            byte[] bArr = jVar.b;
            if (bArr != null) {
                contentValues.put("extras", Base64.encodeToString(bArr, 0));
            }
            jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        int iD = eVar.d();
        byte[] bArr2 = mVar.d().b;
        boolean z = bArr2.length <= iD;
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("context_id", Long.valueOf(jInsert));
        contentValues2.put("transport_name", mVar.g());
        contentValues2.put("timestamp_ms", Long.valueOf(mVar.e()));
        contentValues2.put("uptime_ms", Long.valueOf(mVar.h()));
        contentValues2.put("payload_encoding", mVar.d().a.a);
        contentValues2.put("code", mVar.c());
        contentValues2.put("num_attempts", (Integer) 0);
        contentValues2.put("inline", Boolean.valueOf(z));
        contentValues2.put("payload", z ? bArr2 : new byte[0]);
        long jInsert2 = sQLiteDatabase.insert(ProtocolConst.KEY_EVENTS, null, contentValues2);
        if (!z) {
            int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) iD));
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i - 1) * iD, Math.min(i * iD, bArr2.length));
                ContentValues contentValues3 = new ContentValues();
                contentValues3.put("event_id", Long.valueOf(jInsert2));
                contentValues3.put("sequence_num", Integer.valueOf(i));
                contentValues3.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues3);
            }
        }
        for (Map.Entry entry : Collections.unmodifiableMap(mVar.b()).entrySet()) {
            ContentValues contentValues4 = new ContentValues();
            contentValues4.put("event_id", Long.valueOf(jInsert2));
            contentValues4.put(AuthenticationTokenClaims.JSON_KEY_NAME, (String) entry.getKey());
            contentValues4.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues4);
        }
        return Long.valueOf(jInsert2);
    }

    public Object run(d61.f.b bVar) {
        zt0.a aVar = (zt0.a) this.c;
        return zt0.b.a((zt0.b.a) this.a, (zt0.b) this.b, aVar, (d61.f.e) bVar);
    }
}
