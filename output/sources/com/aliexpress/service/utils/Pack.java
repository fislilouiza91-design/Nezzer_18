package com.aliexpress.service.utils;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Pack<T> implements Serializable {
    private static final String LOG_TAG = "Pack";
    private static final long serialVersionUID = -2313525078625494026L;
    private HashMap<T, Object> mMap;

    public Pack() {
        this.mMap = new HashMap<>();
    }

    private void typeWarning(T t7, Object obj, String str, Object obj2, ClassCastException classCastException) {
        Objects.toString(t7);
        obj.getClass();
        Objects.toString(obj2);
    }

    public void clear() {
        this.mMap.clear();
    }

    public boolean contains(T t7) {
        return this.mMap.containsKey(t7);
    }

    public Object get(T t7) {
        return this.mMap.get(t7);
    }

    public boolean getBoolean(T t7, boolean z12) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return z12;
        }
        try {
            return ((Boolean) obj).booleanValue();
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "Boolean", Boolean.valueOf(z12), e12);
            return z12;
        }
    }

    public boolean[] getBooleanArray(T t7) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return null;
        }
        try {
            return (boolean[]) obj;
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "boolean[]", e12);
            return null;
        }
    }

    public byte getByte(T t7, byte b12) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return b12;
        }
        try {
            return ((Byte) obj).byteValue();
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "Byte", Byte.valueOf(b12), e12);
            return b12;
        }
    }

    public byte[] getByteArray(T t7) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return null;
        }
        try {
            return (byte[]) obj;
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "byte[]", e12);
            return null;
        }
    }

    public char getChar(T t7, char c12) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return c12;
        }
        try {
            return ((Character) obj).charValue();
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "Character", Character.valueOf(c12), e12);
            return c12;
        }
    }

    public char[] getCharArray(T t7) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return null;
        }
        try {
            return (char[]) obj;
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "char[]", e12);
            return null;
        }
    }

    public CharSequence getCharSequence(T t7) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return null;
        }
        try {
            return (CharSequence) obj;
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "CharSequence", e12);
            return null;
        }
    }

    public CharSequence[] getCharSequenceArray(T t7) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return null;
        }
        try {
            return (CharSequence[]) obj;
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "CharSequence[]", e12);
            return null;
        }
    }

    public double getDouble(T t7, double d12) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return d12;
        }
        try {
            return ((Double) obj).doubleValue();
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "Double", Double.valueOf(d12), e12);
            return d12;
        }
    }

    public double[] getDoubleArray(T t7) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return null;
        }
        try {
            return (double[]) obj;
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "double[]", e12);
            return null;
        }
    }

    public float getFloat(T t7, float f12) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return f12;
        }
        try {
            return ((Float) obj).floatValue();
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "Float", Float.valueOf(f12), e12);
            return f12;
        }
    }

    public float[] getFloatArray(T t7) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return null;
        }
        try {
            return (float[]) obj;
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "float[]", e12);
            return null;
        }
    }

    public int getInt(T t7, int i12) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return i12;
        }
        try {
            return ((Integer) obj).intValue();
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "Integer", Integer.valueOf(i12), e12);
            return i12;
        }
    }

    public int[] getIntArray(T t7) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return null;
        }
        try {
            return (int[]) obj;
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "int[]", e12);
            return null;
        }
    }

    public long getLong(T t7, long j12) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return j12;
        }
        try {
            return ((Long) obj).longValue();
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "Long", Long.valueOf(j12), e12);
            return j12;
        }
    }

    public long[] getLongArray(T t7) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return null;
        }
        try {
            return (long[]) obj;
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "long[]", e12);
            return null;
        }
    }

    public short getShort(T t7, short s12) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return s12;
        }
        try {
            return ((Short) obj).shortValue();
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "Short", Short.valueOf(s12), e12);
            return s12;
        }
    }

    public String getString(T t7) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return null;
        }
        try {
            return (String) obj;
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "String", e12);
            return null;
        }
    }

    public String[] getStringArray(T t7) {
        Object obj = this.mMap.get(t7);
        if (obj == null) {
            return null;
        }
        try {
            return (String[]) obj;
        } catch (ClassCastException e12) {
            typeWarning(t7, obj, "String[]", e12);
            return null;
        }
    }

    public void put(T t7, Object obj) {
        this.mMap.put(t7, obj);
    }

    public void putAll(Pack<T> pack) {
        this.mMap.putAll(pack.mMap);
    }

    public void putBoolean(T t7, boolean z12) {
        this.mMap.put(t7, Boolean.valueOf(z12));
    }

    public void putBooleanArray(T t7, boolean[] zArr) {
        this.mMap.put(t7, zArr);
    }

    public void putByte(T t7, byte b12) {
        this.mMap.put(t7, Byte.valueOf(b12));
    }

    public void putByteArray(T t7, byte[] bArr) {
        this.mMap.put(t7, bArr);
    }

    public void putChar(T t7, char c12) {
        this.mMap.put(t7, Character.valueOf(c12));
    }

    public void putCharArray(T t7, char[] cArr) {
        this.mMap.put(t7, cArr);
    }

    public void putCharSequence(T t7, CharSequence charSequence) {
        this.mMap.put(t7, charSequence);
    }

    public void putCharSequenceArray(T t7, CharSequence[] charSequenceArr) {
        this.mMap.put(t7, charSequenceArr);
    }

    public void putDouble(T t7, double d12) {
        this.mMap.put(t7, Double.valueOf(d12));
    }

    public void putDoubleArray(T t7, double[] dArr) {
        this.mMap.put(t7, dArr);
    }

    public void putFloat(T t7, float f12) {
        this.mMap.put(t7, Float.valueOf(f12));
    }

    public void putFloatArray(T t7, float[] fArr) {
        this.mMap.put(t7, fArr);
    }

    public void putInt(T t7, int i12) {
        this.mMap.put(t7, Integer.valueOf(i12));
    }

    public void putIntArray(T t7, int[] iArr) {
        this.mMap.put(t7, iArr);
    }

    public void putLong(T t7, long j12) {
        this.mMap.put(t7, Long.valueOf(j12));
    }

    public void putLongArray(T t7, long[] jArr) {
        this.mMap.put(t7, jArr);
    }

    public void putShort(T t7, short s12) {
        this.mMap.put(t7, Short.valueOf(s12));
    }

    public void putShortArray(T t7, short[] sArr) {
        this.mMap.put(t7, sArr);
    }

    public void putString(T t7, String str) {
        this.mMap.put(t7, str);
    }

    public void putStringArray(T t7, String[] strArr) {
        this.mMap.put(t7, strArr);
    }

    public Pack(Pack<T> pack) {
        HashMap<T, Object> map = new HashMap<>();
        this.mMap = map;
        map.putAll(pack.mMap);
    }

    private void typeWarning(T t7, Object obj, String str, ClassCastException classCastException) {
        typeWarning(t7, obj, str, "<null>", classCastException);
    }
}
