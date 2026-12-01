package lib.android.paypal.com.magnessdk;

import android.content.Context;
import androidx.annotation.NonNull;
import com.alibaba.ability.result.ExecuteError;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams;
import com.aliexpress.module.message.service.IMessageService;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.taobao.accs.common.Constants;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.File;
import org.android.agoo.common.Config;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c {

    public enum a {
        AUDIT_KEY("audit"),
        FEATURE("type"),
        PAYLOAD("payload"),
        SENSOR_TYPE("t"),
        SENSOR_PAYLOAD("p");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60796a;

        a(String str) {
            this.f60796a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f60796a;
        }
    }

    /* JADX INFO: renamed from: lib.android.paypal.com.magnessdk.c$b$a, reason: case insensitive filesystem */
    public enum EnumC1167a {
        MOBILE("MOBILE"),
        WIFI("WIFI"),
        VPN("VPN"),
        BLUETOOTH("Bluetooth Tethering"),
        WIFI_AWARE("WIFI AWARE"),
        LOWPAN("LOW PAN"),
        ETHERNET("Ethernet");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60805a;

        EnumC1167a(String str) {
            this.f60805a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f60805a;
        }
    }

    public enum b {
        EXCEPTION("Network Setup Exception, Check PPNetworkEnvironment for details");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60808a;

        b(String str) {
            this.f60808a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f60808a;
        }
    }

    /* JADX INFO: renamed from: lib.android.paypal.com.magnessdk.c$b$c, reason: collision with other inner class name */
    public enum EnumC0739c {
        CMID_EXCEPTION_MESSAGE("PayPal-Client-Metadata-Id exceeds the maximum length allowed. This is your own unique identifier for the payload. If you do not pass in this value, a new PayPal-Client-Metadata-Id is generated per method call. ***Maximum length: 32 characters***"),
        APPGUID_EXCEPTION_MESSAGE("Application’s Globally Unique Identifier (AppGUID) does not match the criteria, This is a string that identifies the merchant application that sets up Magnes on the mobile device. If the merchant app does not pass an AppGuid, Magnes creates one to identify the app. An AppGuid is an application identifier per-installation; that is, if a new instance of the app is installed on the mobile device, or the app is reinstalled, it will have a new AppGuid.\n ***AppGuid Criteria*** \n   Max length: 36 characters \n   Min Length: 30 characters \n   Regex: Letters, numbers and dashes only \n");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60812a;

        EnumC0739c(String str) {
            this.f60812a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f60812a;
        }
    }

    /* JADX INFO: renamed from: lib.android.paypal.com.magnessdk.c$c, reason: collision with other inner class name */
    public enum EnumC0740c {
        RAMP("ramp"),
        REMOTE("remote");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60816a;

        EnumC0740c(String str) {
            this.f60816a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f60816a;
        }
    }

    public enum d {
        ANDROID_ID("android_id"),
        APP_FIRST_INSTALL_TIME("app_first_install_time"),
        APP_GUID("app_guid"),
        APP_ID(HiAnalyticsConstant.BI_KEY_APP_ID),
        APP_LAST_UPDATE_TIME("app_last_update_time"),
        APP_VERSION(Config.PROPERTY_APP_VERSION),
        COMP_VERSION("comp_version"),
        CONF_URL("conf_url"),
        CPU("cpu"),
        DEVICE_MODEL("device_model"),
        DEVICE_NAME("device_name"),
        DISK("disk"),
        EMULATOR_FLAGS("ef"),
        GSF_ID("gsf_id"),
        IN_TREATMENT("t"),
        IS_EMULATOR("is_emulator"),
        IS_ROOTED("is_rooted"),
        MAC_ADDRS("mac_addrs"),
        MAGNES_GUID("magnes_guid"),
        MAGNES_SOURCE("magnes_source"),
        NOT_COLLECTIBLE_LIST("nc"),
        NOTIF_TOKEN("notif_token"),
        OS_TYPE("os_type"),
        OS_VERSION("os_version"),
        PAYLOAD_TYPE("payload_type"),
        ROOTED_FLAGS("rf"),
        SCREEN("screen"),
        SENSOR_METADATA("smd"),
        SMS_ENABLED("sms_enabled"),
        SOURCE_APP_VERSION("source_app_version"),
        SYSTEM("system"),
        T("t"),
        TOTAL_STORAGE_SPACE("total_storage_space"),
        USER_AGENT("user_agent");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60842a;

        public enum a {
            CORES("cores"),
            MAX_FREQUENCY("maxFreq"),
            MIN_FREQUENCY("minFreq");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f60847a;

            a(String str) {
                this.f60847a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f60847a;
            }
        }

        public enum b {
            TOTAL_SD("total_sd"),
            TOTAL_UD("total");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f60851a;

            b(String str) {
                this.f60851a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f60851a;
            }
        }

        /* JADX INFO: renamed from: lib.android.paypal.com.magnessdk.c$d$c, reason: collision with other inner class name */
        public enum EnumC0741c {
            ANDROID_SDK_BUILD_FOR_X86("Android SDK built for x86"),
            ANDROID_X86("android_x86"),
            ANDY("andy"),
            ANDY_OS("AndyOS"),
            ANDY_OSX("AndyOSX"),
            DRIOD_4X("Driod4X"),
            DROID_4X("Droid4X"),
            GENERIC("generic"),
            GENERIC_X86("generic_x86"),
            GENY_MOTION("Genymotion"),
            GOLDFISH("goldfish"),
            GOODLE_SDK("google_sdk"),
            SDK("sdk"),
            UNKNOWN("unknown"),
            VBOX_86("vbox86"),
            VBOX_86P("vbox86p"),
            RANCHU("ranchu"),
            REMIXEMU("remixemu"),
            TTVM_X86("ttVM_x86");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f60872a;

            EnumC0741c(String str) {
                this.f60872a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f60872a;
            }
        }

        /* JADX INFO: renamed from: lib.android.paypal.com.magnessdk.c$d$d, reason: collision with other inner class name */
        public enum EnumC0742d {
            DENSITY("density"),
            DENSITY_DPI("densityDpi"),
            HEIGHT("height"),
            SCALE("scale"),
            WIDTH("width"),
            X_DPI("xdpi"),
            Y_DPI("ydpi");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f60881a;

            EnumC0742d(String str) {
                this.f60881a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f60881a;
            }
        }

        public enum e {
            FIFO_MAX_EVENT_COUNT("mec"),
            MAX_RANGE("mr"),
            NAME("n"),
            POWER("pwr"),
            RESOLUTION("re"),
            VENDOR(MtopJSBridge.MtopJSParam.V),
            VERSION("ver");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f60890a;

            e(String str) {
                this.f60890a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f60890a;
            }
        }

        public enum f {
            VERSION("version"),
            BOARD("board"),
            BOOTLOADER("bootloader"),
            CPU_ABI1("cpu_abi1"),
            DISPLAY("display"),
            RADIO("radio"),
            FINGERPRINT("fingerprint"),
            HARDWARE("hardware"),
            MANUFACTURER("manufacturer"),
            PRODUCT(IMessageService.FROM_product),
            TIME("time"),
            SYSTEM_TYPE("system_type");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f60904a;

            f(String str) {
                this.f60904a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f60904a;
            }
        }

        d(String str) {
            this.f60842a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f60842a;
        }
    }

    public enum e {
        BASE_STATION_ID("base_station_id"),
        BATTERY("battery"),
        BSSID("bssid"),
        BSSID_ARRAY("bssid_array"),
        C("c"),
        CDMA_NETWORK_ID("cdma_network_id"),
        CDMA_SYSTEM_ID("cdma_system_id"),
        CELL_ID("cell_id"),
        CONF_VERSION("conf_version"),
        CONN_TYPE(Constants.KEY_CONN_TYPE),
        DC_ID("dc_id"),
        DEVICE_ID("device_id"),
        DEVICE_UPTIME("device_uptime"),
        DISK("disk"),
        DS("ds"),
        IP_ADDRESSES("ip_addresses"),
        IP_ADDRS("ip_addrs"),
        IS_DEV_MODE_ON("dmo"),
        KNOWN_APPS("known_apps"),
        LINKER_ID("linker_id"),
        LOCALE_COUNTRY("locale_country"),
        LOCALE_LANG("locale_lang"),
        LOCATION(FirebaseAnalytics.Param.LOCATION),
        LOCATION_AREA_CODE("location_area_code"),
        MEMORY("memory"),
        MG_ID("mg_id"),
        NETWORK_OPERATOR("network_operator"),
        PHONE_TYPE("phone_type"),
        PL("pl"),
        PROXY_SETTING("proxy_setting"),
        RISK_COMP_SESSION_ID("risk_comp_session_id"),
        ROAMING("roaming"),
        SCREEN("screen"),
        SERIAL_NUMBER("serial_number"),
        SIM_OPERATOR_NAME("sim_operator_name"),
        SIM_SERIAL_NUMBER("sim_serial_number"),
        SR("sr"),
        SSID("ssid"),
        SUBSCRIBER_ID("subscriber_id"),
        T("t"),
        TIMESTAMP("timestamp"),
        TZ("tz"),
        TZ_NAME("tz_name"),
        VPN_SETTING("VPN_setting");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60930a;

        public enum a {
            CURRENT("current"),
            LEVEL(FirebaseAnalytics.Param.LEVEL),
            METHOD("method"),
            LOW_POWER("low_power"),
            STATE("state"),
            TEMP("temp"),
            VOLTAGE("voltage");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f60939a;

            a(String str) {
                this.f60939a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f60939a;
            }
        }

        public enum b {
            FREE_SD("free_sd"),
            FREE_UD("free"),
            MOUNTED("mounted");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f60944a;

            b(String str) {
                this.f60944a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f60944a;
            }
        }

        /* JADX INFO: renamed from: lib.android.paypal.com.magnessdk.c$e$c, reason: collision with other inner class name */
        public enum EnumC0743c {
            FREE("free"),
            FREE_RUNTIME("free_runtime"),
            MAX_RUNTIME("max_runtime"),
            TOTAL("total"),
            TOTAL_RUNTIME("total_runtime");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f60951a;

            EnumC0743c(String str) {
                this.f60951a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f60951a;
            }
        }

        e(String str) {
            this.f60930a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f60930a;
        }
    }

    public enum g {
        PRODUCTION("production"),
        STAGE(TLogEventConst.PARAM_UPLOAD_STAGE);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60955a;

        g(String str) {
            this.f60955a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f60955a;
        }
    }

    public enum h {
        NETWORKING("MagnesNetworking");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60958a;

        public enum a {
            HTTP_CONNECT_TIMEOUT(60000),
            HTTP_READ_TIMEOUT(60000),
            READ_BYTE(1024);


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f60963a;

            a(int i12) {
                this.f60963a = i12;
            }

            public int a() {
                return this.f60963a;
            }
        }

        public enum b {
            POST("POST"),
            GET("GET");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f60967a;

            b(String str) {
                this.f60967a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f60967a;
            }
        }

        /* JADX INFO: renamed from: lib.android.paypal.com.magnessdk.c$h$c, reason: collision with other inner class name */
        public enum EnumC0744c {
            GET_REQUEST_STARTED(50),
            GET_REQUEST_ERROR(51),
            GET_REQUEST_SUCCEEDED(52),
            POST_REQUEST_STARTED(53),
            POST_REQUEST_ERROR(54),
            POST_REQUEST_SUCCEEDED(55),
            HTTP_STATUS_FAILED(-1),
            HTTP_STATUS_200(200);


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f60977a;

            EnumC0744c(int i12) {
                this.f60977a = i12;
            }

            public int a() {
                return this.f60977a;
            }

            public static EnumC0744c a(int i12) {
                EnumC0744c enumC0744c = GET_REQUEST_STARTED;
                if (i12 == enumC0744c.a()) {
                    return enumC0744c;
                }
                EnumC0744c enumC0744c2 = GET_REQUEST_ERROR;
                if (i12 == enumC0744c2.a()) {
                    return enumC0744c2;
                }
                EnumC0744c enumC0744c3 = GET_REQUEST_SUCCEEDED;
                if (i12 == enumC0744c3.a()) {
                    return enumC0744c3;
                }
                EnumC0744c enumC0744c4 = POST_REQUEST_STARTED;
                if (i12 == enumC0744c4.a()) {
                    return enumC0744c4;
                }
                EnumC0744c enumC0744c5 = POST_REQUEST_ERROR;
                if (i12 == enumC0744c5.a()) {
                    return enumC0744c5;
                }
                EnumC0744c enumC0744c6 = POST_REQUEST_SUCCEEDED;
                if (i12 == enumC0744c6.a()) {
                    return enumC0744c6;
                }
                EnumC0744c enumC0744c7 = HTTP_STATUS_FAILED;
                if (i12 == enumC0744c7.a()) {
                    return enumC0744c7;
                }
                EnumC0744c enumC0744c8 = HTTP_STATUS_200;
                if (i12 == enumC0744c8.a()) {
                    return enumC0744c8;
                }
                return null;
            }
        }

        public enum d {
            AUDIT_JSON_URL("https://c.paypal.com/r/v1/device/mg-audit"),
            DEVICE_INFO_URL("https://c.paypal.com/r/v1/device/client-metadata"),
            PRODUCTION_BEACON_URL("https://b.stats.paypal.com/counter.cgi"),
            PRODUCTION_JSON_URL("https://c.paypal.com/r/v1/device/mg"),
            RAMP_CONFIG_URL("https://www.paypalobjects.com/rdaAssets/magnes/magnes_android_rac.json"),
            REMOTE_CONFIG_URL("https://www.paypalobjects.com/rdaAssets/magnes/magnes_android_rec.json"),
            SANDBOX_DEVICE_INFO_URL("https://c.sandbox.paypal.com/r/v1/device/client-metadata"),
            SANDBOX_AUDIT_JSON_URL("https://c.sandbox.paypal.com/r/v1/device/mg-audit"),
            SANDBOX_PROD_JSON_URL("https://c.sandbox.paypal.com/r/v1/device/mg-audit");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f60988a;

            d(String str) {
                this.f60988a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f60988a;
            }
        }

        h(String str) {
            this.f60958a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f60958a;
        }
    }

    public enum i {
        OPEN("o"),
        EXCLUDED("e"),
        MIN_VERSION("m"),
        RAMP_THRESHOLD("r"),
        APP_IDS("ai"),
        APP_SOURCES("as"),
        CONF_REFRESH_TIME_KEY("cr_ti");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60997a;

        i(String str) {
            this.f60997a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f60997a;
        }
    }

    public enum j {
        CONF_VERSION("conf_version"),
        CONF_ENDPOINT_URL("endpoint_url"),
        CONF_REFRESH_TIME_KEY("conf_refresh_time_interval"),
        ANDROID_APPS_TO_CHECK("android_apps_to_check"),
        NOT_COLLECTABLE("nc"),
        MG_ID("m"),
        SENSOR_COLLECT_TIME("s");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f61006a;

        j(String str) {
            this.f61006a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f61006a;
        }
    }

    public enum k {
        KNOWN_ROOT_APPS_PACKAGES("com.noshufou.android.su", "com.noshufou.android.su.elite", "eu.chainfire.supersu", "com.koushikdutta.superuser", "com.thirdparty.superuser", "com.yellowes.su", "com.topjohnwu.magisk"),
        SU_PATHS("/data/local/", "/data/local/bin/", "/data/local/xbin/", "/sbin/", "/su/bin/", "/system/bin/", "/system/bin/.ext/", "/system/bin/failsafe/", "/system/sd/xbin/", "/system/usr/we-need-root/", "/system/xbin/", "/system/xbin/daemonsu/", "/system/etc/init.d/99SuperSUDaemon/", "/system/bin/.ext/.su/", "/system/etc/.has_su_daemon/", "/system/etc/.installed_su_daemon/", "/cache/", "/data/", "/dev/");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f61010a;

        public enum a {
            SU("su"),
            BUSYBOX("busybox"),
            MAGISK("magisk");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f61015a;

            a(String str) {
                this.f61015a = str;
            }

            @Override // java.lang.Enum
            @NonNull
            public String toString() {
                return this.f61015a;
            }
        }

        public enum b {
            NUMBER_OF_ROOTED_FLAGS(7),
            IS_TEST_KEYS_FOUND(0),
            IS_SU_FOUND(1),
            IS_SUPER_USER_APK_FOUND(2),
            DETECT_ROOT_MANAGEMENT_APPS(3),
            CHECK_FOR_BINARY_SU(4),
            CHECK_FOR_BINARY_BUSYBOX(5),
            CHECK_FOR_BINARY_MAGISK(6);


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f61025a;

            b(int i12) {
                this.f61025a = i12;
            }

            public int a() {
                return this.f61025a;
            }

            public static b a(int i12) {
                b bVar = IS_TEST_KEYS_FOUND;
                if (i12 == bVar.a()) {
                    return bVar;
                }
                b bVar2 = IS_SU_FOUND;
                if (i12 == bVar2.a()) {
                    return bVar2;
                }
                b bVar3 = IS_SUPER_USER_APK_FOUND;
                if (i12 == bVar3.a()) {
                    return bVar3;
                }
                b bVar4 = DETECT_ROOT_MANAGEMENT_APPS;
                if (i12 == bVar4.a()) {
                    return bVar4;
                }
                b bVar5 = CHECK_FOR_BINARY_SU;
                if (i12 == bVar5.a()) {
                    return bVar5;
                }
                b bVar6 = CHECK_FOR_BINARY_BUSYBOX;
                if (i12 == bVar6.a()) {
                    return bVar6;
                }
                b bVar7 = CHECK_FOR_BINARY_MAGISK;
                if (i12 == bVar7.a()) {
                    return bVar7;
                }
                return null;
            }
        }

        k(String... strArr) {
            this.f61010a = strArr;
        }

        public String[] a() {
            return this.f61010a;
        }
    }

    public enum l {
        AC(Constant.Monitor.C_ACCS_CNT),
        GY("gy"),
        MG("mg");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f61030a;

        l(String str) {
            this.f61030a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f61030a;
        }
    }

    public enum m {
        FLIGHT_TIME("flightTime"),
        TELEMETRY_EVENTS("Events"),
        TYPING_SPEED(BodyFields.TS),
        VIEW_ID("viewId"),
        AUTO_COMPLETE_EVENT("wsac"),
        BACKSPACE_EVENT("wsbs"),
        CUT_EVENT("wsct"),
        PRE_FILLED_EVENT("wspf"),
        REGULAR_TYPING_EVENT("wsrt"),
        FAILED_TO_CONVERT_TO_JSON("Failed to convert to JSON");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f61042a;

        m(String str) {
            this.f61042a = str;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f61042a;
        }
    }

    public enum n {
        TOUCH_EVENT("te"),
        FORCE("f"),
        RADIUS("r"),
        TOUCH_LOCATION_X("x"),
        TOUCH_LOCATION_Y("y"),
        TOUCH_COUNT("tc"),
        START_TIME(SearchPageParams.KEY_ST),
        END_TIME("et"),
        MAXIMUM_PRECISION("10000000d"),
        UNINITIALIZED_TIME("-1000"),
        MAXIMUM_EVENT_COUNT(ExecuteError.parametersNotCorrect),
        MAXIMUM_TIME_ALLOWED("5000"),
        MAXIMUM_TOUCH_COUNT("5");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f61057a;

        n(String str) {
            this.f61057a = str;
        }

        public double a() {
            return Double.parseDouble(this.f61057a);
        }

        public int b() {
            return Integer.parseInt(this.f61057a);
        }

        public long c() {
            return Long.parseLong(this.f61057a);
        }

        @NonNull
        public String d() {
            return this.f61057a;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f61057a;
        }
    }

    public static JSONObject a(Context context, String str) throws Throwable {
        boolean z12 = lib.android.paypal.com.magnessdk.log.a.f61099a;
        try {
            String strD = bx1.a.d(new File(context.getFilesDir(), str.concat("_DATA")));
            if (strD.isEmpty()) {
                return null;
            }
            return new JSONObject(strD);
        } catch (Exception e12) {
            lib.android.paypal.com.magnessdk.log.a.a(c.class, e12);
            return null;
        }
    }

    public static void b(Context context, String str, String str2) throws Throwable {
        boolean z12 = lib.android.paypal.com.magnessdk.log.a.f61099a;
        File file = new File(context.getFilesDir(), str2.concat("_DATA"));
        File file2 = new File(context.getFilesDir(), str2.concat("_TIME"));
        bx1.a.a(file, str);
        bx1.a.a(file2, String.valueOf(System.currentTimeMillis()));
    }

    public static boolean c(@NonNull JSONObject jSONObject, long j12, EnumC0740c enumC0740c) {
        String string;
        if (enumC0740c == EnumC0740c.RAMP) {
            string = i.CONF_REFRESH_TIME_KEY.toString();
        } else {
            string = enumC0740c == EnumC0740c.REMOTE ? j.CONF_REFRESH_TIME_KEY.toString() : "";
        }
        return System.currentTimeMillis() > (jSONObject.optLong(string, 0L) * 1000) + j12;
    }

    public final String d(Context context, String str) {
        boolean z12 = lib.android.paypal.com.magnessdk.log.a.f61099a;
        return bx1.a.d(new File(context.getFilesDir(), str.concat("_TIME")));
    }
}
