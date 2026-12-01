package rs;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.provider.CalendarContract;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.windvane.plugin.AEPagePlugin;
import java.sql.Date;
import java.util.Calendar;
import java.util.HashMap;
import ke.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, @Nullable AEPagePlugin.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889280705")) {
            iSurgeon.surgeon$dispatch("-889280705", new Object[]{this, activity, str, str2, str3, str4, Integer.valueOf(i), aVar});
            return;
        }
        Calendar calendarB = b(str);
        Calendar calendarB2 = b(str2);
        if (calendarB == null || calendarB2 == null) {
            aVar.a("failed");
            return;
        }
        long timeInMillis = calendarB.getTimeInMillis();
        long timeInMillis2 = calendarB2.getTimeInMillis();
        try {
            ContentResolver contentResolver = activity.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("dtstart", Long.valueOf(timeInMillis));
            contentValues.put("dtend", Long.valueOf(timeInMillis2));
            contentValues.put("title", str3);
            contentValues.put("description", str4);
            contentValues.put("calendar_id", (Long) 1L);
            contentValues.put("eventTimezone", "GMT");
            Uri uriInsert = contentResolver.insert(CalendarContract.Events.CONTENT_URI, contentValues);
            if (uriInsert == null) {
                aVar.a("failed");
                return;
            }
            String lastPathSegment = uriInsert.getLastPathSegment();
            Long lValueOf = lastPathSegment != null ? Long.valueOf(Long.parseLong(lastPathSegment)) : null;
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("minutes", Integer.valueOf(i));
            contentValues2.put("event_id", lValueOf);
            contentValues2.put("method", (Integer) 1);
            contentResolver.insert(CalendarContract.Reminders.CONTENT_URI, contentValues2);
            aVar.b((Object) null);
            HashMap map = new HashMap();
            map.put("addCalendarPlan", "success");
            i.u("addCalendarPlan", map);
        } catch (Exception unused) {
            aVar.a("failed");
        }
    }

    @SuppressLint({"SimpleDateFormat"})
    public final Calendar b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-53734725")) {
            return (Calendar) iSurgeon.surgeon$dispatch("-53734725", new Object[]{this, str});
        }
        Date date = new Date(Long.parseLong(str));
        Calendar calendar = Calendar.getInstance();
        kotlin.jvm.internal.i.e(calendar, "calendar");
        calendar.setTime(date);
        return calendar;
    }
}
