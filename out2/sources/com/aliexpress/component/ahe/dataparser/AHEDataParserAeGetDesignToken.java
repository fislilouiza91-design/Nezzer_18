package com.aliexpress.component.ahe.dataparser;

import android.graphics.Color;
import android.text.TextUtils;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v7.b;
import wy1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserAeGetDesignToken.DX_PARSER_AEGETDESIGNTOKEN)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/aliexpress/component/ahe/dataparser/AHEDataParserAeGetDesignToken;", "Lcom/ahe/android/hybridengine/expression/parser/AHEAbsDataParser;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "dinamicParams", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Companion", "a", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEDataParserAeGetDesignToken extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final long DX_PARSER_AEGETDESIGNTOKEN = -8523349662493203887L;

    /* JADX INFO: renamed from: com.aliexpress.component.ahe.dataparser.AHEDataParserAeGetDesignToken$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @Nullable
        public final Object a(@Nullable Object[] objArr, @Nullable AHERuntimeContext aHERuntimeContext) {
            String string;
            String string2;
            String string3;
            String string4;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1603821535")) {
                return iSurgeon.surgeon$dispatch("-1603821535", new Object[]{this, objArr, aHERuntimeContext});
            }
            if (objArr != null && objArr.length >= 2) {
                String str = (String) objArr[0];
                String str2 = (String) objArr[1];
                Object obj = objArr.length > 2 ? objArr[2] : null;
                if ("color".equals(str)) {
                    if (b.a == null) {
                        try {
                            b.a = JSON.parseObject("{\"name\":\"main\",\"color\":{\"color-brand-primary\":{\"r\":253,\"g\":56,\"b\":79,\"a\":1},\"color-brand-disable\":{\"r\":255,\"g\":181,\"b\":187,\"a\":1},\"color-brand-bg\":{\"r\":255,\"g\":230,\"b\":231,\"a\":1},\"color-grey-1\":{\"r\":245,\"g\":245,\"b\":245,\"a\":1},\"color-grey-2\":{\"r\":235,\"g\":235,\"b\":235,\"a\":1},\"color-grey-3\":{\"r\":204,\"g\":204,\"b\":204,\"a\":1},\"color-grey-6\":{\"r\":117,\"g\":117,\"b\":117,\"a\":1},\"color-grey-10\":{\"r\":25,\"g\":25,\"b\":25,\"a\":1},\"color-function-1-1\":{\"r\":0,\"g\":153,\"b\":102,\"a\":1},\"color-function-2-1\":{\"r\":49,\"g\":112,\"b\":238,\"a\":1},\"color-function-3-1\":{\"r\":255,\"g\":85,\"b\":0,\"a\":1},\"color-mask-black-1\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-2\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-3\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-4\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-5\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-white-1\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-2\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-3\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-4\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-5\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-black\":{\"r\":0,\"g\":0,\"b\":0,\"a\":1},\"color-white\":{\"r\":255,\"g\":255,\"b\":255,\"a\":1},\"color-Transparent\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-function-1-2\":{\"r\":215,\"g\":232,\"b\":223,\"a\":1},\"color-function-4-1\":{\"r\":206,\"g\":112,\"b\":57,\"a\":1},\"color-function-4-2\":{\"r\":244,\"g\":218,\"b\":204,\"a\":1},\"color-function-3-2\":{\"r\":255,\"g\":221,\"b\":201,\"a\":1},\"color-function-2-2\":{\"r\":202,\"g\":220,\"b\":254,\"a\":1},\"color-function-1-3\":{\"r\":238,\"g\":250,\"b\":246,\"a\":1},\"color-function-2-13\":{\"r\":235,\"g\":241,\"b\":255,\"a\":1},\"color-function-3-3\":{\"r\":255,\"g\":241,\"b\":235,\"a\":1},\"color-function-4-13\":{\"r\":255,\"g\":242,\"b\":235,\"a\":1}},\"corner\":{\"corner-xs\":4,\"corner-s\":8,\"corner-m\":16,\"corner-l\":32,\"corner-xl\":1000,\"corner-l-top\":{\"topleft\":32,\"topright\":32,\"bottomleft\":0,\"bottomright\":0},\"corner-l-right\":{\"topleft\":0,\"topright\":32,\"bottomleft\":32,\"bottomright\":0},\"corner-m-left\":{\"topleft\":16,\"topright\":0,\"bottomleft\":0,\"bottomright\":16}},\"shadow\":{\"shadow-1-down\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":1},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-1-up\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":-1},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-2-down\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":4},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-2-up\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":-4},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}}},\"font\":{\"family\":\"-apple-system,BlinkMacSystemFont,SF Pro Display,SF Pro,SF UI,Alibaba sans,Segoe UI,Ubuntu,Helvetica,Arial,sans-serif\",\"lineheight\":{\"font-lineheight-1\":14,\"font-lineheight-2\":16,\"font-lineheight-3\":19,\"font-lineheight-4\":22,\"font-lineheight-5\":28,\"font-lineheight-6\":32,\"font-lineheight-7\":38,\"font-lineheight-8\":44,\"font-lineheight-9\":48,\"font-lineheight-10\":56,\"font-lineheight-11\":68},\"size\":{\"font-size-10\":60,\"font-size-9\":48,\"font-size-8\":40,\"font-size-7\":36,\"font-size-6\":30,\"font-size-5\":24,\"font-size-4\":20,\"font-size-3\":18,\"font-size-2\":15,\"font-size-1\":12,\"font-icon-size-1\":32,\"font-icon-size-2\":16},\"weight\":{\"font-weight-thin\":200,\"font-weight-regular\":400,\"font-weight-bold\":700,\"font-weight-black\":900}},\"icon\":{\"icon-small\":32,\"icon-normal\":48},\"line\":{\"line-s\":1,\"line-m\":2,\"line-l\":3,\"line-xl\":16,\"line-xs\":0},\"size\":{\"s-1\":4,\"s-2\":8,\"s-3\":12,\"s-4\":16,\"s-5\":24,\"s-6\":32,\"s-7\":48,\"s-8\":64,\"s-9\":80,\"s-10\":96}}");
                        } catch (Throwable th) {
                            Result.constructor-impl(g.a(th));
                        }
                    }
                    JSONObject jSONObject = b.a;
                    if (jSONObject != null) {
                        Object obj2 = jSONObject.get(str);
                        JSONObject jSONObject2 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                        Object obj3 = jSONObject2 == null ? null : jSONObject2.get(str2);
                        JSONObject jSONObject3 = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
                        if (jSONObject3 != null) {
                            Object obj4 = jSONObject3.get("a");
                            String string5 = obj4 == null ? null : obj4.toString();
                            Object obj5 = jSONObject3.get("r");
                            String string6 = obj5 == null ? null : obj5.toString();
                            Object obj6 = jSONObject3.get("g");
                            String string7 = obj6 == null ? null : obj6.toString();
                            Object obj7 = jSONObject3.get("b");
                            String string8 = obj7 == null ? null : obj7.toString();
                            if (!TextUtils.isEmpty(string5) && !TextUtils.isEmpty(string6) && !TextUtils.isEmpty(string7) && !TextUtils.isEmpty(string8)) {
                                i.c(string5);
                                int i = Integer.parseInt(string5) * CommonSearchBar.STROKE_ALPHA_OPAQUE;
                                i.c(string6);
                                int i2 = Integer.parseInt(string6);
                                i.c(string7);
                                int i3 = Integer.parseInt(string7);
                                i.c(string8);
                                int i4 = Integer.parseInt(string8);
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "1602951607")) {
                                    return (String) iSurgeon2.surgeon$dispatch("1602951607", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
                                }
                                int iArgb = Color.argb(i, i2, i3, i4);
                                byte[] bArr = d.a;
                                String hexString = Integer.toHexString(iArgb);
                                i.e(hexString, "Integer.toHexString(this)");
                                return i.l(hexString, "#");
                            }
                        }
                        return obj;
                    }
                }
                if ("corner".equals(str)) {
                    if (b.a == null) {
                        try {
                            b.a = JSON.parseObject("{\"name\":\"main\",\"color\":{\"color-brand-primary\":{\"r\":253,\"g\":56,\"b\":79,\"a\":1},\"color-brand-disable\":{\"r\":255,\"g\":181,\"b\":187,\"a\":1},\"color-brand-bg\":{\"r\":255,\"g\":230,\"b\":231,\"a\":1},\"color-grey-1\":{\"r\":245,\"g\":245,\"b\":245,\"a\":1},\"color-grey-2\":{\"r\":235,\"g\":235,\"b\":235,\"a\":1},\"color-grey-3\":{\"r\":204,\"g\":204,\"b\":204,\"a\":1},\"color-grey-6\":{\"r\":117,\"g\":117,\"b\":117,\"a\":1},\"color-grey-10\":{\"r\":25,\"g\":25,\"b\":25,\"a\":1},\"color-function-1-1\":{\"r\":0,\"g\":153,\"b\":102,\"a\":1},\"color-function-2-1\":{\"r\":49,\"g\":112,\"b\":238,\"a\":1},\"color-function-3-1\":{\"r\":255,\"g\":85,\"b\":0,\"a\":1},\"color-mask-black-1\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-2\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-3\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-4\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-5\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-white-1\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-2\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-3\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-4\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-5\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-black\":{\"r\":0,\"g\":0,\"b\":0,\"a\":1},\"color-white\":{\"r\":255,\"g\":255,\"b\":255,\"a\":1},\"color-Transparent\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-function-1-2\":{\"r\":215,\"g\":232,\"b\":223,\"a\":1},\"color-function-4-1\":{\"r\":206,\"g\":112,\"b\":57,\"a\":1},\"color-function-4-2\":{\"r\":244,\"g\":218,\"b\":204,\"a\":1},\"color-function-3-2\":{\"r\":255,\"g\":221,\"b\":201,\"a\":1},\"color-function-2-2\":{\"r\":202,\"g\":220,\"b\":254,\"a\":1},\"color-function-1-3\":{\"r\":238,\"g\":250,\"b\":246,\"a\":1},\"color-function-2-13\":{\"r\":235,\"g\":241,\"b\":255,\"a\":1},\"color-function-3-3\":{\"r\":255,\"g\":241,\"b\":235,\"a\":1},\"color-function-4-13\":{\"r\":255,\"g\":242,\"b\":235,\"a\":1}},\"corner\":{\"corner-xs\":4,\"corner-s\":8,\"corner-m\":16,\"corner-l\":32,\"corner-xl\":1000,\"corner-l-top\":{\"topleft\":32,\"topright\":32,\"bottomleft\":0,\"bottomright\":0},\"corner-l-right\":{\"topleft\":0,\"topright\":32,\"bottomleft\":32,\"bottomright\":0},\"corner-m-left\":{\"topleft\":16,\"topright\":0,\"bottomleft\":0,\"bottomright\":16}},\"shadow\":{\"shadow-1-down\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":1},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-1-up\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":-1},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-2-down\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":4},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-2-up\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":-4},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}}},\"font\":{\"family\":\"-apple-system,BlinkMacSystemFont,SF Pro Display,SF Pro,SF UI,Alibaba sans,Segoe UI,Ubuntu,Helvetica,Arial,sans-serif\",\"lineheight\":{\"font-lineheight-1\":14,\"font-lineheight-2\":16,\"font-lineheight-3\":19,\"font-lineheight-4\":22,\"font-lineheight-5\":28,\"font-lineheight-6\":32,\"font-lineheight-7\":38,\"font-lineheight-8\":44,\"font-lineheight-9\":48,\"font-lineheight-10\":56,\"font-lineheight-11\":68},\"size\":{\"font-size-10\":60,\"font-size-9\":48,\"font-size-8\":40,\"font-size-7\":36,\"font-size-6\":30,\"font-size-5\":24,\"font-size-4\":20,\"font-size-3\":18,\"font-size-2\":15,\"font-size-1\":12,\"font-icon-size-1\":32,\"font-icon-size-2\":16},\"weight\":{\"font-weight-thin\":200,\"font-weight-regular\":400,\"font-weight-bold\":700,\"font-weight-black\":900}},\"icon\":{\"icon-small\":32,\"icon-normal\":48},\"line\":{\"line-s\":1,\"line-m\":2,\"line-l\":3,\"line-xl\":16,\"line-xs\":0},\"size\":{\"s-1\":4,\"s-2\":8,\"s-3\":12,\"s-4\":16,\"s-5\":24,\"s-6\":32,\"s-7\":48,\"s-8\":64,\"s-9\":80,\"s-10\":96}}");
                        } catch (Throwable th2) {
                            Result.constructor-impl(g.a(th2));
                        }
                    }
                    JSONObject jSONObject4 = b.a;
                    if (jSONObject4 != null) {
                        Object obj8 = jSONObject4.get(str);
                        JSONObject jSONObject5 = obj8 instanceof JSONObject ? (JSONObject) obj8 : null;
                        Object obj9 = jSONObject5 != null ? jSONObject5.get(str2) : null;
                        if (obj9 instanceof JSONObject) {
                            JSONObject jSONObject6 = new JSONObject();
                            Companion companion = AHEDataParserAeGetDesignToken.INSTANCE;
                            JSONObject jSONObject7 = (JSONObject) obj9;
                            jSONObject6.put("topLeft", companion.b(jSONObject7, obj == null ? "0" : obj, "topleft"));
                            jSONObject6.put("topRight", companion.b(jSONObject7, obj == null ? "0" : obj, "topright"));
                            jSONObject6.put("bottomLeft", companion.b(jSONObject7, obj == null ? "0" : obj, "bottomleft"));
                            if (obj == null) {
                                obj = "0";
                            }
                            jSONObject6.put("bottomRight", companion.b(jSONObject7, obj, "bottomright"));
                            return jSONObject6;
                        }
                        JSONObject jSONObject8 = new JSONObject();
                        if (obj9 != null && (string3 = obj9.toString()) != null && (string4 = Float.valueOf(Integer.parseInt(string3) / 2.0f).toString()) != null) {
                            obj = string4;
                        }
                        jSONObject8.put("topLeft", obj);
                        jSONObject8.put("topRight", obj);
                        jSONObject8.put("bottomLeft", obj);
                        jSONObject8.put("bottomRight", obj);
                        return jSONObject8;
                    }
                }
                if ("fontsize".equals(str)) {
                    if (b.a == null) {
                        try {
                            b.a = JSON.parseObject("{\"name\":\"main\",\"color\":{\"color-brand-primary\":{\"r\":253,\"g\":56,\"b\":79,\"a\":1},\"color-brand-disable\":{\"r\":255,\"g\":181,\"b\":187,\"a\":1},\"color-brand-bg\":{\"r\":255,\"g\":230,\"b\":231,\"a\":1},\"color-grey-1\":{\"r\":245,\"g\":245,\"b\":245,\"a\":1},\"color-grey-2\":{\"r\":235,\"g\":235,\"b\":235,\"a\":1},\"color-grey-3\":{\"r\":204,\"g\":204,\"b\":204,\"a\":1},\"color-grey-6\":{\"r\":117,\"g\":117,\"b\":117,\"a\":1},\"color-grey-10\":{\"r\":25,\"g\":25,\"b\":25,\"a\":1},\"color-function-1-1\":{\"r\":0,\"g\":153,\"b\":102,\"a\":1},\"color-function-2-1\":{\"r\":49,\"g\":112,\"b\":238,\"a\":1},\"color-function-3-1\":{\"r\":255,\"g\":85,\"b\":0,\"a\":1},\"color-mask-black-1\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-2\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-3\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-4\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-5\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-white-1\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-2\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-3\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-4\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-5\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-black\":{\"r\":0,\"g\":0,\"b\":0,\"a\":1},\"color-white\":{\"r\":255,\"g\":255,\"b\":255,\"a\":1},\"color-Transparent\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-function-1-2\":{\"r\":215,\"g\":232,\"b\":223,\"a\":1},\"color-function-4-1\":{\"r\":206,\"g\":112,\"b\":57,\"a\":1},\"color-function-4-2\":{\"r\":244,\"g\":218,\"b\":204,\"a\":1},\"color-function-3-2\":{\"r\":255,\"g\":221,\"b\":201,\"a\":1},\"color-function-2-2\":{\"r\":202,\"g\":220,\"b\":254,\"a\":1},\"color-function-1-3\":{\"r\":238,\"g\":250,\"b\":246,\"a\":1},\"color-function-2-13\":{\"r\":235,\"g\":241,\"b\":255,\"a\":1},\"color-function-3-3\":{\"r\":255,\"g\":241,\"b\":235,\"a\":1},\"color-function-4-13\":{\"r\":255,\"g\":242,\"b\":235,\"a\":1}},\"corner\":{\"corner-xs\":4,\"corner-s\":8,\"corner-m\":16,\"corner-l\":32,\"corner-xl\":1000,\"corner-l-top\":{\"topleft\":32,\"topright\":32,\"bottomleft\":0,\"bottomright\":0},\"corner-l-right\":{\"topleft\":0,\"topright\":32,\"bottomleft\":32,\"bottomright\":0},\"corner-m-left\":{\"topleft\":16,\"topright\":0,\"bottomleft\":0,\"bottomright\":16}},\"shadow\":{\"shadow-1-down\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":1},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-1-up\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":-1},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-2-down\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":4},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-2-up\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":-4},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}}},\"font\":{\"family\":\"-apple-system,BlinkMacSystemFont,SF Pro Display,SF Pro,SF UI,Alibaba sans,Segoe UI,Ubuntu,Helvetica,Arial,sans-serif\",\"lineheight\":{\"font-lineheight-1\":14,\"font-lineheight-2\":16,\"font-lineheight-3\":19,\"font-lineheight-4\":22,\"font-lineheight-5\":28,\"font-lineheight-6\":32,\"font-lineheight-7\":38,\"font-lineheight-8\":44,\"font-lineheight-9\":48,\"font-lineheight-10\":56,\"font-lineheight-11\":68},\"size\":{\"font-size-10\":60,\"font-size-9\":48,\"font-size-8\":40,\"font-size-7\":36,\"font-size-6\":30,\"font-size-5\":24,\"font-size-4\":20,\"font-size-3\":18,\"font-size-2\":15,\"font-size-1\":12,\"font-icon-size-1\":32,\"font-icon-size-2\":16},\"weight\":{\"font-weight-thin\":200,\"font-weight-regular\":400,\"font-weight-bold\":700,\"font-weight-black\":900}},\"icon\":{\"icon-small\":32,\"icon-normal\":48},\"line\":{\"line-s\":1,\"line-m\":2,\"line-l\":3,\"line-xl\":16,\"line-xs\":0},\"size\":{\"s-1\":4,\"s-2\":8,\"s-3\":12,\"s-4\":16,\"s-5\":24,\"s-6\":32,\"s-7\":48,\"s-8\":64,\"s-9\":80,\"s-10\":96}}");
                        } catch (Throwable th3) {
                            Result.constructor-impl(g.a(th3));
                        }
                    }
                    JSONObject jSONObject9 = b.a;
                    if (jSONObject9 != null) {
                        Object obj10 = jSONObject9.get("font");
                        JSONObject jSONObject10 = obj10 instanceof JSONObject ? (JSONObject) obj10 : null;
                        Object obj11 = jSONObject10 == null ? null : jSONObject10.get("size");
                        JSONObject jSONObject11 = obj11 instanceof JSONObject ? (JSONObject) obj11 : null;
                        if ((jSONObject11 == null ? null : jSONObject11.get(str2)) != null) {
                            Object obj12 = jSONObject11.get(str2);
                            if (obj12 != null && (string2 = obj12.toString()) != null) {
                                return Float.valueOf(Integer.parseInt(string2) / 2.0f).toString();
                            }
                        }
                        return obj;
                    }
                }
                if ("line".equals(str) || "size".equals(str) || AEDetailRichTextBannerItem.TYPE_ICON.equals(str)) {
                    if (b.a == null) {
                        try {
                            b.a = JSON.parseObject("{\"name\":\"main\",\"color\":{\"color-brand-primary\":{\"r\":253,\"g\":56,\"b\":79,\"a\":1},\"color-brand-disable\":{\"r\":255,\"g\":181,\"b\":187,\"a\":1},\"color-brand-bg\":{\"r\":255,\"g\":230,\"b\":231,\"a\":1},\"color-grey-1\":{\"r\":245,\"g\":245,\"b\":245,\"a\":1},\"color-grey-2\":{\"r\":235,\"g\":235,\"b\":235,\"a\":1},\"color-grey-3\":{\"r\":204,\"g\":204,\"b\":204,\"a\":1},\"color-grey-6\":{\"r\":117,\"g\":117,\"b\":117,\"a\":1},\"color-grey-10\":{\"r\":25,\"g\":25,\"b\":25,\"a\":1},\"color-function-1-1\":{\"r\":0,\"g\":153,\"b\":102,\"a\":1},\"color-function-2-1\":{\"r\":49,\"g\":112,\"b\":238,\"a\":1},\"color-function-3-1\":{\"r\":255,\"g\":85,\"b\":0,\"a\":1},\"color-mask-black-1\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-2\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-3\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-4\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-black-5\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-mask-white-1\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-2\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-3\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-4\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-mask-white-5\":{\"r\":255,\"g\":255,\"b\":255,\"a\":0},\"color-black\":{\"r\":0,\"g\":0,\"b\":0,\"a\":1},\"color-white\":{\"r\":255,\"g\":255,\"b\":255,\"a\":1},\"color-Transparent\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0},\"color-function-1-2\":{\"r\":215,\"g\":232,\"b\":223,\"a\":1},\"color-function-4-1\":{\"r\":206,\"g\":112,\"b\":57,\"a\":1},\"color-function-4-2\":{\"r\":244,\"g\":218,\"b\":204,\"a\":1},\"color-function-3-2\":{\"r\":255,\"g\":221,\"b\":201,\"a\":1},\"color-function-2-2\":{\"r\":202,\"g\":220,\"b\":254,\"a\":1},\"color-function-1-3\":{\"r\":238,\"g\":250,\"b\":246,\"a\":1},\"color-function-2-13\":{\"r\":235,\"g\":241,\"b\":255,\"a\":1},\"color-function-3-3\":{\"r\":255,\"g\":241,\"b\":235,\"a\":1},\"color-function-4-13\":{\"r\":255,\"g\":242,\"b\":235,\"a\":1}},\"corner\":{\"corner-xs\":4,\"corner-s\":8,\"corner-m\":16,\"corner-l\":32,\"corner-xl\":1000,\"corner-l-top\":{\"topleft\":32,\"topright\":32,\"bottomleft\":0,\"bottomright\":0},\"corner-l-right\":{\"topleft\":0,\"topright\":32,\"bottomleft\":32,\"bottomright\":0},\"corner-m-left\":{\"topleft\":16,\"topright\":0,\"bottomleft\":0,\"bottomright\":16}},\"shadow\":{\"shadow-1-down\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":1},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-1-up\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":-1},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-2-down\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":4},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}},\"shadow-2-up\":{\"radius\":0,\"offset\":{\"x\":0,\"y\":-4},\"color\":{\"r\":0,\"g\":0,\"b\":0,\"a\":0}}},\"font\":{\"family\":\"-apple-system,BlinkMacSystemFont,SF Pro Display,SF Pro,SF UI,Alibaba sans,Segoe UI,Ubuntu,Helvetica,Arial,sans-serif\",\"lineheight\":{\"font-lineheight-1\":14,\"font-lineheight-2\":16,\"font-lineheight-3\":19,\"font-lineheight-4\":22,\"font-lineheight-5\":28,\"font-lineheight-6\":32,\"font-lineheight-7\":38,\"font-lineheight-8\":44,\"font-lineheight-9\":48,\"font-lineheight-10\":56,\"font-lineheight-11\":68},\"size\":{\"font-size-10\":60,\"font-size-9\":48,\"font-size-8\":40,\"font-size-7\":36,\"font-size-6\":30,\"font-size-5\":24,\"font-size-4\":20,\"font-size-3\":18,\"font-size-2\":15,\"font-size-1\":12,\"font-icon-size-1\":32,\"font-icon-size-2\":16},\"weight\":{\"font-weight-thin\":200,\"font-weight-regular\":400,\"font-weight-bold\":700,\"font-weight-black\":900}},\"icon\":{\"icon-small\":32,\"icon-normal\":48},\"line\":{\"line-s\":1,\"line-m\":2,\"line-l\":3,\"line-xl\":16,\"line-xs\":0},\"size\":{\"s-1\":4,\"s-2\":8,\"s-3\":12,\"s-4\":16,\"s-5\":24,\"s-6\":32,\"s-7\":48,\"s-8\":64,\"s-9\":80,\"s-10\":96}}");
                        } catch (Throwable th4) {
                            Result.constructor-impl(g.a(th4));
                        }
                    }
                    JSONObject jSONObject12 = b.a;
                    if (jSONObject12 != null) {
                        Object obj13 = jSONObject12.get(str);
                        JSONObject jSONObject13 = obj13 instanceof JSONObject ? (JSONObject) obj13 : null;
                        if ((jSONObject13 == null ? null : jSONObject13.get(str2)) != null) {
                            Object obj14 = jSONObject13.get(str2);
                            if (obj14 != null && (string = obj14.toString()) != null) {
                                return Float.valueOf(Integer.parseInt(string) / 2.0f).toString();
                            }
                        }
                        return obj;
                    }
                }
            }
            return null;
        }

        public final Object b(JSONObject jSONObject, Object obj, String str) {
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1495256523")) {
                return iSurgeon.surgeon$dispatch("1495256523", new Object[]{this, jSONObject, str, obj});
            }
            if (jSONObject.get(str) == null) {
                return obj;
            }
            Object obj2 = jSONObject.get(str);
            if (obj2 == null || (string = obj2.toString()) == null) {
                return null;
            }
            return Float.valueOf(Integer.parseInt(string) / 2.0f).toString();
        }
    }

    @JvmStatic
    @Nullable
    public static final Object aheEvalWithArgs(@Nullable Object[] objArr, @Nullable AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "323467929") ? iSurgeon.surgeon$dispatch("323467929", new Object[]{objArr, aHERuntimeContext}) : INSTANCE.a(objArr, aHERuntimeContext);
    }

    @Nullable
    public Object evalWithArgs(@Nullable Object[] operationList, @Nullable AHERuntimeContext dinamicParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "311699263") ? iSurgeon.surgeon$dispatch("311699263", new Object[]{this, operationList, dinamicParams}) : INSTANCE.a(operationList, dinamicParams);
    }
}
