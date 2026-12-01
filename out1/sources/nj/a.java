package nj;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.format.model.FormatDTO;
import com.alibaba.global.format.model.TimeZoneDTO;
import com.alibaba.global.format.model.ZoneNameReplacement;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f14903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f14904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f14905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f14906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f14907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f14908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f14909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f14910h;

    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    public static FormatDTO a(Context context) {
        FormatDTO formatDTO;
        JSONObject object;
        String string;
        qj.a aVar = qj.a.C0183a.f15529a;
        String strA = aVar.a(context);
        String strB = aVar.b(context);
        if (TextUtils.isEmpty(f14903a) || (object = JSON.parseObject(f14903a)) == null) {
            formatDTO = null;
        } else {
            String string2 = object.getString(strA);
            if (TextUtils.isEmpty(string2)) {
                string = object.getString("dateTimeFormatPattern");
            } else {
                JSONObject object2 = JSON.parseObject(string2);
                string = object2 != null ? object2.getString("dateTimeFormatPattern") : CodeInputView.EMPTY_TEXT;
            }
            JSONObject object3 = JSON.parseObject(string);
            if (object3 != null) {
                formatDTO = (FormatDTO) JSON.parseObject(object3.getString("default"), FormatDTO.class);
                FormatDTO formatDTO2 = (FormatDTO) JSON.parseObject(object3.getString(strB), FormatDTO.class);
                if (formatDTO2 != null && formatDTO != null && !formatDTO2.ABBREVIATED.equals(formatDTO.ABBREVIATED)) {
                    formatDTO.ABBREVIATED = formatDTO2.ABBREVIATED;
                }
            } else {
                formatDTO = null;
            }
        }
        return formatDTO == null ? new FormatDTO("MMM d, hh:mm a 'PT'") : formatDTO;
    }

    public static TimeZoneDTO b(Context context) {
        TimeZoneDTO timeZoneDTO = null;
        if (!"true".equals(OrangeConfig.getInstance().getConfig("CLDR_FORMAT_TIME_SWITCH", "enable_local_device_zone", "true"))) {
            if (!TextUtils.isEmpty(f14904b)) {
                String strB = qj.a.C0183a.f15529a.b(context);
                JSONObject object = JSON.parseObject(f14904b);
                if (object != null) {
                    timeZoneDTO = (TimeZoneDTO) JSON.parseObject(object.getString(strB), TimeZoneDTO.class);
                }
            }
            return timeZoneDTO == null ? new TimeZoneDTO("America/Los_Angeles", new ZoneNameReplacement(k.b("en", "'PT'"))) : timeZoneDTO;
        }
        if (!TextUtils.isEmpty(f14905c)) {
            String id = TimeZone.getDefault().getID();
            try {
                JSONObject object2 = JSON.parseObject(f14905c);
                if (object2 != null) {
                    String string = object2.getString(id);
                    if (TextUtils.isEmpty(string)) {
                        timeZoneDTO = new TimeZoneDTO(id, new ZoneNameReplacement(new HashMap()));
                    } else {
                        TimeZoneDTO timeZoneDTO2 = (TimeZoneDTO) JSON.parseObject(string, TimeZoneDTO.class);
                        try {
                            timeZoneDTO2.zoneId = id;
                            timeZoneDTO = timeZoneDTO2;
                        } catch (Exception e10) {
                            e = e10;
                            timeZoneDTO = timeZoneDTO2;
                            e.printStackTrace();
                        }
                    }
                }
            } catch (Exception e11) {
                e = e11;
            }
        }
        return timeZoneDTO == null ? new TimeZoneDTO("America/Los_Angeles", new ZoneNameReplacement(k.b("en", "'PT'"))) : timeZoneDTO;
    }
}
