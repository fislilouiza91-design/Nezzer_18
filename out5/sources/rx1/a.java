package rx1;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import anet.channel.session.h;
import com.alibaba.fastjson.JSON;
import com.braintreepayments.api.c3;
import com.facebook.m;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.concurrent.Callable;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.deviceid.domain.MtopSysNewDeviceIdRequest;
import mtopsdk.mtop.deviceid.domain.MtopSysNewDeviceIdResponse;
import mtopsdk.mtop.deviceid.domain.MtopSysNewDeviceIdResponseData;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import org.android.agoo.common.Config;
import tx1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements Callable<String> {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ b c;

    public a(b bVar, Context context, String str) {
        this.c = bVar;
        this.a = context;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x022b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0233  */
    /* JADX WARN: Code duplicated, block: B:108:0x0239  */
    /* JADX WARN: Code duplicated, block: B:109:0x0244  */
    /* JADX WARN: Code duplicated, block: B:92:0x020a A[Catch: all -> 0x021e, TRY_LEAVE, TryCatch #8 {all -> 0x021e, blocks: (B:79:0x01d6, B:81:0x01e0, B:90:0x0206, B:92:0x020a, B:87:0x01f1, B:89:0x0200, B:84:0x01e4), top: B:127:0x01d6, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0218 A[Catch: all -> 0x021c, TRY_LEAVE, TryCatch #5 {all -> 0x021c, blocks: (B:93:0x0212, B:95:0x0218), top: B:121:0x0212 }] */
    @Override // java.util.concurrent.Callable
    public final String call() throws Exception {
        String str;
        String string;
        String subscriberId;
        String str2;
        String deviceId;
        String str3;
        Object object;
        BaseOutDo baseOutDo;
        char c;
        char c2;
        Mtop mtopInstance;
        this.c.getClass();
        HashMap map = b.a;
        String str4 = this.b;
        b.a aVar = (b.a) map.get(str4);
        Context context = this.a;
        if (aVar != null && c3.e(aVar.b)) {
            str = aVar.b;
        } else if (context == null) {
            str = null;
        } else {
            mtopsdk.common.util.b.b().getClass();
            String strA = mtopsdk.common.util.b.a(context, "MtopConfigStore", "MTOPSDK_DEVICEID_STORE." + str4, Config.KEY_DEVICE_TOKEN);
            String str5 = "MTOPSDK_DEVICEID_STORE." + str4;
            mtopsdk.common.util.b.b().getClass();
            if ("1".equalsIgnoreCase(mtopsdk.common.util.b.a(context, "MtopConfigStore", str5, "deviceId_created"))) {
                b.a aVar2 = new b.a(null);
                aVar2.b = strA;
                map.put(str4, aVar2);
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.DeviceIDManager", null, m.c("[getLocalDeviceID]get DeviceId from store appkey=", str4, "; deviceId=", strA));
            }
            str = strA;
        }
        String strB = b.b(context);
        if (c3.c(str) || c3.c(strB)) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.DeviceIDManager", null, "[getRemoteDeviceID] called!appkey=" + str4);
            }
            boolean z = c.r.E;
            String strB2 = b.b(context);
            if (z) {
                string = "";
                subscriberId = string;
                str2 = subscriberId;
                deviceId = str2;
            } else {
                String str6 = oy1.a.a;
                if (context == null) {
                    deviceId = null;
                } else {
                    try {
                        deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                        if (deviceId != null) {
                            try {
                                deviceId = deviceId.trim();
                            } catch (Throwable th) {
                                th = th;
                                c = 0;
                                c2 = 1;
                                h.e(th, new StringBuilder("[getOriginalImei]error ---"), "mtopsdk.PhoneInfo", (String) null);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        deviceId = null;
                    }
                }
                c = 0;
                c2 = 1;
                if (context == null) {
                    subscriberId = null;
                } else {
                    try {
                        subscriberId = ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
                        if (subscriberId != null) {
                            try {
                                subscriberId = subscriberId.trim();
                            } catch (Throwable th3) {
                                th = th3;
                                h.e(th, new StringBuilder("[getOriginalImsi]error ---"), "mtopsdk.PhoneInfo", (String) null);
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        subscriberId = null;
                    }
                }
                if (Build.VERSION.SDK_INT > 27) {
                    str2 = null;
                } else {
                    try {
                        Class<?> cls = Class.forName("android.os.SystemProperties");
                        Class<?>[] clsArr = new Class[2];
                        clsArr[c] = String.class;
                        clsArr[c2] = String.class;
                        Method method = cls.getMethod(MtopConnection.REQ_MODE_GET, clsArr);
                        Object[] objArr = new Object[2];
                        objArr[c] = "ro.serialno";
                        objArr[c2] = "unknown";
                        str2 = (String) method.invoke(cls, objArr);
                    } catch (Throwable th5) {
                        h.e(th5, new StringBuilder("[getSerialNum]error ---"), "mtopsdk.PhoneInfo", (String) null);
                        str2 = null;
                    }
                }
                if (context == null) {
                    string = null;
                } else {
                    try {
                        string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                    } catch (Throwable th6) {
                        h.e(th6, new StringBuilder("[getAndroidId]error ---"), "mtopsdk.PhoneInfo", (String) null);
                        string = null;
                    }
                }
            }
            StringBuilder sb = new StringBuilder(64);
            if (c3.e(strB2)) {
                sb.append(strB2);
            }
            if (c3.e(deviceId)) {
                sb.append(deviceId);
            }
            if (c3.e(subscriberId)) {
                sb.append(subscriberId);
            }
            if (c3.c(sb.toString())) {
                TBSdkLog.d("mtopsdk.DeviceIDManager", null, "[getRemoteDeviceID]device_global_id is blank");
                str = null;
            } else {
                MtopSysNewDeviceIdRequest mtopSysNewDeviceIdRequest = new MtopSysNewDeviceIdRequest();
                mtopSysNewDeviceIdRequest.device_global_id = sb.toString();
                mtopSysNewDeviceIdRequest.new_device = true;
                mtopSysNewDeviceIdRequest.c0 = Build.BRAND;
                mtopSysNewDeviceIdRequest.c1 = Build.MODEL;
                mtopSysNewDeviceIdRequest.c2 = deviceId;
                mtopSysNewDeviceIdRequest.c3 = subscriberId;
                mtopSysNewDeviceIdRequest.c4 = "";
                mtopSysNewDeviceIdRequest.c5 = str2;
                mtopSysNewDeviceIdRequest.c6 = string;
                MtopResponse mtopResponseSyncRequest = Mtop.instance("INNER", (Context) null).build((sx1.a) mtopSysNewDeviceIdRequest, (String) null).setBizId(4099).syncRequest();
                if (mtopResponseSyncRequest.isApiSuccess()) {
                    try {
                        byte[] bytedata = mtopResponseSyncRequest.getBytedata();
                        if (bytedata == null || bytedata.length == 0) {
                            TBSdkLog.d("mtopsdk.MtopConvert", null, "[jsonToOutputDO]outputClass is null or jsonData is blank");
                        } else {
                            try {
                                object = JSON.parseObject(new String(bytedata, "UTF-8"), MtopSysNewDeviceIdResponse.class);
                            } catch (Throwable th7) {
                                TBSdkLog.e("mtopsdk.MtopConvert", null, "[jsonToOutputDO]invoke JSON.parseObject error ---Class=".concat(MtopSysNewDeviceIdResponse.class.getName()), th7);
                                object = null;
                            }
                            baseOutDo = (BaseOutDo) object;
                            if (baseOutDo != null) {
                                str3 = ((MtopSysNewDeviceIdResponseData) baseOutDo.getData()).device_id;
                                try {
                                    if (c3.e(str3)) {
                                        b.c(context, str4, str3);
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    h.e(th, new StringBuilder("[getRemoteDeviceID] error ---"), "mtopsdk.DeviceIDManager", (String) null);
                                }
                            } else {
                                str3 = null;
                            }
                        }
                        object = null;
                        baseOutDo = (BaseOutDo) object;
                        if (baseOutDo != null) {
                            str3 = ((MtopSysNewDeviceIdResponseData) baseOutDo.getData()).device_id;
                            if (c3.e(str3)) {
                                b.c(context, str4, str3);
                            }
                        } else {
                            str3 = null;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str3 = null;
                        h.e(th, new StringBuilder("[getRemoteDeviceID] error ---"), "mtopsdk.DeviceIDManager", (String) null);
                        str = str3;
                        if (c3.e(str)) {
                            mtopInstance = Mtop.instance("INNER", (Context) null);
                            if (str != null) {
                                mtopInstance.d.getClass();
                                mtopsdk.xstate.b.f(mtopInstance.c, Config.KEY_DEVICE_TOKEN, str);
                            } else {
                                mtopInstance.getClass();
                            }
                        }
                        return str;
                    }
                } else {
                    str3 = null;
                }
                str = str3;
            }
        }
        if (c3.e(str)) {
            mtopInstance = Mtop.instance("INNER", (Context) null);
            if (str != null) {
                mtopInstance.d.getClass();
                mtopsdk.xstate.b.f(mtopInstance.c, Config.KEY_DEVICE_TOKEN, str);
            } else {
                mtopInstance.getClass();
            }
        }
        return str;
    }
}
