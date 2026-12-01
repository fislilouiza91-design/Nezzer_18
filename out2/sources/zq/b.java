package zq;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.netscene.e;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.j;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final long a() {
        Date date;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1520999679")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1520999679", new Object[0])).longValue();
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
    public static final void b(@Nullable d dVar) {
        com.alibaba.aliexpress.gundam.ocean.netscene.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275967296")) {
            iSurgeon.surgeon$dispatch("-275967296", new Object[]{dVar});
            return;
        }
        if (j.a.f()) {
            String strN = ib0.a.c().n("Floor_Mock_Time", InitSecurityBridge.BLANK_STRING);
            if (TextUtils.isEmpty(strN)) {
                return;
            }
            i.e(strN, "mockTime");
            int iF = w.F(strN, ":", 0, 6);
            try {
                com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = ((e) dVar).rr;
                String strA = (bVar == null || (cVar = bVar.a) == null) ? null : cVar.a("params");
                JSONObject object = TextUtils.isEmpty(strA) ? null : JSON.parseObject(strA);
                if (iF != -1) {
                    String strSubstring = strN.substring(0, iF);
                    i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    dVar.putRequest("debugTime", strSubstring);
                    if (object != null) {
                        String strSubstring2 = strN.substring(0, iF);
                        i.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        object.put("debugTime", strSubstring2);
                    }
                }
                dVar.putRequest("mockCurrentTime", strN);
                if (object != null) {
                    object.put("mockCurrentTime", strN);
                }
                if (a() > 0) {
                    dVar.putRequest("previewTime", String.valueOf(a()));
                    if (object != null) {
                        object.put("previewTime", String.valueOf(a()));
                    }
                    if (object != null) {
                        object.put("debug", "true");
                        dVar.putRequest("params", object.toString());
                    }
                }
            } catch (Exception e) {
                l.d("WXMTopHttpModule", e, new Object[0]);
            }
        }
    }
}
