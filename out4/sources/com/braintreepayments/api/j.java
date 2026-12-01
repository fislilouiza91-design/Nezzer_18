package com.braintreepayments.api;

import android.database.Cursor;
import android.os.CancellationSignal;
import com.facebook.AuthenticationTokenClaims;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements g {
    public final AnalyticsDatabase_Impl a;
    public final h b;
    public final i c;

    public j(AnalyticsDatabase_Impl analyticsDatabase_Impl) {
        this.a = analyticsDatabase_Impl;
        this.b = new h(analyticsDatabase_Impl);
        this.c = new i(analyticsDatabase_Impl);
    }

    @Override // com.braintreepayments.api.g
    public final void a(f fVar) {
        AnalyticsDatabase_Impl analyticsDatabase_Impl = this.a;
        analyticsDatabase_Impl.assertNotSuspendingTransaction();
        analyticsDatabase_Impl.beginTransaction();
        try {
            this.b.insert(fVar);
            analyticsDatabase_Impl.setTransactionSuccessful();
        } finally {
            analyticsDatabase_Impl.endTransaction();
        }
    }

    @Override // com.braintreepayments.api.g
    public final ArrayList b() throws Throwable {
        androidx.room.l lVar;
        androidx.room.l lVarI = androidx.room.l.i(0, "SELECT * FROM analytics_event");
        AnalyticsDatabase_Impl analyticsDatabase_Impl = this.a;
        analyticsDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = analyticsDatabase_Impl.query(lVarI, (CancellationSignal) null);
        try {
            int iB = n2.a.b(cursorQuery, AuthenticationTokenClaims.JSON_KEY_NAME);
            int iB2 = n2.a.b(cursorQuery, "paypal_context_id");
            int iB3 = n2.a.b(cursorQuery, "link_type");
            int iB4 = n2.a.b(cursorQuery, "timestamp");
            int iB5 = n2.a.b(cursorQuery, "venmo_installed");
            int iB6 = n2.a.b(cursorQuery, "is_vault");
            int iB7 = n2.a.b(cursorQuery, "_id");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                f fVar = new f(cursorQuery.isNull(iB) ? null : cursorQuery.getString(iB), cursorQuery.isNull(iB2) ? null : cursorQuery.getString(iB2), cursorQuery.isNull(iB3) ? null : cursorQuery.getString(iB3), cursorQuery.getLong(iB4), cursorQuery.getInt(iB5) != 0, cursorQuery.getInt(iB6) != 0);
                lVar = lVarI;
                try {
                    fVar.g = cursorQuery.getLong(iB7);
                    arrayList.add(fVar);
                    lVarI = lVar;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery.close();
                    lVar.k();
                    throw th;
                }
            }
            cursorQuery.close();
            lVarI.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            lVar = lVarI;
        }
    }

    @Override // com.braintreepayments.api.g
    public final void c(List<? extends f> list) {
        AnalyticsDatabase_Impl analyticsDatabase_Impl = this.a;
        analyticsDatabase_Impl.assertNotSuspendingTransaction();
        analyticsDatabase_Impl.beginTransaction();
        try {
            this.c.handleMultiple(list);
            analyticsDatabase_Impl.setTransactionSuccessful();
        } finally {
            analyticsDatabase_Impl.endTransaction();
        }
    }
}
