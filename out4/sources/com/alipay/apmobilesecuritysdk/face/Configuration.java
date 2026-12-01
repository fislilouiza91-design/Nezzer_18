package com.alipay.apmobilesecuritysdk.face;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Configuration {
    public static final int ENV_MODE_DAILY = 1;
    public static final int ENV_MODE_DEV = 4;
    public static final int ENV_MODE_ONLINE = 0;
    public static final int ENV_MODE_PRE = 2;
    public static final int ENV_MODE_SIT = 3;
    public int envMode;
    public String gateway;
    public List<Header> headers;
    public Locale locale;
    public boolean needUmid;
    public String secret;

    public enum Locale {
        China("China"),
        America("America"),
        Singapore("Singapore"),
        Indonesia("Indonesia"),
        Malaysia("Malaysia"),
        XingHui("XingHui"),
        DefaultSeaIpay("DefaultSeaIpay"),
        VietnamIpay("VietnamIpay"),
        IndonesiaIpay("IndonesiaIpay"),
        MalaysiaIpay("MalaysiaIpay"),
        SingaporeIpay("SingaporeIpay"),
        ThailandIpay("ThailandIpay"),
        PhilippinesIpay("PhilippinesIpay"),
        Ebuckler("Ebuckler"),
        Custom("Custom");

        private String name;

        Locale(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }
    }

    public static Configuration createConfiguration(String str, int i, Map<String, String> map, boolean z, String str2) {
        return createConfiguration(Locale.Custom, str, i, map, z, str2);
    }

    public static Configuration getConfiguration(Locale locale, int i) {
        int i2;
        int i3;
        Locale locale2 = Locale.China;
        if (locale2 != locale) {
            i2 = i;
            i3 = 1;
        } else {
            if (i == 0) {
                return createConfiguration(locale2, "https://mobilegw.alipay.com/mgw.htm", i, null, false, ConnectionServiceManager.TYPE_NONE);
            }
            i2 = i;
            i3 = 1;
            if (i2 == 2) {
                return createConfiguration(locale2, "https://mobilegwpre.alipay.com/mgw.htm", i2, null, false, ConnectionServiceManager.TYPE_NONE);
            }
            if (i2 == 1) {
                return createConfiguration(locale2, "http://mobilegw.stable.alipay.net/mgw.htm", i2, null, false, ConnectionServiceManager.TYPE_NONE);
            }
            if (i2 == 3) {
                return createConfiguration(locale2, "http://mobilegw-1-64.test.alipay.net/mgw.htm", i2, null, false, ConnectionServiceManager.TYPE_NONE);
            }
            if (i2 == 4) {
                return createConfiguration(locale2, "http://mobilegw.aaa.alipay.net/mgw.htm", i2, null, false, ConnectionServiceManager.TYPE_NONE);
            }
        }
        Locale locale3 = Locale.America;
        if (locale3 == locale) {
            if (i2 == 0) {
                return createConfiguration(locale3, "https://iclientgw.alipay.com/igw.htm", i2, null, false, "1");
            }
            if (i2 == 2) {
                return createConfiguration(locale3, "https://iclientgwpre.alipay.com/imgw.htm", i2, null, false, "1");
            }
            if (i2 == 3) {
                return createConfiguration(locale3, "https://iclientgw.test.alipay.net/imgw.htm", i2, null, false, "1");
            }
            if (i2 == i3) {
                return createConfiguration(locale3, "https://iclientgw.stable.alipay.net/imgw.htm", i2, null, false, "1");
            }
            if (i2 == 4) {
                return createConfiguration(locale3, "http://iclientgw-d9767.alipay.net/imgw.htm", i2, null, false, "1");
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale4 = Locale.Singapore;
        if (locale4 == locale) {
            if (i2 == 0) {
                return createConfiguration(locale4, "https://iclientgw-sea.alipay.com/imgw.htm", i2, null, false, "1");
            }
            if (i2 == 2) {
                return createConfiguration(locale4, "https://iclientgwpre.alipay.hk/imgw.htm", i2, null, false, "1");
            }
            if (i2 == 3) {
                return createConfiguration(locale3, "https://iclientgw.test.alipay.net/imgw.htm", i2, null, false, "1");
            }
            if (i2 == i3) {
                return createConfiguration(locale3, "https://iclientgw.stable.alipay.net/imgw.htm", i2, null, false, "1");
            }
            if (i2 == 4) {
                return createConfiguration(locale4, "http://iclientgw-d9767.alipay.net/imgw.htm", i2, null, false, "1");
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale5 = Locale.Indonesia;
        if (locale5 == locale) {
            HashMap map = new HashMap();
            if (i2 == 0) {
                map.put("workspaceid", "prod");
                map.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, "34CC82C280902");
                return createConfiguration(locale5, "https://mgs-gw.saas.dana.id/mgw.htm", i2, map, false, "1");
            }
            if (i2 == 2) {
                map.put("workspaceid", "pre");
                map.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, "34CC82C280902");
                return createConfiguration(locale5, "https://mgs-gw.saas.dana.id/mgw.htm", i2, map, false, "1");
            }
            if (i2 != 4) {
                throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
            }
            map.put("workspaceid", "dev");
            map.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, "34CC82C091732");
            return createConfiguration(locale5, "https://mgs-gw.saas.dana.id/mgw.htm", i2, map, false, "1");
        }
        Locale locale6 = Locale.Malaysia;
        if (locale6 == locale) {
            HashMap map2 = new HashMap();
            if (i2 == 0) {
                map2.put("workspaceid", "PROD");
                map2.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, "34CC82C012158");
                return createConfiguration(locale6, "https://mpaasgw.tngdigital.com.my/mgw.htm", i2, map2, false, null);
            }
            if (i2 == 2) {
                map2.put("workspaceid", "PRE");
                map2.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, "34CC82C012158");
                return createConfiguration(locale6, "https://mpaasgw.tngdigital.com.my/mgw.htm", i2, map2, false, null);
            }
            if (i2 != 4) {
                throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
            }
            map2.put("workspaceid", "malaysia");
            map2.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, "34CC82C091732");
            return createConfiguration(locale6, "http://11.162.236.241/mgw.htm", i2, map2, false, null);
        }
        Locale locale7 = Locale.XingHui;
        if (locale7 == locale) {
            HashMap map3 = new HashMap();
            if (i2 == 0) {
                map3.put("workspaceid", "prod");
                map3.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, "34CC82C211420");
                return createConfiguration(locale7, "https://xhmpaasgw.mybank.cn/mgw.htm", i2, map3, false, "1");
            }
            if (i2 == 2) {
                map3.put("workspaceid", "pre");
                map3.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, "34CC82C211420");
                return createConfiguration(locale7, "http://110.76.58.49/mgw.htm", i2, map3, false, "1");
            }
            if (i2 != 4) {
                throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
            }
            map3.put("workspaceid", "dev");
            map3.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, "34CC82C231735");
            return createConfiguration(locale7, "http://mpaasgw.58cloud.alipay.net/mgw.htm", i2, map3, false, "1");
        }
        Locale locale8 = Locale.Ebuckler;
        if (locale8 == locale) {
            HashMap map4 = new HashMap();
            if (i2 == 0) {
                return createConfiguration(locale8, "https://mobileapi.ebuckler.com/mgw.htm", i2, map4, false, "1");
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale9 = Locale.DefaultSeaIpay;
        if (locale9 == locale) {
            if (i2 == 0) {
                return createConfiguration(locale9, "https://irisk-sea.alipay.com/idevice/igw.htm", i2, null, true, null);
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale10 = Locale.VietnamIpay;
        if (locale10 == locale) {
            if (i2 == 0) {
                return createConfiguration(locale10, "https://irisk-vn-l.alipay.com/idevice/igw.htm", i2, null, true, null);
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale11 = Locale.IndonesiaIpay;
        if (locale11 == locale) {
            if (i2 == 0) {
                return createConfiguration(locale11, "https://irisk-id-l.alipay.com/idevice/igw.htm", i2, null, true, null);
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale12 = Locale.MalaysiaIpay;
        if (locale12 == locale) {
            if (i2 == 0) {
                return createConfiguration(locale12, "https://irisk-my-l.alipay.com/idevice/igw.htm", i2, null, true, null);
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale13 = Locale.SingaporeIpay;
        if (locale13 == locale) {
            if (i2 == 0) {
                return createConfiguration(locale13, "https://irisk-sg-l.alipay.com/idevice/igw.htm", i2, null, true, null);
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale14 = Locale.ThailandIpay;
        if (locale14 == locale) {
            if (i2 == 0) {
                return createConfiguration(locale14, "https://irisk-th-l.alipay.com/idevice/igw.htm", i2, null, true, null);
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale15 = Locale.PhilippinesIpay;
        if (locale15 != locale) {
            throw new IllegalArgumentException("input locale not supporting it, please invoke Configuration.createConfiguration()");
        }
        if (i2 == 0) {
            return createConfiguration(locale15, "https://irisk-ph-l.alipay.com/idevice/igw.htm", i2, null, true, null);
        }
        throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
    }

    private static Configuration createConfiguration(Locale locale, String str, int i, Map<String, String> map, boolean z, String str2) {
        Configuration configuration = new Configuration();
        ArrayList arrayList = new ArrayList();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new BasicHeader(entry.getKey(), entry.getValue()));
            }
        }
        configuration.locale = locale;
        configuration.gateway = str;
        configuration.headers = arrayList;
        configuration.needUmid = z;
        configuration.secret = str2;
        configuration.envMode = i;
        return configuration;
    }
}
