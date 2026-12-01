package mj;

import android.content.Context;
import android.text.TextUtils;
import aq0.e;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.format.constants.FormatConstants$PATTERN;
import com.alibaba.global.format.model.FormatDTO;
import com.alibaba.global.format.model.TimeZoneDTO;
import com.alibaba.global.format.model.ZoneNameReplacement;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.orange.OrangeConfig;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f14761b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TimeZoneDTO f14762a;

    /* JADX INFO: renamed from: mj.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0163a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14763a;

        static {
            int[] iArr = new int[FormatConstants$PATTERN.values().length];
            f14763a = iArr;
            try {
                iArr[FormatConstants$PATTERN.NARROW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14763a[FormatConstants$PATTERN.ABBREVIATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14764a = new a();
    }

    public static String c(Context context, String str, ZoneNameReplacement zoneNameReplacement) {
        HashMap<String, String> map = zoneNameReplacement.f10974z;
        String str2 = map.get(qj.a.C0183a.f15529a.a(context));
        if (TextUtils.isEmpty(str2)) {
            str2 = map.get("en");
        }
        return TextUtils.isEmpty(str2) ? str : str.replace("z", str2);
    }

    public final String a(Context context, long j10, FormatConstants$PATTERN formatConstants$PATTERN) throws Throwable {
        String str;
        if (!f14761b) {
            b(context);
        }
        FormatDTO formatDTOA = nj.a.a(context);
        if (this.f14762a == null) {
            this.f14762a = nj.a.b(context);
        }
        String str2 = this.f14762a.zoneId;
        int i10 = C0163a.f14763a[formatConstants$PATTERN.ordinal()];
        if (i10 != 1) {
            str = i10 != 2 ? formatDTOA.ABBREVIATED : formatDTOA.ABBREVIATED;
        } else {
            str = formatDTOA.NARROW;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(c(context, str, this.f14762a.ZoneNameReplacement));
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(str2));
        return simpleDateFormat.format(new Date(j10));
    }

    /* JADX WARN: Code duplicated, block: B:122:0x012b A[EXC_TOP_SPLITTER, PHI: r1 r3
      0x012b: PHI (r1v4 java.io.InputStream) = (r1v3 java.io.InputStream), (r1v5 java.io.InputStream) binds: [B:83:0x0139, B:74:0x0129] A[DONT_GENERATE, DONT_INLINE]
      0x012b: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:83:0x0139, B:74:0x0129] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public final void b(Context context) throws Throwable {
        InputStream inputStreamOpen;
        String strA;
        String strA2;
        InputStream inputStreamOpen2 = null;
        if (!nj.a.f14910h) {
            String customConfig = OrangeConfig.getInstance().getCustomConfig("CLDR_FORMAT_TIME_INDEX", (String) null);
            if (!TextUtils.isEmpty(customConfig)) {
                nj.a.f14910h = true;
                nj.a.f14906d = customConfig;
            }
        }
        String str = nj.a.f14906d;
        String strA3 = CodeInputView.EMPTY_TEXT;
        if (str == null) {
            nj.a.f14910h = false;
            try {
                InputStream inputStreamOpen3 = context.getAssets().open("pattern_index");
                try {
                    strA2 = oj.a.a(inputStreamOpen3);
                    if (inputStreamOpen3 != null) {
                        try {
                            inputStreamOpen3.close();
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        if (inputStreamOpen3 != null) {
                            try {
                                inputStreamOpen3.close();
                            } catch (Throwable th4) {
                                th2.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Exception unused2) {
                strA2 = CodeInputView.EMPTY_TEXT;
            }
            nj.a.f14906d = strA2;
        }
        qj.a aVar = qj.a.C0183a.f15529a;
        String strA4 = aVar.a(context);
        String strA5 = com.aliexpress.framework.base.a.a(strA4, "_", aVar.b(context));
        String str2 = "CLDR_FORMAT_TIME_AE_EN";
        if (!TextUtils.isEmpty(nj.a.f14906d)) {
            String string = JSON.parseObject(nj.a.f14906d).getString("patternIndex");
            String string2 = JSON.parseObject(string).getString(strA5);
            if (TextUtils.isEmpty(string2)) {
                string2 = JSON.parseObject(string).getString(strA4);
            }
            if (!TextUtils.isEmpty(string2)) {
                str2 = string2;
            }
        }
        if (!"true".equals(OrangeConfig.getInstance().getConfig("CLDR_FORMAT_TIME_SWITCH", "enable_new_format_time", "true")) && !nj.a.f14907e) {
            String customConfig2 = OrangeConfig.getInstance().getCustomConfig(str2, (String) null);
            if (!TextUtils.isEmpty(customConfig2)) {
                nj.a.f14903a = customConfig2;
                nj.a.f14907e = true;
            }
        }
        if (nj.a.f14903a == null) {
            nj.a.f14907e = false;
            try {
                inputStreamOpen = context.getAssets().open("format_time");
                try {
                    strA = oj.a.a(inputStreamOpen);
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused3) {
                        }
                    }
                } catch (Exception unused4) {
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused5) {
                        }
                    }
                    strA = CodeInputView.EMPTY_TEXT;
                } catch (Throwable th5) {
                    th = th5;
                    inputStreamOpen2 = inputStreamOpen;
                    if (inputStreamOpen2 != null) {
                        try {
                            inputStreamOpen2.close();
                        } catch (IOException unused6) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused7) {
                inputStreamOpen = null;
            } catch (Throwable th6) {
                th = th6;
            }
            nj.a.f14903a = strA;
        }
        if ("true".equals(OrangeConfig.getInstance().getConfig("CLDR_FORMAT_TIME_SWITCH", "enable_local_device_zone", "true"))) {
            if (!nj.a.f14909g) {
                String customConfig3 = OrangeConfig.getInstance().getCustomConfig("CLDR_FORMAT_TIME_COUNTRY_ZONE_MAP_V2", (String) null);
                if (!TextUtils.isEmpty(customConfig3)) {
                    nj.a.f14905c = customConfig3;
                    nj.a.f14909g = true;
                }
            }
            if (nj.a.f14905c == null) {
                nj.a.f14909g = false;
                try {
                    inputStreamOpen2 = context.getAssets().open("device_zone_map");
                    strA3 = oj.a.a(inputStreamOpen2);
                    if (inputStreamOpen2 != null) {
                        try {
                            inputStreamOpen2.close();
                        } catch (IOException unused8) {
                        }
                    }
                } catch (Exception unused9) {
                    if (inputStreamOpen2 != null) {
                        inputStreamOpen2.close();
                    }
                } catch (Throwable th7) {
                    if (inputStreamOpen2 != null) {
                        try {
                            inputStreamOpen2.close();
                        } catch (IOException unused10) {
                        }
                    }
                    throw th7;
                }
                nj.a.f14905c = strA3;
            }
        } else {
            if (!nj.a.f14908f) {
                String customConfig4 = OrangeConfig.getInstance().getCustomConfig("CLDR_FORMAT_TIME_COUNTRY_ZONE_MAP", (String) null);
                if (!TextUtils.isEmpty(customConfig4)) {
                    nj.a.f14904b = customConfig4;
                    nj.a.f14908f = true;
                }
            }
            if (nj.a.f14904b == null) {
                nj.a.f14908f = false;
                nj.a.f14904b = e.e(context);
            }
        }
        this.f14762a = nj.a.b(context);
        if (nj.a.f14910h) {
            f14761b = true;
        }
    }
}
