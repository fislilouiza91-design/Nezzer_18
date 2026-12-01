package mtopsdk.config.upload;

import anet.channel.session.h;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import com.braintreepayments.api.c3;
import com.taobao.orange.OrangeConfigLocal;
import fx1.c;
import gx1.d;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends d {

    public class a implements Runnable {
        /* JADX WARN: Code duplicated, block: B:103:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:105:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:107:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:11:0x002c  */
        /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x0041  */
        /* JADX WARN: Code duplicated, block: B:18:0x0055 A[Catch: Exception -> 0x0058, TRY_LEAVE, TryCatch #4 {Exception -> 0x0058, blocks: (B:16:0x004f, B:18:0x0055), top: B:103:0x004f }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0071  */
        /* JADX WARN: Code duplicated, block: B:28:0x0099 A[Catch: Exception -> 0x009c, TRY_LEAVE, TryCatch #0 {Exception -> 0x009c, blocks: (B:26:0x0093, B:28:0x0099), top: B:95:0x0093 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:36:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d4 A[Catch: all -> 0x00dc, TryCatch #6 {all -> 0x00dc, blocks: (B:38:0x00d0, B:40:0x00d4, B:43:0x00de), top: B:107:0x00d0 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0121 A[Catch: all -> 0x0155, TryCatch #1 {all -> 0x0155, blocks: (B:50:0x00fd, B:52:0x010d, B:54:0x0113, B:55:0x011b, B:57:0x0121, B:60:0x013b, B:64:0x014f, B:67:0x0157, B:69:0x015f), top: B:97:0x00fd }] */
        /* JADX WARN: Code duplicated, block: B:69:0x015f A[Catch: all -> 0x0155, TRY_LEAVE, TryCatch #1 {all -> 0x0155, blocks: (B:50:0x00fd, B:52:0x010d, B:54:0x0113, B:55:0x011b, B:57:0x0121, B:60:0x013b, B:64:0x014f, B:67:0x0157, B:69:0x015f), top: B:97:0x00fd }] */
        /* JADX WARN: Code duplicated, block: B:77:0x019d A[Catch: all -> 0x01c7, TryCatch #2 {all -> 0x01c7, blocks: (B:75:0x0195, B:77:0x019d, B:79:0x01b7), top: B:99:0x0195 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x01b7 A[Catch: all -> 0x01c7, TRY_LEAVE, TryCatch #2 {all -> 0x01c7, blocks: (B:75:0x0195, B:77:0x019d, B:79:0x01b7), top: B:99:0x0195 }] */
        /* JADX WARN: Code duplicated, block: B:88:0x01f1 A[Catch: all -> 0x021b, TryCatch #5 {all -> 0x021b, blocks: (B:86:0x01e9, B:88:0x01f1, B:90:0x020b), top: B:105:0x01e9 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x020b A[Catch: all -> 0x021b, TRY_LEAVE, TryCatch #5 {all -> 0x021b, blocks: (B:86:0x01e9, B:88:0x01f1, B:90:0x020b), top: B:105:0x01e9 }] */
        /* JADX WARN: Code duplicated, block: B:95:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:97:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:99:0x0195 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:11:0x002c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:69:0x015f, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:79:0x01b7, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:90:0x020b, please report this as an issue */
        @Override // java.lang.Runnable
        public final void run() {
            Map<String, String> configs;
            String config;
            Map map;
            String str;
            String config2;
            List array;
            String config3;
            List array2;
            String str2;
            int i;
            String str3;
            int i2;
            mtopsdk.common.util.d dVarB = mtopsdk.common.util.d.b();
            dVarB.getClass();
            if (c.a != null) {
                try {
                    configs = OrangeConfigLocal.getInstance().getConfigs("mtopsdk_upload_switch");
                } catch (Throwable unused) {
                    configs = null;
                }
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.g("mtopsdk.RemoteConfig", null, "[updateUploadRemoteConfig] uploadConfigItemsMap=" + configs);
                }
                if (configs != null) {
                    str2 = configs.get("segmentRetryTimes");
                    if (c3.e(str2)) {
                        try {
                            i = Integer.parseInt(str2);
                            if (i >= 0) {
                                dVarB.A = i;
                            }
                        } catch (Exception unused2) {
                            TBSdkLog.i("mtopsdk.RemoteConfig", null, "[updateUploadRemoteConfig]parse segmentRetryTimes error,segmentRetryTimesStr=" + str2);
                        }
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            StringBuilder sbA = androidx.appcompat.view.a.a("[updateUploadRemoteConfig]remote segmentRetryTimesStr=", str2, ",segmentRetryTimes=");
                            sbA.append(dVarB.A);
                            TBSdkLog.g("mtopsdk.RemoteConfig", null, sbA.toString());
                        }
                    }
                    str3 = configs.get("uploadThreadNums");
                    if (c3.e(str2)) {
                        try {
                            i2 = Integer.parseInt(str3);
                            if (i2 >= 0) {
                                dVarB.B = i2;
                            }
                        } catch (Exception unused3) {
                            TBSdkLog.i("mtopsdk.RemoteConfig", null, "[updateUploadRemoteConfig]parse uploadThreadNums error,uploadThreadNumsStr=" + str3);
                        }
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            StringBuilder sbA2 = androidx.appcompat.view.a.a("[updateUploadRemoteConfig]remote uploadThreadNumsStr=", str3, ",uploadThreadNums=");
                            sbA2.append(dVarB.B);
                            TBSdkLog.g("mtopsdk.RemoteConfig", null, sbA2.toString());
                        }
                    }
                }
                if (mtopsdk.config.upload.a.a == null) {
                    synchronized (mtopsdk.config.upload.a.class) {
                        try {
                            if (mtopsdk.config.upload.a.a == null) {
                                mtopsdk.config.upload.a.a = new mtopsdk.config.upload.a();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                mtopsdk.config.upload.a.a.getClass();
                config = OrangeConfigLocal.getInstance().getConfig("mtopsdk_upload_switch", "segmentSizeMap", null);
                if (!c3.c(config)) {
                    try {
                        map = (Map) JSON.parseObject(config, new UploadSwitchConfigManager$1(), new Feature[0]);
                        if (map != null && map.size() > 0) {
                            for (Map.Entry entry : map.entrySet()) {
                                str = (String) entry.getKey();
                                Integer num = (Integer) entry.getValue();
                                if (!c3.e(str) && num != null) {
                                    mtopsdk.common.util.d dVarB2 = mtopsdk.common.util.d.b();
                                    int iIntValue = num.intValue();
                                    dVarB2.getClass();
                                    if (!c3.c(str) && iIntValue > 0) {
                                        mtopsdk.common.util.d.a0.put(str, num);
                                    }
                                }
                            }
                            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                                TBSdkLog.g("mtopsdk.UploadSwitchConfigManager", null, "[parseRemoteSegmentSizeMap]  remoteSegmentSizeMap=" + map);
                            }
                        }
                    } catch (Throwable th2) {
                        h.e(th2, new StringBuilder("[parseRemoteSegmentSizeMap]  parse segmentSizeMap configitem key error."), "mtopsdk.UploadSwitchConfigManager", (String) null);
                    }
                }
                config2 = OrangeConfigLocal.getInstance().getConfig("mtopsdk_upload_switch", "useHttpsBizcodeSet", null);
                if (!c3.c(config2)) {
                    try {
                        array = JSON.parseArray(config2, String.class);
                        if (array != null) {
                            mtopsdk.common.util.d.b().J.clear();
                            mtopsdk.common.util.d.b().J.addAll(array);
                            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                                TBSdkLog.g("mtopsdk.UploadSwitchConfigManager", null, "parse useHttpsBizcodeSetStr succeed,useHttpsBizcodeSetStr=" + config2);
                            }
                        }
                    } catch (Throwable th3) {
                        h.e(th3, new StringBuilder("[parseUseHttpsBizCodeSetConfig]parse useHttpsBizcodeSetStr error ---"), "mtopsdk.UploadSwitchConfigManager", (String) null);
                    }
                }
                config3 = OrangeConfigLocal.getInstance().getConfig("mtopsdk_upload_switch", "degradeBizcodeSet", null);
                if (c3.c(config3)) {
                    return;
                }
                try {
                    array2 = JSON.parseArray(config3, String.class);
                    if (array2 != null) {
                        mtopsdk.common.util.d.b().K.clear();
                        mtopsdk.common.util.d.b().K.addAll(array2);
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.UploadSwitchConfigManager", null, "parse degradeBizcodeSets succeed,degradeBizCodeSetStr=" + config3);
                        }
                    }
                } catch (Throwable th4) {
                    TBSdkLog.e("mtopsdk.UploadSwitchConfigManager", null, "[parseDegradeBizCodeSetConfig]parse degradeBizCodeSetStr error ---", th4);
                    return;
                }
            }
            TBSdkLog.i("mtopsdk.SwitchConfigUtil", null, "[getSwitchConfigByGroupName] MtopConfigListener is null");
            configs = null;
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.RemoteConfig", null, "[updateUploadRemoteConfig] uploadConfigItemsMap=" + configs);
            }
            if (configs != null) {
                str2 = configs.get("segmentRetryTimes");
                if (c3.e(str2)) {
                    i = Integer.parseInt(str2);
                    if (i >= 0) {
                        dVarB.A = i;
                    }
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        StringBuilder sbA3 = androidx.appcompat.view.a.a("[updateUploadRemoteConfig]remote segmentRetryTimesStr=", str2, ",segmentRetryTimes=");
                        sbA3.append(dVarB.A);
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, sbA3.toString());
                    }
                }
                str3 = configs.get("uploadThreadNums");
                if (c3.e(str2)) {
                    i2 = Integer.parseInt(str3);
                    if (i2 >= 0) {
                        dVarB.B = i2;
                    }
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        StringBuilder sbA4 = androidx.appcompat.view.a.a("[updateUploadRemoteConfig]remote uploadThreadNumsStr=", str3, ",uploadThreadNums=");
                        sbA4.append(dVarB.B);
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, sbA4.toString());
                    }
                }
            }
            if (mtopsdk.config.upload.a.a == null) {
                synchronized (mtopsdk.config.upload.a.class) {
                    if (mtopsdk.config.upload.a.a == null) {
                        mtopsdk.config.upload.a.a = new mtopsdk.config.upload.a();
                    }
                }
            }
            mtopsdk.config.upload.a.a.getClass();
            config = OrangeConfigLocal.getInstance().getConfig("mtopsdk_upload_switch", "segmentSizeMap", null);
            if (!c3.c(config)) {
                map = (Map) JSON.parseObject(config, new UploadSwitchConfigManager$1(), new Feature[0]);
                if (map != null) {
                    while (r2.hasNext()) {
                        str = (String) entry.getKey();
                        Integer num2 = (Integer) entry.getValue();
                        if (!c3.e(str)) {
                        }
                    }
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.UploadSwitchConfigManager", null, "[parseRemoteSegmentSizeMap]  remoteSegmentSizeMap=" + map);
                    }
                }
            }
            config2 = OrangeConfigLocal.getInstance().getConfig("mtopsdk_upload_switch", "useHttpsBizcodeSet", null);
            if (!c3.c(config2)) {
                array = JSON.parseArray(config2, String.class);
                if (array != null) {
                    mtopsdk.common.util.d.b().J.clear();
                    mtopsdk.common.util.d.b().J.addAll(array);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.UploadSwitchConfigManager", null, "parse useHttpsBizcodeSetStr succeed,useHttpsBizcodeSetStr=" + config2);
                    }
                }
            }
            config3 = OrangeConfigLocal.getInstance().getConfig("mtopsdk_upload_switch", "degradeBizcodeSet", null);
            if (c3.c(config3)) {
                return;
            }
            array2 = JSON.parseArray(config3, String.class);
            if (array2 != null) {
                mtopsdk.common.util.d.b().K.clear();
                mtopsdk.common.util.d.b().K.addAll(array2);
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.g("mtopsdk.UploadSwitchConfigManager", null, "parse degradeBizcodeSets succeed,degradeBizCodeSetStr=" + config3);
                }
            }
        }
    }

    @Override // com.taobao.orange.OrangeConfigListenerV1
    public final void onConfigUpdate(String str, boolean z) {
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.h(logEnable)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("[onConfigUpdate] groupName=");
            sb.append(str);
            sb.append(",fromCache=");
            sb.append(z);
            TBSdkLog.g("mtopsdk.UploadSwitchListener", null, sb.toString());
        }
        e.h(new a());
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.g("mtopsdk.UploadSwitchListener", null, "[onConfigUpdate]submit UploadSwitchConfigBroadcast task to ThreadPool");
        }
    }
}
