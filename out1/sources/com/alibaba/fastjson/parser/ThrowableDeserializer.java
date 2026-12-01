package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ThrowableDeserializer extends JavaBeanDeserializer {
    public ThrowableDeserializer(ParserConfig parserConfig, Class<?> cls) {
        super(parserConfig, cls, cls);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:99:0x018c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.Constructor] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.reflect.Constructor] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.reflect.Constructor] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // com.alibaba.fastjson.parser.JavaBeanDeserializer, com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        Class<?> clsLoadClass;
        ?? r13;
        Object obj2;
        Constructor<?>[] constructorArr;
        int i10;
        ?? r6;
        ?? r10;
        ?? r11;
        JavaBeanDeserializer javaBeanDeserializer;
        Object objStringVal;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        int i11 = jSONLexer.token;
        Type type2 = null;
        if (i11 == 8) {
            jSONLexer.nextToken();
            return null;
        }
        if (defaultJSONParser.resolveStatus == 2) {
            defaultJSONParser.resolveStatus = 0;
        } else if (i11 != 12) {
            throw new JSONException("syntax error");
        }
        if (type == null || !(type instanceof Class)) {
            clsLoadClass = null;
        } else {
            clsLoadClass = (Class) type;
            if (!Throwable.class.isAssignableFrom(clsLoadClass)) {
                clsLoadClass = null;
            }
        }
        HashMap map = null;
        Throwable th2 = null;
        Object obj3 = null;
        StackTraceElement[] stackTraceElementArr = null;
        while (true) {
            String strScanSymbol = jSONLexer.scanSymbol(defaultJSONParser.symbolTable);
            if (strScanSymbol == null) {
                int i12 = jSONLexer.token;
                if (i12 == 13) {
                    jSONLexer.nextToken(16);
                    r13 = obj3;
                    break;
                }
                if (i12 == 16) {
                }
            }
            jSONLexer.nextTokenWithChar(':');
            if (JSON.DEFAULT_TYPE_KEY.equals(strScanSymbol)) {
                if (jSONLexer.token != 4) {
                    throw new JSONException("syntax error");
                }
                clsLoadClass = TypeUtils.loadClass(jSONLexer.stringVal(), defaultJSONParser.config.defaultClassLoader);
                jSONLexer.nextToken(16);
                obj3 = obj3;
            } else if ("message".equals(strScanSymbol)) {
                int i13 = jSONLexer.token;
                if (i13 == 8) {
                    objStringVal = type2;
                } else {
                    if (i13 != 4) {
                        throw new JSONException("syntax error");
                    }
                    objStringVal = jSONLexer.stringVal();
                }
                jSONLexer.nextToken();
                obj3 = objStringVal;
            } else if ("cause".equals(strScanSymbol)) {
                th2 = (Throwable) deserialze(defaultJSONParser, type2, "cause");
                obj3 = obj3;
            } else if ("stackTrace".equals(strScanSymbol)) {
                stackTraceElementArr = (StackTraceElement[]) defaultJSONParser.parseObject((Class) StackTraceElement[].class);
                obj3 = obj3;
            } else {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(strScanSymbol, defaultJSONParser.parse());
                obj3 = obj3;
            }
            if (jSONLexer.token == 13) {
                jSONLexer.nextToken(16);
                r13 = obj3;
                break;
            }
            type2 = null;
        }
        if (clsLoadClass == null) {
            obj2 = (T) new Exception(r13, th2);
        } else {
            try {
                Constructor<?>[] constructors = clsLoadClass.getConstructors();
                int length = constructors.length;
                Type type3 = type2;
                Type type4 = type3;
                ?? r12 = type4;
                int i14 = 0;
                ?? r14 = type3;
                ?? r15 = type4;
                while (i14 < length) {
                    Constructor<?> constructor = constructors[i14];
                    if (constructor.getParameterTypes().length == 0) {
                        constructorArr = constructors;
                        i10 = length;
                        r11 = constructor;
                        r6 = r14;
                        r10 = r15;
                    } else {
                        constructorArr = constructors;
                        i10 = length;
                        if (constructor.getParameterTypes().length == 1 && constructor.getParameterTypes()[0] == String.class) {
                            r10 = constructor;
                            r6 = r14;
                            r11 = r12;
                        } else {
                            r6 = r14;
                            r10 = r15;
                            r11 = r12;
                            if (constructor.getParameterTypes().length == 2 && constructor.getParameterTypes()[0] == String.class && constructor.getParameterTypes()[1] == Throwable.class) {
                                r6 = r14;
                                r10 = r15;
                                r11 = r12;
                                r6 = r14;
                                r10 = r15;
                                r11 = r12;
                                r6 = constructor;
                                r10 = r15;
                                r11 = r12;
                            }
                        }
                    }
                    r6 = r14;
                    r10 = r15;
                    r11 = r12;
                    r6 = r14;
                    r10 = r15;
                    r11 = r12;
                    r6 = r14;
                    r10 = r15;
                    r11 = r12;
                    i14++;
                    constructors = constructorArr;
                    length = i10;
                    r14 = r6;
                    r15 = r10;
                    r12 = r11;
                }
                if (r14 != 0) {
                    obj2 = (T) ((Throwable) r14.newInstance(new Object[]{r13, th2}));
                } else if (r15 != 0) {
                    obj2 = (Throwable) r15.newInstance(new Object[]{r13});
                } else {
                    obj2 = r12 != 0 ? (Throwable) r12.newInstance(new Object[0]) : null;
                }
                if (obj2 == null) {
                    obj2 = (T) new Exception(r13, th2);
                }
            } catch (Exception e10) {
                throw new JSONException("create instance error", e10);
            }
        }
        if (stackTraceElementArr != null) {
            ((Throwable) obj2).setStackTrace(stackTraceElementArr);
        }
        if (map != null) {
            if (clsLoadClass == null) {
                javaBeanDeserializer = null;
            } else if (clsLoadClass == this.clazz) {
                javaBeanDeserializer = this;
            } else {
                ObjectDeserializer deserializer = defaultJSONParser.config.getDeserializer(clsLoadClass);
                if (deserializer instanceof JavaBeanDeserializer) {
                    javaBeanDeserializer = (JavaBeanDeserializer) deserializer;
                } else {
                    javaBeanDeserializer = null;
                }
            }
            if (javaBeanDeserializer != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    FieldDeserializer fieldDeserializer = javaBeanDeserializer.getFieldDeserializer(str);
                    if (fieldDeserializer != null) {
                        fieldDeserializer.setValue(obj2, value);
                    }
                }
            }
        }
        return (T) obj2;
    }
}
