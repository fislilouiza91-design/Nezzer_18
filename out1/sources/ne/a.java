package ne;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.service.utils.l;
import com.ut.device.UTDevice;
import java.util.UUID;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f14885a;

    @Deprecated
    public static String a(ContextWrapper contextWrapper) {
        String deviceId;
        TelephonyManager telephonyManager;
        if (contextWrapper == null || (telephonyManager = (TelephonyManager) contextWrapper.getSystemService("phone")) == null) {
            deviceId = CodeInputView.EMPTY_TEXT;
        } else {
            try {
                deviceId = telephonyManager.getDeviceId();
            } catch (Exception unused) {
                deviceId = CodeInputView.EMPTY_TEXT;
            }
        }
        return TextUtils.isEmpty(deviceId) ? "null" : deviceId;
    }

    public static String b(Context context) {
        String strC = c(context);
        UUID uuidRandomUUID = UUID.randomUUID();
        UUID uuidRandomUUID2 = UUID.randomUUID();
        UUID uuidRandomUUID3 = UUID.randomUUID();
        StringBuilder sbA = b.a(strC);
        sbA.append(uuidRandomUUID.toString());
        sbA.append(uuidRandomUUID2.toString());
        sbA.append(uuidRandomUUID3.toString());
        return UUID.nameUUIDFromBytes(sbA.toString().getBytes()).toString();
    }

    public static String c(Context context) {
        if (f14885a == null) {
            String string = null;
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("AE_DeviceID", 0);
                if (sharedPreferences != null) {
                    string = sharedPreferences.getString("device_id", null);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (!TextUtils.isEmpty(string)) {
                f14885a = string;
                return string;
            }
            try {
                string = UTDevice.getUtdid(context);
            } catch (Exception e11) {
                l.d(CodeInputView.EMPTY_TEXT, e11, new Object[0]);
            }
            if (string == null) {
                synchronized (a.class) {
                    string = UUID.randomUUID().toString();
                }
            }
            if (!TextUtils.isEmpty(string)) {
                try {
                    SharedPreferences.Editor editorEdit = context.getSharedPreferences("AE_DeviceID", 0).edit();
                    editorEdit.putString("device_id", string);
                    editorEdit.apply();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            f14885a = string;
        }
        return f14885a;
    }
}
