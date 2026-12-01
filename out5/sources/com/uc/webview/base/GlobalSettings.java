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
        void onValueChanged(int i, String str);
    }

    public static void addObserver(Observer observer) {
        synchronized (sObservers) {
            sObservers.add(observer);
        }
    }

    public static boolean get(int i, boolean z) {
        if (i >= 0) {
            String[] strArr = KeyIdMap.a;
            if (i < 318) {
                try {
                    return Boolean.valueOf(get(i, Boolean.toString(z))).booleanValue();
                } catch (Throwable unused) {
                }
            }
        }
        return z;
    }

    public static boolean getBoolValue(int i) {
        return get(i, false);
    }

    public static float getFloatValue(int i) {
        return get(i, 0.0f);
    }

    public static int getIntValue(int i) {
        return get(i, 0);
    }

    public static String getStringValue(int i) {
        return get(i, "");
    }

    public static boolean isAccessible(int i, String str) {
        if (i < 0) {
            return false;
        }
        String[] strArr = KeyIdMap.a;
        if (i >= 318) {
            return false;
        }
        return m.sImpl.get().isAccessible(i, str);
    }

    private static String listToString(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                sb.append(strTrim);
                sb.append("^^");
            }
        }
        return sb.toString();
    }

    public static boolean set(int i, boolean z) {
        if (i < 0) {
            return false;
        }
        String[] strArr = KeyIdMap.a;
        if (i >= 318) {
            return false;
        }
        return setValue(i, Boolean.toString(z));
    }

    private static boolean setImpl(int i, String str) {
        boolean z = m.sImpl.get().set(i, str);
        if (!z) {
            return z;
        }
        synchronized (sObservers) {
            try {
                Iterator<Observer> it = sObservers.iterator();
                while (it.hasNext()) {
                    it.next().onValueChanged(i, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        StringBuilder sb = new StringBuilder("set: ");
        sb.append(KeyIdMap.a[i]);
        sb.append(" = \"");
        int i2 = Log.c;
        if (str != null && str.length() > 6) {
            str = str.substring(0, 6) + "...";
        }
        sb.append(str);
        sb.append("\"");
        Log.i("GlobalSettings", sb.toString());
        return z;
    }

    public static boolean setValue(int i, String str) {
        if (i >= 0) {
            String[] strArr = KeyIdMap.a;
            if (i < 318) {
                int[] iArr = KeyIdMap.c[1];
                if (i < iArr[0] || i >= iArr[1]) {
                    return setImpl(i, str);
                }
                try {
                    return set(i, Integer.valueOf(str).intValue());
                } catch (Throwable unused) {
                    return false;
                }
            }
        }
        return false;
    }

    public static int get(int i, int i2) {
        if (i >= 0) {
            String[] strArr = KeyIdMap.a;
            if (i < 318) {
                try {
                    return Integer.valueOf(get(i, Integer.toString(i2))).intValue();
                } catch (Throwable unused) {
                }
            }
        }
        return i2;
    }

    public static boolean set(int i, int i2) {
        if (i >= 0) {
            String[] strArr = KeyIdMap.a;
            if (i < 318) {
                int[] iArr = (int[]) KeyIdMap.e.get(Integer.valueOf(i));
                if (iArr != null && iArr.length > 0) {
                    int i3 = 0;
                    while (i3 < iArr.length && i2 != iArr[i3]) {
                        i3++;
                    }
                    if (i3 == iArr.length) {
                        Log.e("GlobalSettings", String.format("set %s setting failure, \"%d\" is not one of %s", KeyIdMap.a[i], Integer.valueOf(i2), Arrays.toString(iArr)));
                        return false;
                    }
                }
                return setImpl(i, Integer.toString(i2));
            }
        }
        return false;
    }

    public static float get(int i, float f) {
        if (i >= 0) {
            String[] strArr = KeyIdMap.a;
            if (i < 318) {
                try {
                    return Float.valueOf(get(i, Float.toString(f))).floatValue();
                } catch (Throwable unused) {
                }
            }
        }
        return f;
    }

    public static boolean setValue(int i, String[] strArr) {
        return setValue(i, listToString(strArr));
    }

    public static String get(int i, String str) {
        if (i >= 0) {
            String[] strArr = KeyIdMap.a;
            if (i < 318) {
                String str2 = m.sImpl.get().get(i);
                if (!TextUtils.isEmpty(str2)) {
                    return str2;
                }
            }
        }
        return str;
    }

    public static boolean set(int i, float f) {
        if (i < 0) {
            return false;
        }
        String[] strArr = KeyIdMap.a;
        if (i >= 318) {
            return false;
        }
        return setValue(i, Float.toString(f));
    }

    public static boolean set(int i, String str) {
        if (i < 0) {
            return false;
        }
        String[] strArr = KeyIdMap.a;
        if (i >= 318) {
            return false;
        }
        return setValue(i, str);
    }
}
