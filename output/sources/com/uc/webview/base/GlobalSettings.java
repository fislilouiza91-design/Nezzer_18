package com.uc.webview.base;

import android.text.TextUtils;
import com.uc.webview.base.annotations.Interface;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public class GlobalSettings extends m {
    private static Set<Observer> sObservers = new HashSet();

    @Interface
    public interface Observer {
        void onValueChanged(int i12, String str);
    }

    public static void addObserver(Observer observer) {
        synchronized (sObservers) {
            sObservers.add(observer);
        }
    }

    public static boolean get(int i12, boolean z12) {
        if (i12 >= 0) {
            String[] strArr = KeyIdMap.f49143a;
            if (i12 < 318) {
                try {
                    return Boolean.valueOf(get(i12, Boolean.toString(z12))).booleanValue();
                } catch (Throwable unused) {
                }
            }
        }
        return z12;
    }

    public static boolean getBoolValue(int i12) {
        return get(i12, false);
    }

    public static float getFloatValue(int i12) {
        return get(i12, 0.0f);
    }

    public static int getIntValue(int i12) {
        return get(i12, 0);
    }

    public static String getStringValue(int i12) {
        return get(i12, "");
    }

    public static boolean isAccessible(int i12, String str) {
        if (i12 < 0) {
            return false;
        }
        String[] strArr = KeyIdMap.f49143a;
        if (i12 >= 318) {
            return false;
        }
        return m.sImpl.get().isAccessible(i12, str);
    }

    private static String listToString(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                sb2.append(strTrim);
                sb2.append("^^");
            }
        }
        return sb2.toString();
    }

    public static boolean set(int i12, boolean z12) {
        if (i12 < 0) {
            return false;
        }
        String[] strArr = KeyIdMap.f49143a;
        if (i12 >= 318) {
            return false;
        }
        return setValue(i12, Boolean.toString(z12));
    }

    private static boolean setImpl(int i12, String str) {
        boolean z12 = m.sImpl.get().set(i12, str);
        if (!z12) {
            return z12;
        }
        synchronized (sObservers) {
            try {
                Iterator<Observer> it = sObservers.iterator();
                while (it.hasNext()) {
                    it.next().onValueChanged(i12, str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        StringBuilder sb2 = new StringBuilder("set: ");
        sb2.append(KeyIdMap.f49143a[i12]);
        sb2.append(" = \"");
        int i13 = Log.f49150c;
        if (str != null && str.length() > 6) {
            str = str.substring(0, 6) + "...";
        }
        sb2.append(str);
        sb2.append("\"");
        Log.i("GlobalSettings", sb2.toString());
        return z12;
    }

    public static boolean setValue(int i12, String str) {
        if (i12 >= 0) {
            String[] strArr = KeyIdMap.f49143a;
            if (i12 < 318) {
                int[] iArr = KeyIdMap.f49145c[1];
                if (i12 < iArr[0] || i12 >= iArr[1]) {
                    return setImpl(i12, str);
                }
                try {
                    return set(i12, Integer.valueOf(str).intValue());
                } catch (Throwable unused) {
                    return false;
                }
            }
        }
        return false;
    }

    public static int get(int i12, int i13) {
        if (i12 >= 0) {
            String[] strArr = KeyIdMap.f49143a;
            if (i12 < 318) {
                try {
                    return Integer.valueOf(get(i12, Integer.toString(i13))).intValue();
                } catch (Throwable unused) {
                }
            }
        }
        return i13;
    }

    public static boolean set(int i12, int i13) {
        if (i12 >= 0) {
            String[] strArr = KeyIdMap.f49143a;
            if (i12 < 318) {
                int[] iArr = (int[]) KeyIdMap.f49147e.get(Integer.valueOf(i12));
                if (iArr != null && iArr.length > 0) {
                    int i14 = 0;
                    while (i14 < iArr.length && i13 != iArr[i14]) {
                        i14++;
                    }
                    if (i14 == iArr.length) {
                        Log.e("GlobalSettings", String.format("set %s setting failure, \"%d\" is not one of %s", KeyIdMap.f49143a[i12], Integer.valueOf(i13), Arrays.toString(iArr)));
                        return false;
                    }
                }
                return setImpl(i12, Integer.toString(i13));
            }
        }
        return false;
    }

    public static float get(int i12, float f12) {
        if (i12 >= 0) {
            String[] strArr = KeyIdMap.f49143a;
            if (i12 < 318) {
                try {
                    return Float.valueOf(get(i12, Float.toString(f12))).floatValue();
                } catch (Throwable unused) {
                }
            }
        }
        return f12;
    }

    public static boolean setValue(int i12, String[] strArr) {
        return setValue(i12, listToString(strArr));
    }

    public static String get(int i12, String str) {
        if (i12 >= 0) {
            String[] strArr = KeyIdMap.f49143a;
            if (i12 < 318) {
                String str2 = m.sImpl.get().get(i12);
                if (!TextUtils.isEmpty(str2)) {
                    return str2;
                }
            }
        }
        return str;
    }

    public static boolean set(int i12, float f12) {
        if (i12 < 0) {
            return false;
        }
        String[] strArr = KeyIdMap.f49143a;
        if (i12 >= 318) {
            return false;
        }
        return setValue(i12, Float.toString(f12));
    }

    public static boolean set(int i12, String str) {
        if (i12 < 0) {
            return false;
        }
        String[] strArr = KeyIdMap.f49143a;
        if (i12 >= 318) {
            return false;
        }
        return setValue(i12, str);
    }
}
