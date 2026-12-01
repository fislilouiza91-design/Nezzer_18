package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class EnumDeserializer implements ObjectDeserializer {
    private final Class<?> enumClass;
    protected long[] enumNameHashCodes;
    protected final Enum[] enums;
    protected final Enum[] ordinalEnums;

    public EnumDeserializer(Class<?> cls) {
        this.enumClass = cls;
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        this.ordinalEnums = enumArr;
        int length = enumArr.length;
        long[] jArr = new long[length];
        this.enumNameHashCodes = new long[enumArr.length];
        int i10 = 0;
        while (true) {
            Enum[] enumArr2 = this.ordinalEnums;
            if (i10 >= enumArr2.length) {
                break;
            }
            String strName = enumArr2[i10].name();
            long jCharAt = -3750763034362895579L;
            for (int i11 = 0; i11 < strName.length(); i11++) {
                jCharAt = (jCharAt ^ ((long) strName.charAt(i11))) * 1099511628211L;
            }
            jArr[i10] = jCharAt;
            this.enumNameHashCodes[i10] = jCharAt;
            i10++;
        }
        Arrays.sort(this.enumNameHashCodes);
        this.enums = new Enum[this.ordinalEnums.length];
        for (int i12 = 0; i12 < this.enumNameHashCodes.length; i12++) {
            for (int i13 = 0; i13 < length; i13++) {
                if (this.enumNameHashCodes[i12] == jArr[i13]) {
                    this.enums[i12] = this.ordinalEnums[i13];
                    break;
                }
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        try {
            JSONLexer jSONLexer = defaultJSONParser.lexer;
            int i10 = jSONLexer.token;
            if (i10 == 2) {
                int iIntValue = jSONLexer.intValue();
                jSONLexer.nextToken(16);
                if (iIntValue >= 0) {
                    Object[] objArr = this.ordinalEnums;
                    if (iIntValue <= objArr.length) {
                        return (T) objArr[iIntValue];
                    }
                }
                throw new JSONException("parse enum " + this.enumClass.getName() + " error, value : " + iIntValue);
            }
            if (i10 != 4) {
                if (i10 == 8) {
                    jSONLexer.nextToken(16);
                    return null;
                }
                throw new JSONException("parse enum " + this.enumClass.getName() + " error, value : " + defaultJSONParser.parse());
            }
            String strStringVal = jSONLexer.stringVal();
            jSONLexer.nextToken(16);
            if (strStringVal.length() == 0) {
                return null;
            }
            long jCharAt = -3750763034362895579L;
            for (int i11 = 0; i11 < strStringVal.length(); i11++) {
                jCharAt = (jCharAt ^ ((long) strStringVal.charAt(i11))) * 1099511628211L;
            }
            int iBinarySearch = Arrays.binarySearch(this.enumNameHashCodes, jCharAt);
            if (iBinarySearch < 0) {
                return null;
            }
            return (T) this.enums[iBinarySearch];
        } catch (JSONException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }
}
