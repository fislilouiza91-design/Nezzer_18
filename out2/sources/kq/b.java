package kq;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.j;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final long a() {
        Date date;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363632302")) {
            return ((Long) iSurgeon.surgeon$dispatch("1363632302", new Object[0])).longValue();
        }
        String strN = ib0.a.c().n("Floor_Mock_Time", InitSecurityBridge.BLANK_STRING);
        if (TextUtils.isEmpty(strN)) {
            return 0L;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("America/Los_Angeles"));
        try {
            date = simpleDateFormat.parse(strN);
        } catch (ParseException e) {
            e.printStackTrace();
            date = null;
        }
        if (date != null) {
            return date.getTime();
        }
        return 0L;
    }

    @JvmStatic
    @Nullable
    public static final Uri b(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1521684228")) {
            return (Uri) iSurgeon.surgeon$dispatch("1521684228", new Object[]{uri});
        }
        i.f(uri, "uri");
        if (j.a.f()) {
            try {
                if (uri.getQueryParameter("previewTime") == null && a() > 0) {
                    return uri.buildUpon().appendQueryParameter("previewTime", String.valueOf(a())).build();
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return null;
            }
        }
        return null;
    }
}
