package com.google.protobuf.nano;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.taobao.ju.track.param.BaseParamBuilder;
import com.taobao.orange.OConstant;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    public static String a(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            if (i12 == 0) {
                stringBuffer.append(Character.toLowerCase(cCharAt));
            } else if (Character.isUpperCase(cCharAt)) {
                stringBuffer.append('_');
                stringBuffer.append(Character.toLowerCase(cCharAt));
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    public static void b(String str, Object obj, StringBuffer stringBuffer, StringBuffer stringBuffer2) throws IllegalAccessException, InvocationTargetException {
        int i12 = 8;
        if (obj == null) {
            return;
        }
        if (obj instanceof c) {
            int length = stringBuffer.length();
            if (str != null) {
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(a(str));
                stringBuffer2.append(" <\n");
                stringBuffer.append("  ");
            }
            Class<?> cls = obj.getClass();
            Field[] fields = cls.getFields();
            int length2 = fields.length;
            int i13 = 0;
            while (i13 < length2) {
                Field field = fields[i13];
                int modifiers = field.getModifiers();
                String name = field.getName();
                if (!"cachedSize".equals(name) && (modifiers & 1) == 1 && (modifiers & i12) != i12 && !name.startsWith(BaseParamBuilder.DIVIDER) && !name.endsWith(BaseParamBuilder.DIVIDER)) {
                    Class<?> type = field.getType();
                    Object obj2 = field.get(obj);
                    if (!type.isArray()) {
                        b(name, obj2, stringBuffer, stringBuffer2);
                    } else if (type.getComponentType() == Byte.TYPE) {
                        b(name, obj2, stringBuffer, stringBuffer2);
                    } else {
                        int length3 = obj2 == null ? 0 : Array.getLength(obj2);
                        for (int i14 = 0; i14 < length3; i14++) {
                            b(name, Array.get(obj2, i14), stringBuffer, stringBuffer2);
                        }
                    }
                }
                i13++;
                i12 = 8;
            }
            for (Method method : cls.getMethods()) {
                String name2 = method.getName();
                if (name2.startsWith("set")) {
                    String strSubstring = name2.substring(3);
                    try {
                        if (((Boolean) cls.getMethod("has" + strSubstring, new Class[0]).invoke(obj, new Object[0])).booleanValue()) {
                            b(strSubstring, cls.getMethod("get" + strSubstring, new Class[0]).invoke(obj, new Object[0]), stringBuffer, stringBuffer2);
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                }
            }
            if (str != null) {
                stringBuffer.setLength(length);
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(">\n");
                return;
            }
            return;
        }
        if (obj instanceof Map) {
            String strA = a(str);
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(strA);
                stringBuffer2.append(" <\n");
                int length4 = stringBuffer.length();
                stringBuffer.append("  ");
                b("key", entry.getKey(), stringBuffer, stringBuffer2);
                b("value", entry.getValue(), stringBuffer, stringBuffer2);
                stringBuffer.setLength(length4);
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(">\n");
            }
            return;
        }
        String strA2 = a(str);
        stringBuffer2.append(stringBuffer);
        stringBuffer2.append(strA2);
        stringBuffer2.append(": ");
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (!str2.startsWith(OConstant.HTTP) && str2.length() > 200) {
                str2 = str2.substring(0, 200) + "[...]";
            }
            int length5 = str2.length();
            StringBuilder sb2 = new StringBuilder(length5);
            for (int i15 = 0; i15 < length5; i15++) {
                char cCharAt = str2.charAt(i15);
                if (cCharAt < ' ' || cCharAt > '~' || cCharAt == '\"' || cCharAt == '\'') {
                    sb2.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                } else {
                    sb2.append(cCharAt);
                }
            }
            String string = sb2.toString();
            stringBuffer2.append("\"");
            stringBuffer2.append(string);
            stringBuffer2.append("\"");
        } else if (obj instanceof byte[]) {
            stringBuffer2.append('\"');
            for (byte b12 : (byte[]) obj) {
                int i16 = b12 & Draft_75.END_OF_FRAME;
                if (i16 == 92 || i16 == 34) {
                    stringBuffer2.append('\\');
                    stringBuffer2.append((char) i16);
                } else if (i16 < 32 || i16 >= 127) {
                    stringBuffer2.append(String.format("\\%03o", Integer.valueOf(i16)));
                } else {
                    stringBuffer2.append((char) i16);
                }
            }
            stringBuffer2.append('\"');
        } else {
            stringBuffer2.append(obj);
        }
        stringBuffer2.append("\n");
    }
}
