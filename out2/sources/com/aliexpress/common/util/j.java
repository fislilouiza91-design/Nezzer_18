package com.aliexpress.common.util;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.x;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1033929339")) {
            return (String) iSurgeon.surgeon$dispatch("1033929339", new Object[]{str});
        }
        try {
            return new URL(str).getPath();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707308972")) {
            return (String) iSurgeon.surgeon$dispatch("-707308972", new Object[]{str});
        }
        try {
            return new URL(str).getHost();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static HashMap<String, String> c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671228591")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1671228591", new Object[]{str});
        }
        if (str == null) {
            return null;
        }
        if (!str.startsWith("http://m.aliexpress.com/item")) {
            return e(str);
        }
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("productId", str.substring(str.lastIndexOf("/") + 1, str.indexOf(".html")));
            map.putAll(e(str));
            return map;
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            return null;
        }
    }

    public static HashMap<String, String> d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809990819")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-809990819", new Object[]{str});
        }
        if (!x.e(str) && str.contains("&amp;")) {
            str = str.replace("&amp;", "&");
        }
        return c(str);
    }

    public static HashMap<String, String> e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053857537")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-2053857537", new Object[]{str});
        }
        if (str.contains("?")) {
            String[] strArrSplit = str.substring(str.indexOf("?") + 1, str.length()).split("&");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return null;
            }
            HashMap<String, String> map = new HashMap<>(strArrSplit.length);
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split("=");
                if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                }
            }
            return map;
        }
        String[] strArrSplit3 = str.split("&");
        if (strArrSplit3 == null || strArrSplit3.length <= 0) {
            return null;
        }
        HashMap<String, String> map2 = new HashMap<>(strArrSplit3.length);
        for (String str3 : strArrSplit3) {
            String[] strArrSplit4 = str3.split("=");
            if (strArrSplit4 != null && strArrSplit4.length >= 2) {
                map2.put(strArrSplit4[0], strArrSplit4[1]);
            }
        }
        return map2;
    }

    public static HashMap<String, String> f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380665126")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-380665126", new Object[]{str});
        }
        if (str.contains("?")) {
            String[] strArrSplit = str.substring(str.indexOf("?") + 1, str.length()).split("&");
            if (strArrSplit != null && strArrSplit.length > 0) {
                HashMap<String, String> map = new HashMap<>(strArrSplit.length);
                for (String str2 : strArrSplit) {
                    String[] strArrSplit2 = str2.split("=");
                    if (strArrSplit2 != null) {
                        if (strArrSplit2.length >= 2) {
                            map.put(strArrSplit2[0], strArrSplit2[1]);
                        } else if (strArrSplit2.length >= 1) {
                            map.put(strArrSplit2[0], null);
                        }
                    }
                }
                return map;
            }
        } else {
            String[] strArrSplit3 = str.split("&");
            if (strArrSplit3 != null && strArrSplit3.length > 0) {
                HashMap<String, String> map2 = new HashMap<>(strArrSplit3.length);
                for (String str3 : strArrSplit3) {
                    String[] strArrSplit4 = str3.split("=");
                    if (strArrSplit4 != null) {
                        if (strArrSplit4.length >= 2) {
                            map2.put(strArrSplit4[0], strArrSplit4[1]);
                        } else if (strArrSplit4.length >= 1) {
                            map2.put(strArrSplit4[0], null);
                        }
                    }
                }
                return map2;
            }
        }
        return null;
    }

    public static HashMap<String, String> g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1641253663")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1641253663", new Object[]{str});
        }
        if (str == null) {
            return null;
        }
        if (!str.startsWith("http://m.aliexpress.com/item")) {
            return f(str);
        }
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("productId", str.substring(str.lastIndexOf("/") + 1, str.indexOf(".html")));
            map.putAll(f(str));
            return map;
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            return null;
        }
    }

    public static Bundle h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "631810296")) {
            return (Bundle) iSurgeon.surgeon$dispatch("631810296", new Object[]{str});
        }
        if (str.contains("?")) {
            String[] strArrSplit = str.substring(str.indexOf("?") + 1, str.length()).split("&");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return null;
            }
            Bundle bundle = new Bundle(strArrSplit.length);
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split("=");
                if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                    bundle.putString(strArrSplit2[0], strArrSplit2[1]);
                }
            }
            return bundle;
        }
        String[] strArrSplit3 = str.split("&");
        if (strArrSplit3 == null || strArrSplit3.length <= 0) {
            return null;
        }
        Bundle bundle2 = new Bundle(strArrSplit3.length);
        for (String str3 : strArrSplit3) {
            String[] strArrSplit4 = str3.split("=");
            if (strArrSplit4 != null && strArrSplit4.length >= 2) {
                bundle2.putString(strArrSplit4[0], strArrSplit4[1]);
            }
        }
        return bundle2;
    }

    public static void i(FragmentActivity fragmentActivity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "13865758")) {
            iSurgeon.surgeon$dispatch("13865758", new Object[]{fragmentActivity, str});
            return;
        }
        if (fragmentActivity == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("package:" + str));
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        fragmentActivity.startActivity(intent);
    }
}
