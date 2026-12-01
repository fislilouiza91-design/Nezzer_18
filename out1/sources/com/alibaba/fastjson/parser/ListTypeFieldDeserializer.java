package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.ParameterizedTypeImpl;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
class ListTypeFieldDeserializer extends FieldDeserializer {
    private final boolean array;
    private ObjectDeserializer deserializer;
    private final Type itemType;

    public ListTypeFieldDeserializer(ParserConfig parserConfig, Class<?> cls, FieldInfo fieldInfo) {
        super(cls, fieldInfo, 14);
        Type type = fieldInfo.fieldType;
        Class<?> cls2 = fieldInfo.fieldClass;
        if (cls2.isArray()) {
            this.itemType = cls2.getComponentType();
            this.array = true;
        } else {
            this.itemType = TypeUtils.getCollectionItemType(type);
            this.array = false;
        }
    }

    public final void parseArray(DefaultJSONParser defaultJSONParser, Type type, Collection collection) {
        int i10;
        Class cls;
        int i11;
        int i12;
        Type parameterizedTypeImpl = this.itemType;
        ObjectDeserializer deserializer = this.deserializer;
        if (type instanceof ParameterizedType) {
            if (parameterizedTypeImpl instanceof TypeVariable) {
                TypeVariable typeVariable = (TypeVariable) parameterizedTypeImpl;
                ParameterizedType parameterizedType = (ParameterizedType) type;
                cls = parameterizedType.getRawType() instanceof Class ? (Class) parameterizedType.getRawType() : null;
                if (cls == null) {
                    i12 = -1;
                    break;
                }
                int length = cls.getTypeParameters().length;
                i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        i12 = -1;
                        break;
                    } else if (cls.getTypeParameters()[i12].getName().equals(typeVariable.getName())) {
                        break;
                    } else {
                        i12++;
                    }
                }
                if (i12 != -1) {
                    parameterizedTypeImpl = parameterizedType.getActualTypeArguments()[i12];
                    if (!parameterizedTypeImpl.equals(this.itemType)) {
                        deserializer = defaultJSONParser.config.getDeserializer(parameterizedTypeImpl);
                    }
                }
            } else if (parameterizedTypeImpl instanceof ParameterizedType) {
                ParameterizedType parameterizedType2 = (ParameterizedType) parameterizedTypeImpl;
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                if (actualTypeArguments.length == 1) {
                    Type type2 = actualTypeArguments[0];
                    if (type2 instanceof TypeVariable) {
                        TypeVariable typeVariable2 = (TypeVariable) type2;
                        ParameterizedType parameterizedType3 = (ParameterizedType) type;
                        cls = parameterizedType3.getRawType() instanceof Class ? (Class) parameterizedType3.getRawType() : null;
                        if (cls == null) {
                            i10 = 0;
                            i11 = -1;
                            break;
                        }
                        int length2 = cls.getTypeParameters().length;
                        i11 = 0;
                        while (true) {
                            if (i11 >= length2) {
                                i10 = 0;
                                i11 = -1;
                                break;
                            } else {
                                i10 = 0;
                                if (cls.getTypeParameters()[i11].getName().equals(typeVariable2.getName())) {
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                        }
                        if (i11 != -1) {
                            actualTypeArguments[i10] = parameterizedType3.getActualTypeArguments()[i11];
                            parameterizedTypeImpl = new ParameterizedTypeImpl(actualTypeArguments, parameterizedType2.getOwnerType(), parameterizedType2.getRawType());
                        }
                    }
                }
            }
            i10 = 0;
        } else {
            i10 = 0;
        }
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if (deserializer == null) {
            deserializer = defaultJSONParser.config.getDeserializer(parameterizedTypeImpl);
            this.deserializer = deserializer;
        }
        int i13 = jSONLexer.token;
        if (i13 != 14) {
            if (i13 == 12) {
                collection.add(deserializer.deserialze(defaultJSONParser, parameterizedTypeImpl, Integer.valueOf(i10)));
                return;
            }
            String str = "exepct '[', but " + JSONToken.name(jSONLexer.token);
            if (type != null) {
                str = str + ", type : " + type;
            }
            throw new JSONException(str);
        }
        char c10 = jSONLexer.f9377ch;
        char cCharAt = JSONLexer.EOI;
        if (c10 == '[') {
            int i14 = jSONLexer.bp + 1;
            jSONLexer.bp = i14;
            jSONLexer.f9377ch = i14 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i14);
            jSONLexer.token = 14;
        } else if (c10 == '{') {
            int i15 = jSONLexer.bp + 1;
            jSONLexer.bp = i15;
            jSONLexer.f9377ch = i15 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i15);
            jSONLexer.token = 12;
        } else if (c10 == '\"') {
            jSONLexer.scanString();
        } else if (c10 == ']') {
            int i16 = jSONLexer.bp + 1;
            jSONLexer.bp = i16;
            jSONLexer.f9377ch = i16 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i16);
            jSONLexer.token = 15;
        } else {
            jSONLexer.nextToken();
        }
        while (true) {
            int i17 = jSONLexer.token;
            if (i17 == 16) {
                jSONLexer.nextToken();
            } else {
                if (i17 == 15) {
                    break;
                }
                collection.add(deserializer.deserialze(defaultJSONParser, parameterizedTypeImpl, Integer.valueOf(i10)));
                if (defaultJSONParser.resolveStatus == 1) {
                    defaultJSONParser.checkListResolve(collection);
                }
                if (jSONLexer.token == 16) {
                    char c11 = jSONLexer.f9377ch;
                    if (c11 == '[') {
                        int i18 = jSONLexer.bp + 1;
                        jSONLexer.bp = i18;
                        jSONLexer.f9377ch = i18 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i18);
                        jSONLexer.token = 14;
                    } else if (c11 == '{') {
                        int i19 = jSONLexer.bp + 1;
                        jSONLexer.bp = i19;
                        jSONLexer.f9377ch = i19 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i19);
                        jSONLexer.token = 12;
                    } else if (c11 == '\"') {
                        jSONLexer.scanString();
                    } else {
                        jSONLexer.nextToken();
                    }
                }
                i10++;
            }
        }
        if (jSONLexer.f9377ch != ',') {
            jSONLexer.nextToken();
            return;
        }
        int i20 = jSONLexer.bp + 1;
        jSONLexer.bp = i20;
        if (i20 < jSONLexer.len) {
            cCharAt = jSONLexer.text.charAt(i20);
        }
        jSONLexer.f9377ch = cCharAt;
        jSONLexer.token = 16;
    }

    @Override // com.alibaba.fastjson.parser.deserializer.FieldDeserializer
    public void parseField(DefaultJSONParser defaultJSONParser, Object obj, Type type, Map<String, Object> map) {
        List arrayList;
        JSONArray jSONArray;
        Object array;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        int i10 = jSONLexer.token();
        if (i10 == 8 || (i10 == 4 && jSONLexer.stringVal().length() == 0)) {
            setValue(obj, (Object) null);
            defaultJSONParser.lexer.nextToken();
            return;
        }
        if (this.array) {
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.setComponentType(this.itemType);
            jSONArray = jSONArray2;
            arrayList = jSONArray2;
        } else {
            arrayList = new ArrayList();
            jSONArray = null;
        }
        ParseContext parseContext = defaultJSONParser.contex;
        defaultJSONParser.setContext(parseContext, obj, this.fieldInfo.name);
        parseArray(defaultJSONParser, type, arrayList);
        defaultJSONParser.setContext(parseContext);
        Object obj2 = arrayList;
        if (this.array) {
            array = arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.itemType, arrayList.size()));
            jSONArray.setRelatedArray(array);
        }
        if (obj == null) {
            obj2 = array;
            map.put(this.fieldInfo.name, obj2);
        } else {
            obj2 = array;
            setValue(obj, obj2);
        }
    }
}
