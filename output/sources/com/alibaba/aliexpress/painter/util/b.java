package com.alibaba.aliexpress.painter.util;

import android.graphics.Bitmap;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f10080a;

    static {
        try {
            Field declaredField = Bitmap.class.getDeclaredField("mBuffer");
            f10080a = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e12) {
            e12.printStackTrace();
        } catch (SecurityException e13) {
            e13.printStackTrace();
        }
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static android.graphics.Bitmap a(byte[] r12) throws com.alibaba.aliexpress.painter.util.LibWebpDecodeException {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpress.painter.util.b.a(byte[]):android.graphics.Bitmap");
    }

    public static byte[] b(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1345096051")) {
            return (byte[]) iSurgeon.surgeon$dispatch("1345096051", new Object[]{bitmap});
        }
        try {
            Field field = f10080a;
            if (field == null) {
                return null;
            }
            return (byte[]) field.get(bitmap);
        } catch (Exception e12) {
            e12.getMessage();
            return null;
        }
    }
}
