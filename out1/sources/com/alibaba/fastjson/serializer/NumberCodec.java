package com.alibaba.fastjson.serializer;

import anet.channel.session.h;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NumberCodec implements ObjectSerializer, ObjectDeserializer {
    public static final NumberCodec instance = new NumberCodec();
    private DecimalFormat decimalFormat;

    private NumberCodec() {
        this.decimalFormat = null;
    }

    /* JADX WARN: Type inference failed for: r12v14, types: [T, java.lang.Number, java.math.BigDecimal] */
    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        int i10 = jSONLexer.token();
        Class cls = Byte.TYPE;
        Class cls2 = Short.TYPE;
        Class cls3 = Float.TYPE;
        Class cls4 = Double.TYPE;
        if (i10 == 2) {
            if (type == cls4 || type == Double.class) {
                String strNumberString = jSONLexer.numberString();
                jSONLexer.nextToken(16);
                return (T) Double.valueOf(Double.parseDouble(strNumberString));
            }
            if (type == cls3 || type == Float.class) {
                String strNumberString2 = jSONLexer.numberString();
                jSONLexer.nextToken(16);
                return (T) Float.valueOf(Float.parseFloat(strNumberString2));
            }
            long jLongValue = jSONLexer.longValue();
            jSONLexer.nextToken(16);
            if (type == cls2 || type == Short.class) {
                return (T) Short.valueOf((short) jLongValue);
            }
            if (type == cls || type == Byte.class) {
                return (T) Byte.valueOf((byte) jLongValue);
            }
            return (jLongValue < -2147483648L || jLongValue > 2147483647L) ? (T) Long.valueOf(jLongValue) : (T) Integer.valueOf((int) jLongValue);
        }
        if (i10 != 3) {
            Object obj2 = defaultJSONParser.parse();
            if (obj2 == null) {
                return null;
            }
            if (type == cls4 || type == Double.class) {
                return (T) TypeUtils.castToDouble(obj2);
            }
            if (type == cls3 || type == Float.class) {
                return (T) TypeUtils.castToFloat(obj2);
            }
            if (type == cls2 || type == Short.class) {
                return (T) TypeUtils.castToShort(obj2);
            }
            return (type == cls || type == Byte.class) ? (T) TypeUtils.castToByte(obj2) : (T) TypeUtils.castToBigDecimal(obj2);
        }
        if (type == cls4 || type == Double.class) {
            String strNumberString3 = jSONLexer.numberString();
            jSONLexer.nextToken(16);
            return (T) Double.valueOf(Double.parseDouble(strNumberString3));
        }
        if (type == cls3 || type == Float.class) {
            String strNumberString4 = jSONLexer.numberString();
            jSONLexer.nextToken(16);
            return (T) Float.valueOf(Float.parseFloat(strNumberString4));
        }
        ?? r12 = (T) jSONLexer.decimalValue();
        jSONLexer.nextToken(16);
        if (type == cls2 || type == Short.class) {
            return (T) Short.valueOf(r12.shortValue());
        }
        return (type == cls || type == Byte.class) ? (T) Byte.valueOf(r12.byteValue()) : r12;
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type) throws IOException {
        String string;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj == null) {
            if ((serializeWriter.features & SerializerFeature.WriteNullNumberAsZero.mask) != 0) {
                serializeWriter.write(48);
                return;
            } else {
                serializeWriter.writeNull();
                return;
            }
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (Float.isNaN(fFloatValue)) {
                serializeWriter.writeNull();
                return;
            }
            if (Float.isInfinite(fFloatValue)) {
                serializeWriter.writeNull();
                return;
            }
            String string2 = Float.toString(fFloatValue);
            if (string2.endsWith(".0")) {
                string2 = h.b(2, 0, string2);
            }
            serializeWriter.write(string2);
            if ((serializeWriter.features & SerializerFeature.WriteClassName.mask) != 0) {
                serializeWriter.write(70);
                return;
            }
            return;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        if (Double.isNaN(dDoubleValue)) {
            serializeWriter.writeNull();
            return;
        }
        if (Double.isInfinite(dDoubleValue)) {
            serializeWriter.writeNull();
            return;
        }
        DecimalFormat decimalFormat = this.decimalFormat;
        if (decimalFormat == null) {
            string = Double.toString(dDoubleValue);
            if (string.endsWith(".0")) {
                string = h.b(2, 0, string);
            }
        } else {
            string = decimalFormat.format(dDoubleValue);
        }
        serializeWriter.append((CharSequence) string);
        if ((serializeWriter.features & SerializerFeature.WriteClassName.mask) != 0) {
            serializeWriter.write(68);
        }
    }

    public NumberCodec(DecimalFormat decimalFormat) {
        this.decimalFormat = decimalFormat;
    }

    public NumberCodec(String str) {
        this(new DecimalFormat(str));
    }
}
