package com.taobao.message.kit.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ValueUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static <T> boolean getBoolean(Map<T, ?> map, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1459034836") ? ((Boolean) iSurgeon.surgeon$dispatch("-1459034836", new Object[]{map, t7})).booleanValue() : getBoolean(map, t7, false);
    }

    public static <T> int getInteger(Map<T, ?> map, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1448564943") ? ((Integer) iSurgeon.surgeon$dispatch("-1448564943", new Object[]{map, t7})).intValue() : getInteger(map, t7, 0);
    }

    public static <T> long getLong(Map<T, ?> map, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1452097912") ? ((Long) iSurgeon.surgeon$dispatch("-1452097912", new Object[]{map, t7})).longValue() : getLong(map, t7, 0L);
    }

    public static <T> String getString(Map<T, ?> map, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-443642601") ? (String) iSurgeon.surgeon$dispatch("-443642601", new Object[]{map, t7}) : getString(map, t7, null);
    }

    public static <T> boolean getBoolean(Map<T, ?> map, T t7, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014606000")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2014606000", new Object[]{map, t7, Boolean.valueOf(z12)})).booleanValue();
        }
        if (map != null) {
            Object obj = map.get(t7);
            if (obj instanceof String) {
                return Boolean.parseBoolean((String) obj);
            }
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return z12;
    }

    public static <T> int getInteger(Map<T, ?> map, T t7, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955810440")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1955810440", new Object[]{map, t7, Integer.valueOf(i12)})).intValue();
        }
        if (map != null) {
            Object obj = map.get(t7);
            if (obj instanceof String) {
                try {
                    return Integer.parseInt((String) obj);
                } catch (RuntimeException unused) {
                }
            } else {
                if (obj instanceof Integer) {
                    return ((Integer) obj).intValue();
                }
                if (obj instanceof Long) {
                    return (int) ((Long) obj).longValue();
                }
                if (obj instanceof Short) {
                    return ((Short) obj).shortValue();
                }
            }
        }
        return i12;
    }

    public static <T> long getLong(Map<T, ?> map, T t7, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065331548")) {
            return ((Long) iSurgeon.surgeon$dispatch("-2065331548", new Object[]{map, t7, Long.valueOf(j12)})).longValue();
        }
        if (map != null) {
            Object obj = map.get(t7);
            if (obj instanceof String) {
                return getLong((String) obj);
            }
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            if (obj instanceof Long) {
                return ((Long) obj).longValue();
            }
            if (obj instanceof Short) {
                return ((Short) obj).shortValue();
            }
        }
        return j12;
    }

    public static <T> String getString(Map<T, ?> map, T t7, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-184917811")) {
            return (String) iSurgeon.surgeon$dispatch("-184917811", new Object[]{map, t7, str});
        }
        if (map != null) {
            Object obj = map.get(t7);
            if (obj instanceof String) {
                return (String) obj;
            }
            if (obj != null) {
                return obj.toString();
            }
        }
        return str;
    }

    public static int getInteger(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-953147328")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-953147328", new Object[]{str})).intValue();
        }
        if (str != null && !str.isEmpty()) {
            try {
                return Integer.parseInt(str);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return -1;
    }

    public static long getLong(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291778133")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1291778133", new Object[]{str})).longValue();
        }
        if (str != null && !str.isEmpty()) {
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException e12) {
                e12.printStackTrace();
            }
        }
        return -1L;
    }
}
