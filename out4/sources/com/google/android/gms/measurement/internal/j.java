package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.aliexpress.w.library.widget.CodeInputView;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgd;
import com.google.android.gms.internal.measurement.zzop;
import com.google.android.gms.internal.measurement.zzpz;
import com.google.android.gms.internal.measurement.zzqu;
import com.google.android.gms.internal.measurement.zzrd;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends c9 {
    public static final String[] f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] g = {FirebaseAnalytics.Param.ORIGIN, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;"};
    public static final String[] i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public final i d;
    public final y8 e;

    public j(m9 m9Var) {
        super(m9Var);
        this.e = new y8(this.a.n);
        this.a.getClass();
        this.d = new i(this, this.a.a);
    }

    @WorkerThread
    public static final void s(ContentValues contentValues, Object obj) {
        com.google.android.gms.common.internal.g.e("value");
        com.google.android.gms.common.internal.g.i(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0124  */
    @WorkerThread
    public final zzac A(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        m9 m9Var = this.b;
        x4 x4Var = this.a;
        com.google.android.gms.common.internal.g.e(str);
        com.google.android.gms.common.internal.g.e(str2);
        g();
        h();
        Cursor cursor = null;
        try {
            cursorQuery = y().query("conditional_properties", new String[]{FirebaseAnalytics.Param.ORIGIN, "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objE = E(cursorQuery, 1);
                    boolean z = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j2 = cursorQuery.getLong(4);
                    o9 o9Var = m9Var.g;
                    o9 o9Var2 = m9Var.g;
                    m9.I(o9Var);
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<zzau> creator = zzau.CREATOR;
                    zzau zzauVar = (zzau) o9Var.x(blob, creator);
                    long j3 = cursorQuery.getLong(6);
                    m9.I(o9Var2);
                    zzau zzauVar2 = (zzau) o9Var2.x(cursorQuery.getBlob(7), creator);
                    long j4 = cursorQuery.getLong(8);
                    long j5 = cursorQuery.getLong(9);
                    m9.I(o9Var2);
                    str3 = str2;
                    try {
                        zzac zzacVar = new zzac(str, str4, new zzlk(str3, j4, objE, str4), j3, z, string2, zzauVar, j2, zzauVar2, j5, (zzau) o9Var2.x(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            p3 p3Var = x4Var.i;
                            x4.k(p3Var);
                            p3Var.f.c(p3.n(str), x4Var.m.f(str3), "Got multiple records for conditional property, expected one");
                        }
                        cursorQuery.close();
                        return zzacVar;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str3 = str2;
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        p3 p3Var2 = x4Var.i;
        x4.k(p3Var2);
        p3Var2.f.d("Error querying conditional property", p3.n(str), x4Var.m.f(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    @WorkerThread
    public final h B(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        x4 x4Var = this.a;
        com.google.android.gms.common.internal.g.e(str);
        g();
        h();
        String[] strArr = {str};
        h hVar = new h();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseY = y();
                Cursor cursorQuery = sQLiteDatabaseY.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.i.b(p3.n(str), "Not updating daily counts, app is not known. appId");
                    cursorQuery.close();
                    return hVar;
                }
                if (cursorQuery.getLong(0) == j2) {
                    hVar.b = cursorQuery.getLong(1);
                    hVar.a = cursorQuery.getLong(2);
                    hVar.c = cursorQuery.getLong(3);
                    hVar.d = cursorQuery.getLong(4);
                    hVar.e = cursorQuery.getLong(5);
                }
                if (z) {
                    hVar.b += j3;
                }
                if (z2) {
                    hVar.a += j3;
                }
                if (z3) {
                    hVar.c += j3;
                }
                if (z4) {
                    hVar.d += j3;
                }
                if (z5) {
                    hVar.e += j3;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(hVar.a));
                contentValues.put("daily_events_count", Long.valueOf(hVar.b));
                contentValues.put("daily_conversions_count", Long.valueOf(hVar.c));
                contentValues.put("daily_error_events_count", Long.valueOf(hVar.d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(hVar.e));
                sQLiteDatabaseY.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return hVar;
            } catch (SQLiteException e) {
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.f.c(p3.n(str), e, "Error updating daily counts. appId");
                if (0 != 0) {
                    cursor.close();
                }
                return hVar;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }

    @WorkerThread
    public final p C(String str, String str2) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        x4 x4Var = this.a;
        com.google.android.gms.common.internal.g.e(str);
        com.google.android.gms.common.internal.g.e(str2);
        g();
        h();
        Cursor cursor = null;
        try {
            cursorQuery = y().query(ProtocolConst.KEY_EVENTS, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    long j3 = cursorQuery.getLong(1);
                    long j4 = cursorQuery.getLong(2);
                    long j5 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    p pVar = new p(str, str2, j2, j3, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j4, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        p3 p3Var = x4Var.i;
                        x4.k(p3Var);
                        p3Var.f.b(p3.n(str), "Got multiple records for event aggregates, expected one. appId");
                    }
                    cursorQuery.close();
                    return pVar;
                } catch (SQLiteException e) {
                    e = e;
                    p3 p3Var2 = x4Var.i;
                    x4.k(p3Var2);
                    p3Var2.f.d("Error querying events. appId", p3.n(str), x4Var.m.d(str2), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        th = th;
        cursor = cursorQuery;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:? A[SYNTHETIC] */
    @WorkerThread
    public final q9 D(String str, String str2) {
        Throwable th;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        x4 x4Var = this.a;
        com.google.android.gms.common.internal.g.e(str);
        com.google.android.gms.common.internal.g.e(str2);
        g();
        h();
        Cursor cursor = null;
        try {
            cursorQuery = y().query("user_attributes", new String[]{"set_timestamp", "value", FirebaseAnalytics.Param.ORIGIN}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    Object objE = E(cursorQuery, 1);
                    if (objE == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        q9 q9Var = new q9(str3, cursorQuery.getString(2), str4, j2, objE);
                        if (cursorQuery.moveToNext()) {
                            p3 p3Var = x4Var.i;
                            x4.k(p3Var);
                            p3Var.f.b(p3.n(str3), "Got multiple records for user property, expected one. appId");
                        }
                        cursorQuery.close();
                        return q9Var;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str3 = str;
                    str4 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
            sQLiteException = e;
        } catch (SQLiteException e3) {
            str3 = str;
            str4 = str2;
            sQLiteException = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        p3 p3Var2 = x4Var.i;
        x4.k(p3Var2);
        p3Var2.f.d("Error querying user property. appId", p3.n(str3), x4Var.m.f(str4), sQLiteException);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    @VisibleForTesting
    @WorkerThread
    public final Object E(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        x4 x4Var = this.a;
        if (type == 0) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type == 4) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.f.a("Loaded invalid blob type value, ignoring it");
            return null;
        }
        p3 p3Var3 = x4Var.i;
        x4.k(p3Var3);
        p3Var3.f.b(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    @WorkerThread
    public final String F() throws Throwable {
        SQLiteException e;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseY = y();
        ?? r1 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseY.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e2) {
                    e = e2;
                    p3 p3Var = this.a.i;
                    x4.k(p3Var);
                    p3Var.f.b(e, "Database error getting next bundle app id");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                r1 = sQLiteDatabaseY;
                th = th;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
    }

    @WorkerThread
    public final List G(String str, String str2, String str3) {
        com.google.android.gms.common.internal.g.e(str);
        g();
        h();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat(CodeInputView.MASK_TEXT));
            sb.append(" and name glob ?");
        }
        return H(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0123  */
    public final List H(String str, String[] strArr) {
        m9 m9Var = this.b;
        x4 x4Var = this.a;
        g();
        h();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseY = y();
                String[] strArr2 = {HiAnalyticsConstant.BI_KEY_APP_ID, FirebaseAnalytics.Param.ORIGIN, AuthenticationTokenClaims.JSON_KEY_NAME, "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"};
                x4Var.getClass();
                cursorQuery = sQLiteDatabaseY.query("conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objE = E(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j2 = cursorQuery.getLong(6);
                    o9 o9Var = m9Var.g;
                    o9 o9Var2 = m9Var.g;
                    m9.I(o9Var);
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<zzau> creator = zzau.CREATOR;
                    zzau zzauVar = (zzau) o9Var.x(blob, creator);
                    long j3 = cursorQuery.getLong(8);
                    m9.I(o9Var2);
                    zzau zzauVar2 = (zzau) o9Var2.x(cursorQuery.getBlob(9), creator);
                    long j4 = cursorQuery.getLong(10);
                    long j5 = cursorQuery.getLong(11);
                    m9.I(o9Var2);
                    arrayList.add(new zzac(string, string2, new zzlk(string3, j4, objE, string2), j3, z, string4, zzauVar, j2, zzauVar2, j5, (zzau) o9Var2.x(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                }
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.f.b(1000, "Read more than the max allowed conditional properties, ignoring extra");
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e) {
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.f.b(e, "Error querying conditional user property value");
                List list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        throw th;
    }

    @WorkerThread
    public final List I(String str) {
        String str2;
        x4 x4Var = this.a;
        com.google.android.gms.common.internal.g.e(str);
        g();
        h();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                x4Var.getClass();
                cursorQuery = y().query("user_attributes", new String[]{AuthenticationTokenClaims.JSON_KEY_NAME, FirebaseAnalytics.Param.ORIGIN, "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                    while (true) {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str3 = string2;
                        long j2 = cursorQuery.getLong(2);
                        Object objE = E(cursorQuery, 3);
                        if (objE == null) {
                            p3 p3Var = x4Var.i;
                            x4.k(p3Var);
                            p3Var.f.b(p3.n(str), "Read invalid user property value, ignoring it. appId");
                            str2 = str;
                        } else {
                            str2 = str;
                            arrayList.add(new q9(str2, str3, string, j2, objE));
                        }
                        try {
                            if (!cursorQuery.moveToNext()) {
                                cursorQuery.close();
                                return arrayList;
                            }
                            str = str2;
                        } catch (SQLiteException e) {
                            e = e;
                        }
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str2 = str;
                }
            } catch (Throwable th) {
                if (0 == 0) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str2 = str;
        }
        p3 p3Var2 = x4Var.i;
        x4.k(p3Var2);
        p3Var2.f.c(p3.n(str2), e, "Error querying user properties. appId");
        List list = Collections.EMPTY_LIST;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011f  */
    @WorkerThread
    public final List J(String str, String str2, String str3) throws Throwable {
        Cursor cursor;
        String str4;
        Cursor cursorQuery;
        x4 x4Var = this.a;
        com.google.android.gms.common.internal.g.e(str);
        g();
        h();
        ArrayList arrayList = new ArrayList();
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str5 = str;
                arrayList2.add(str5);
                StringBuilder sb = new StringBuilder("app_id=?");
                if (!TextUtils.isEmpty(str2)) {
                    arrayList2.add(str2);
                    sb.append(" and origin=?");
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(str3 + CodeInputView.MASK_TEXT);
                    sb.append(" and name glob ?");
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                SQLiteDatabase sQLiteDatabaseY = y();
                String[] strArr2 = {AuthenticationTokenClaims.JSON_KEY_NAME, "set_timestamp", "value", FirebaseAnalytics.Param.ORIGIN};
                String string = sb.toString();
                x4Var.getClass();
                cursorQuery = sQLiteDatabaseY.query("user_attributes", strArr2, string, strArr, null, null, "rowid", "1001");
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                    str4 = str2;
                    while (true) {
                        try {
                            int size = arrayList.size();
                            p3 p3Var = x4Var.i;
                            if (size >= 1000) {
                                x4.k(p3Var);
                                p3Var.f.b(1000, "Read more than the max allowed user properties, ignoring excess");
                                break;
                            }
                            String string2 = cursorQuery.getString(0);
                            long j2 = cursorQuery.getLong(1);
                            Object objE = E(cursorQuery, 2);
                            String string3 = cursorQuery.getString(3);
                            if (objE == null) {
                                try {
                                    x4.k(p3Var);
                                    p3Var.f.d("(2)Read invalid user property value, ignoring it", p3.n(str5), string3, str3);
                                } catch (SQLiteException e) {
                                    e = e;
                                    str4 = string3;
                                    p3 p3Var2 = x4Var.i;
                                    x4.k(p3Var2);
                                    p3Var2.f.d("(2)Error querying user properties", p3.n(str), str4, e);
                                    List list = Collections.EMPTY_LIST;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    return list;
                                }
                            } else {
                                arrayList.add(new q9(str5, string3, string2, j2, objE));
                            }
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            str5 = str;
                            str4 = string3;
                        } catch (SQLiteException e2) {
                            e = e2;
                        }
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (SQLiteException e3) {
                    e = e3;
                    str4 = str2;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            str4 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    public final void K() {
        h();
        y().beginTransaction();
    }

    @WorkerThread
    public final void L() {
        h();
        y().endTransaction();
    }

    @VisibleForTesting
    @WorkerThread
    public final void M(ArrayList arrayList) {
        g();
        h();
        com.google.android.gms.common.internal.g.i(arrayList);
        if (arrayList.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        }
        x4 x4Var = this.a;
        if (x4Var.a.getDatabasePath("google_app_measurement.db").exists()) {
            String strB = android.taobao.windvane.extra.uc.i.b("(", TextUtils.join(Constants.Symbol.COMMA, arrayList), ")");
            if (t("SELECT COUNT(1) FROM queue WHERE rowid IN " + strB + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.i.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                y().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + strB + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e) {
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.f.b(e, "Error incrementing retry count. error");
            }
        }
    }

    @WorkerThread
    public final void N() {
        g();
        h();
        x4 x4Var = this.a;
        if (x4Var.a.getDatabasePath("google_app_measurement.db").exists()) {
            m9 m9Var = this.b;
            long jA = m9Var.i.e.a();
            x4Var.n.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > ((Long) g3.z.a(null)).longValue()) {
                m9Var.i.e.b(jElapsedRealtime);
                g();
                h();
                if (x4Var.a.getDatabasePath("google_app_measurement.db").exists()) {
                    SQLiteDatabase sQLiteDatabaseY = y();
                    x4Var.n.getClass();
                    int iDelete = sQLiteDatabaseY.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) g3.E.a(null)).longValue())});
                    if (iDelete > 0) {
                        p3 p3Var = x4Var.i;
                        x4.k(p3Var);
                        p3Var.n.b(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    @WorkerThread
    public final void k(String str, String str2) {
        com.google.android.gms.common.internal.g.e(str);
        com.google.android.gms.common.internal.g.e(str2);
        g();
        h();
        try {
            y().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            x4 x4Var = this.a;
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.d("Error deleting user property. appId", p3.n(str), x4Var.m.f(str2), e);
        }
    }

    @WorkerThread
    public final void l() {
        h();
        y().setTransactionSuccessful();
    }

    @WorkerThread
    public final void m(t5 t5Var) {
        g();
        h();
        String strJ = t5Var.J();
        com.google.android.gms.common.internal.g.i(strJ);
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, strJ);
        contentValues.put("app_instance_id", t5Var.K());
        contentValues.put("gmp_app_id", t5Var.a());
        x4 x4Var = t5Var.a;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.g();
        contentValues.put("resettable_device_id_hash", t5Var.e);
        v4 v4Var2 = x4Var.j;
        x4.k(v4Var2);
        v4Var2.g();
        contentValues.put("last_bundle_index", Long.valueOf(t5Var.g));
        v4 v4Var3 = x4Var.j;
        x4.k(v4Var3);
        v4Var3.g();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(t5Var.h));
        v4 v4Var4 = x4Var.j;
        x4.k(v4Var4);
        v4Var4.g();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(t5Var.i));
        contentValues.put("app_version", t5Var.L());
        v4 v4Var5 = x4Var.j;
        x4.k(v4Var5);
        v4Var5.g();
        contentValues.put("app_store", t5Var.l);
        v4 v4Var6 = x4Var.j;
        x4.k(v4Var6);
        v4Var6.g();
        contentValues.put("gmp_version", Long.valueOf(t5Var.m));
        v4 v4Var7 = x4Var.j;
        x4.k(v4Var7);
        v4Var7.g();
        contentValues.put("dev_cert_hash", Long.valueOf(t5Var.n));
        v4 v4Var8 = x4Var.j;
        x4.k(v4Var8);
        v4Var8.g();
        contentValues.put("measurement_enabled", Boolean.valueOf(t5Var.o));
        v4 v4Var9 = x4Var.j;
        x4.k(v4Var9);
        v4Var9.g();
        contentValues.put("day", Long.valueOf(t5Var.y));
        v4 v4Var10 = x4Var.j;
        x4.k(v4Var10);
        v4Var10.g();
        contentValues.put("daily_public_events_count", Long.valueOf(t5Var.z));
        x4.k(v4Var10);
        v4Var10.g();
        contentValues.put("daily_events_count", Long.valueOf(t5Var.A));
        x4.k(v4Var10);
        v4Var10.g();
        contentValues.put("daily_conversions_count", Long.valueOf(t5Var.B));
        v4 v4Var11 = x4Var.j;
        x4.k(v4Var11);
        v4Var11.g();
        contentValues.put("config_fetched_time", Long.valueOf(t5Var.G));
        v4 v4Var12 = x4Var.j;
        x4.k(v4Var12);
        v4Var12.g();
        contentValues.put("failed_config_fetch_time", Long.valueOf(t5Var.H));
        contentValues.put("app_version_int", Long.valueOf(t5Var.F()));
        contentValues.put("firebase_instance_id", t5Var.M());
        x4.k(v4Var10);
        v4Var10.g();
        contentValues.put("daily_error_events_count", Long.valueOf(t5Var.C));
        x4.k(v4Var10);
        v4Var10.g();
        contentValues.put("daily_realtime_events_count", Long.valueOf(t5Var.D));
        x4.k(v4Var10);
        v4Var10.g();
        contentValues.put("health_monitor_sample", t5Var.E);
        v4 v4Var13 = x4Var.j;
        x4.k(v4Var13);
        v4Var13.g();
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(t5Var.D()));
        contentValues.put("admob_app_id", t5Var.H());
        contentValues.put("dynamite_version", Long.valueOf(t5Var.G()));
        v4 v4Var14 = x4Var.j;
        x4.k(v4Var14);
        v4Var14.g();
        contentValues.put("session_stitching_token", t5Var.u);
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(t5Var.E()));
        v4 v4Var15 = x4Var.j;
        x4.k(v4Var15);
        v4Var15.g();
        contentValues.put("target_os_version", Long.valueOf(t5Var.w));
        v4 v4Var16 = x4Var.j;
        x4.k(v4Var16);
        v4Var16.g();
        contentValues.put("session_stitching_token_hash", Long.valueOf(t5Var.x));
        v4 v4Var17 = x4Var.j;
        x4.k(v4Var17);
        v4Var17.g();
        ArrayList arrayList = t5Var.t;
        x4 x4Var2 = this.a;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                p3 p3Var = x4Var2.i;
                x4.k(p3Var);
                p3Var.i.b(strJ, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(Constants.Symbol.COMMA, arrayList));
            }
        }
        zzop.zzc();
        f fVar = x4Var2.g;
        p3 p3Var2 = x4Var2.i;
        if (fVar.o(null, g3.h0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        try {
            SQLiteDatabase sQLiteDatabaseY = y();
            if (sQLiteDatabaseY.update("apps", contentValues, "app_id = ?", new String[]{strJ}) == 0 && sQLiteDatabaseY.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                x4.k(p3Var2);
                p3Var2.f.b(p3.n(strJ), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e) {
            x4.k(p3Var2);
            p3Var2.f.c(p3.n(strJ), e, "Error storing app. appId");
        }
    }

    @WorkerThread
    public final void n(p pVar) {
        x4 x4Var = this.a;
        com.google.android.gms.common.internal.g.i(pVar);
        g();
        h();
        ContentValues contentValues = new ContentValues();
        String str = pVar.a;
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put(AuthenticationTokenClaims.JSON_KEY_NAME, pVar.b);
        contentValues.put("lifetime_count", Long.valueOf(pVar.c));
        contentValues.put("current_bundle_count", Long.valueOf(pVar.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(pVar.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(pVar.g));
        contentValues.put("last_bundled_day", pVar.h);
        contentValues.put("last_sampled_complex_event_id", pVar.i);
        contentValues.put("last_sampling_rate", pVar.j);
        contentValues.put("current_session_count", Long.valueOf(pVar.e));
        Boolean bool = pVar.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (y().insertWithOnConflict(ProtocolConst.KEY_EVENTS, null, contentValues, 5) == -1) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.f.b(p3.n(str), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.f.c(p3.n(str), e, "Error storing event aggregates. appId");
        }
    }

    public final void o(String str, Long l2, long j2, zzft zzftVar) {
        g();
        h();
        com.google.android.gms.common.internal.g.i(zzftVar);
        com.google.android.gms.common.internal.g.e(str);
        byte[] bArrZzbx = zzftVar.zzbx();
        x4 x4Var = this.a;
        p3 p3Var = x4Var.i;
        p3 p3Var2 = x4Var.i;
        x4.k(p3Var);
        p3Var.n.c(x4Var.m.d(str), Integer.valueOf(bArrZzbx.length), "Saving complex main event, appId, data size");
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrZzbx);
        try {
            if (y().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                x4.k(p3Var2);
                p3Var2.f.b(p3.n(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e) {
            x4.k(p3Var2);
            p3Var2.f.c(p3.n(str), e, "Error storing complex main event. appId");
        }
    }

    @WorkerThread
    public final boolean p(zzac zzacVar) {
        g();
        h();
        String str = zzacVar.zza;
        com.google.android.gms.common.internal.g.i(str);
        q9 q9VarD = D(str, zzacVar.zzc.zzb);
        x4 x4Var = this.a;
        if (q9VarD == null) {
            long jT = t("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            x4Var.getClass();
            if (jT >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put(FirebaseAnalytics.Param.ORIGIN, zzacVar.zzb);
        contentValues.put(AuthenticationTokenClaims.JSON_KEY_NAME, zzacVar.zzc.zzb);
        Object objZza = zzacVar.zzc.zza();
        com.google.android.gms.common.internal.g.i(objZza);
        s(contentValues, objZza);
        contentValues.put("active", Boolean.valueOf(zzacVar.zze));
        contentValues.put("trigger_event_name", zzacVar.zzf);
        contentValues.put("trigger_timeout", Long.valueOf(zzacVar.zzh));
        s9 s9Var = x4Var.l;
        p3 p3Var = x4Var.i;
        x4.i(s9Var);
        contentValues.put("timed_out_event", s9.W(zzacVar.zzg));
        contentValues.put("creation_timestamp", Long.valueOf(zzacVar.zzd));
        s9 s9Var2 = x4Var.l;
        x4.i(s9Var2);
        contentValues.put("triggered_event", s9.W(zzacVar.zzi));
        contentValues.put("triggered_timestamp", Long.valueOf(zzacVar.zzc.zzc));
        contentValues.put("time_to_live", Long.valueOf(zzacVar.zzj));
        x4.i(s9Var2);
        contentValues.put("expired_event", s9.W(zzacVar.zzk));
        try {
            if (y().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            x4.k(p3Var);
            p3Var.f.b(p3.n(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e) {
            x4.k(p3Var);
            p3Var.f.c(p3.n(str), e, "Error storing conditional user property");
            return true;
        }
    }

    @WorkerThread
    public final boolean q(q9 q9Var) {
        g();
        h();
        String str = q9Var.a;
        String str2 = q9Var.c;
        q9 q9VarD = D(str, str2);
        x4 x4Var = this.a;
        String str3 = q9Var.b;
        if (q9VarD == null) {
            if (s9.S(str2)) {
                if (t("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= Math.max(Math.min(x4Var.g.j(str, g3.H), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str2)) {
                long jT = t("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str3});
                x4Var.getClass();
                if (jT >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put(FirebaseAnalytics.Param.ORIGIN, str3);
        contentValues.put(AuthenticationTokenClaims.JSON_KEY_NAME, str2);
        contentValues.put("set_timestamp", Long.valueOf(q9Var.d));
        s(contentValues, q9Var.e);
        try {
            if (y().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.b(p3.n(str), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.f.c(p3.n(str), e, "Error storing user property. appId");
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01e9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public final void r(long j2, long j3, k9 k9Var) throws Throwable {
        String string;
        String str;
        String[] strArr;
        x4 x4Var = this.a;
        ?? r4 = "select app_id, metadata_fingerprint from raw_events where ";
        g();
        h();
        ?? r5 = 0;
        String string2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseY = y();
                try {
                    if (TextUtils.isEmpty(null)) {
                        Cursor cursorRawQuery = sQLiteDatabaseY.rawQuery("select app_id, metadata_fingerprint from raw_events where " + (j3 != -1 ? "rowid <= ? and " : "") + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", j3 != -1 ? new String[]{String.valueOf(j3), String.valueOf(j2)} : new String[]{String.valueOf(j2)});
                        if (!cursorRawQuery.moveToFirst()) {
                            cursorRawQuery.close();
                            return;
                        } else {
                            string2 = cursorRawQuery.getString(0);
                            string = cursorRawQuery.getString(1);
                            cursorRawQuery.close();
                        }
                    } else {
                        Cursor cursorRawQuery2 = sQLiteDatabaseY.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (j3 != -1 ? " and rowid <= ?" : "") + " order by rowid limit 1;", j3 != -1 ? new String[]{null, String.valueOf(j3)} : new String[]{null});
                        if (!cursorRawQuery2.moveToFirst()) {
                            cursorRawQuery2.close();
                            return;
                        } else {
                            string = cursorRawQuery2.getString(0);
                            cursorRawQuery2.close();
                        }
                    }
                    Cursor cursorQuery = sQLiteDatabaseY.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{string2, string}, null, null, "rowid", "2");
                    if (!cursorQuery.moveToFirst()) {
                        p3 p3Var = x4Var.i;
                        x4.k(p3Var);
                        p3Var.f.b(p3.n(string2), "Raw event metadata record is missing. appId");
                        cursorQuery.close();
                        return;
                    }
                    try {
                        zzgd zzgdVar = (zzgd) ((zzgc) o9.A(zzgd.zzu(), cursorQuery.getBlob(0))).zzaD();
                        if (cursorQuery.moveToNext()) {
                            p3 p3Var2 = x4Var.i;
                            x4.k(p3Var2);
                            p3Var2.i.b(p3.n(string2), "Get multiple raw event metadata records, expected one. appId");
                        }
                        cursorQuery.close();
                        com.google.android.gms.common.internal.g.i(zzgdVar);
                        k9Var.a = zzgdVar;
                        if (j3 != -1) {
                            str = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                            strArr = new String[]{string2, string, String.valueOf(j3)};
                        } else {
                            str = "app_id = ? and metadata_fingerprint = ?";
                            strArr = new String[]{string2, string};
                        }
                        Cursor cursorQuery2 = sQLiteDatabaseY.query("raw_events", new String[]{"rowid", AuthenticationTokenClaims.JSON_KEY_NAME, "timestamp", "data"}, str, strArr, null, null, "rowid", null);
                        if (!cursorQuery2.moveToFirst()) {
                            p3 p3Var3 = x4Var.i;
                            x4.k(p3Var3);
                            p3Var3.i.b(p3.n(string2), "Raw event data disappeared while in transaction. appId");
                            cursorQuery2.close();
                            return;
                        }
                        do {
                            long j4 = cursorQuery2.getLong(0);
                            try {
                                zzfs zzfsVar = (zzfs) o9.A(zzft.zze(), cursorQuery2.getBlob(3));
                                zzfsVar.zzi(cursorQuery2.getString(1));
                                zzfsVar.zzm(cursorQuery2.getLong(2));
                                if (!k9Var.a((zzft) zzfsVar.zzaD(), j4)) {
                                    cursorQuery2.close();
                                    return;
                                }
                            } catch (IOException e) {
                                p3 p3Var4 = x4Var.i;
                                x4.k(p3Var4);
                                p3Var4.f.c(p3.n(string2), e, "Data loss. Failed to merge raw event. appId");
                            }
                        } while (cursorQuery2.moveToNext());
                        cursorQuery2.close();
                    } catch (IOException e2) {
                        p3 p3Var5 = x4Var.i;
                        x4.k(p3Var5);
                        p3Var5.f.c(p3.n(string2), e2, "Data loss. Failed to merge raw event metadata. appId");
                        cursorQuery.close();
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    p3 p3Var6 = x4Var.i;
                    x4.k(p3Var6);
                    p3Var6.f.c(p3.n(null), e, "Data loss. Error selecting raw event. appId");
                    if (r4 != 0) {
                        r4.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                r5 = "select app_id, metadata_fingerprint from raw_events where ";
                if (r5 != 0) {
                    r5.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            r4 = 0;
        } catch (Throwable th2) {
            th = th2;
            if (r5 != 0) {
                r5.close();
            }
            throw th;
        }
    }

    @WorkerThread
    public final long t(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = y().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e) {
                p3 p3Var = this.a.i;
                x4.k(p3Var);
                p3Var.f.c(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    public final void u(String str, String str2) {
        com.google.android.gms.common.internal.g.e(str);
        com.google.android.gms.common.internal.g.e(str2);
        g();
        h();
        try {
            y().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            x4 x4Var = this.a;
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.d("Error deleting conditional property", p3.n(str), x4Var.m.f(str2), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    @WorkerThread
    public final long v(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = y().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j2;
                }
                long j3 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j3;
            } catch (SQLiteException e) {
                p3 p3Var = this.a.i;
                x4.k(p3Var);
                p3Var.f.c(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    @VisibleForTesting
    @WorkerThread
    public final long w(String str) {
        x4 x4Var = this.a;
        com.google.android.gms.common.internal.g.e(str);
        com.google.android.gms.common.internal.g.e("first_open_count");
        g();
        h();
        SQLiteDatabase sQLiteDatabaseY = y();
        sQLiteDatabaseY.beginTransaction();
        long j2 = 0;
        try {
            try {
                long jV = v("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (jV == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseY.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        p3 p3Var = x4Var.i;
                        x4.k(p3Var);
                        p3Var.f.c(p3.n(str), "first_open_count", "Failed to insert column (got -1). appId");
                        return -1L;
                    }
                    jV = 0;
                    p3 p3Var2 = x4Var.i;
                    x4.k(p3Var2);
                    p3Var2.f.d("Error inserting column. appId", p3.n(str), "first_open_count", e);
                    return j2;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jV));
                    if (sQLiteDatabaseY.update("app2", contentValues2, "app_id = ?", new String[]{str}) != 0) {
                        sQLiteDatabaseY.setTransactionSuccessful();
                        return jV;
                    }
                    p3 p3Var3 = x4Var.i;
                    x4.k(p3Var3);
                    p3Var3.f.c(p3.n(str), "first_open_count", "Failed to update column (got 0). appId");
                    return -1L;
                } catch (SQLiteException e) {
                    e = e;
                    j2 = jV;
                }
            } catch (SQLiteException e2) {
                e = e2;
            }
        } finally {
            sQLiteDatabaseY.endTransaction();
        }
    }

    public final long x(String str) {
        com.google.android.gms.common.internal.g.e(str);
        return v("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    @VisibleForTesting
    @WorkerThread
    public final SQLiteDatabase y() {
        g();
        try {
            return this.d.getWritableDatabase();
        } catch (SQLiteException e) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.i.b(e, "Error opening database");
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0284  */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0266: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:615), block:B:69:0x0266 */
    @WorkerThread
    public final t5 z(String str) {
        Cursor cursorQuery;
        Cursor cursor;
        x4 x4Var = this.a;
        com.google.android.gms.common.internal.g.e(str);
        g();
        h();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = y().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    t5 t5Var = new t5(this.b.l, str);
                    x4 x4Var2 = t5Var.a;
                    t5Var.d(cursorQuery.getString(0));
                    boolean z = true;
                    t5Var.s(cursorQuery.getString(1));
                    t5Var.z(cursorQuery.getString(2));
                    t5Var.w(cursorQuery.getLong(3));
                    t5Var.x(cursorQuery.getLong(4));
                    t5Var.v(cursorQuery.getLong(5));
                    t5Var.f(cursorQuery.getString(6));
                    t5Var.e(cursorQuery.getString(7));
                    t5Var.t(cursorQuery.getLong(8));
                    t5Var.o(cursorQuery.getLong(9));
                    t5Var.y(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    t5Var.n(cursorQuery.getLong(11));
                    t5Var.l(cursorQuery.getLong(12));
                    t5Var.k(cursorQuery.getLong(13));
                    t5Var.i(cursorQuery.getLong(14));
                    t5Var.h(cursorQuery.getLong(15));
                    t5Var.q(cursorQuery.getLong(16));
                    t5Var.g(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    t5Var.r(cursorQuery.getString(18));
                    t5Var.j(cursorQuery.getLong(19));
                    t5Var.m(cursorQuery.getLong(20));
                    t5Var.u(cursorQuery.getString(21));
                    boolean z2 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                    v4 v4Var = x4Var2.j;
                    x4.k(v4Var);
                    v4Var.g();
                    t5Var.F |= t5Var.p != z2;
                    t5Var.p = z2;
                    t5Var.c(cursorQuery.getString(24));
                    t5Var.p(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        t5Var.A(Arrays.asList(cursorQuery.getString(26).split(Constants.Symbol.COMMA, -1)));
                    }
                    zzqu.zzc();
                    boolean zO = x4Var.g.o(str, g3.l0);
                    f fVar = x4Var.g;
                    if (zO || fVar.o(null, g3.j0)) {
                        String string = cursorQuery.getString(28);
                        v4 v4Var2 = x4Var2.j;
                        x4.k(v4Var2);
                        v4Var2.g();
                        t5Var.F |= !com.google.android.gms.internal.fido.h.c(t5Var.u, string);
                        t5Var.u = string;
                    }
                    zzrd.zzc();
                    if (fVar.o(null, g3.m0)) {
                        boolean z3 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                        v4 v4Var3 = x4Var2.j;
                        x4.k(v4Var3);
                        v4Var3.g();
                        boolean z4 = t5Var.F;
                        if (t5Var.v == z3) {
                            z = false;
                        }
                        t5Var.F = z | z4;
                        t5Var.v = z3;
                    }
                    zzpz.zzc();
                    if (fVar.o(null, g3.x0)) {
                        t5Var.C(cursorQuery.getLong(30));
                    }
                    if (fVar.o(null, g3.A0)) {
                        t5Var.B(cursorQuery.getLong(31));
                    }
                    v4 v4Var4 = x4Var2.j;
                    x4.k(v4Var4);
                    v4Var4.g();
                    t5Var.F = false;
                    if (cursorQuery.moveToNext()) {
                        p3 p3Var = x4Var.i;
                        x4.k(p3Var);
                        p3Var.f.b(p3.n(str), "Got multiple records for app, expected one. appId");
                    }
                    cursorQuery.close();
                    return t5Var;
                } catch (SQLiteException e) {
                    e = e;
                    p3 p3Var2 = x4Var.i;
                    x4.k(p3Var2);
                    p3Var2.f.c(p3.n(str), e, "Error querying app. appId");
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.measurement.internal.c9
    public final void j() {
    }
}
