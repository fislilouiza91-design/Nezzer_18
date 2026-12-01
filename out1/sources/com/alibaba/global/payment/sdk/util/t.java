package com.alibaba.global.payment.sdk.util;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.pojo.RegexItemData;
import com.alibaba.global.payment.sdk.pojo.SimpleInputFieldViewData;
import com.alibaba.global.payment.sdk.pojo.ValidInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nUltronUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UltronUtils.kt\ncom/alibaba/global/payment/sdk/util/UltronUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1864#2,3:97\n*S KotlinDebug\n*F\n+ 1 UltronUtils.kt\ncom/alibaba/global/payment/sdk/util/UltronUtils\n*L\n45#1:97,3\n*E\n"})
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final RegexItemData a(@Nullable String str, @Nullable SimpleInputFieldViewData simpleInputFieldViewData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31326901")) {
            return (RegexItemData) iSurgeon.surgeon$dispatch("-31326901", new Object[]{str, simpleInputFieldViewData});
        }
        if (simpleInputFieldViewData == null) {
            return null;
        }
        return b(str, simpleInputFieldViewData.regexItemDataList);
    }

    @JvmStatic
    @Nullable
    public static final RegexItemData b(@Nullable String str, @Nullable List<? extends RegexItemData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623215808")) {
            return (RegexItemData) iSurgeon.surgeon$dispatch("-623215808", new Object[]{str, list});
        }
        if (list != null && !list.isEmpty()) {
            for (RegexItemData regexItemData : list) {
                if (regexItemData != null && !TextUtils.isEmpty(regexItemData.regex)) {
                    try {
                        if (!Pattern.compile(regexItemData.regex).matcher(str).matches()) {
                            return regexItemData;
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final boolean c(@NotNull IDMComponent iDMComponent, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1783605097")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1783605097", new Object[]{str, iDMComponent})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, "tag");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        if (!str.equals(iDMComponent.getTag())) {
            if (!str.equals("native$" + iDMComponent.getTag())) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    @Nullable
    public static final List<RegexItemData> d(@Nullable IDMComponent iDMComponent, @Nullable String str) {
        List<String> msgList;
        List<String> regexList;
        List<String> fieldsList;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333761298")) {
            return (List) iSurgeon.surgeon$dispatch("333761298", new Object[]{iDMComponent, str});
        }
        ArrayList arrayList = null;
        if (iDMComponent != null && iDMComponent.getData() != null && !TextUtils.isEmpty(str)) {
            String string = iDMComponent.getData().getString("validate");
            if (!TextUtils.isEmpty(string)) {
                try {
                    Object object = JSON.parseObject(string, (Class<Object>) ValidInfo.class);
                    kotlin.jvm.internal.i.e(object, "parseObject<ValidInfo>(v…   ValidInfo::class.java)");
                    ValidInfo validInfo = (ValidInfo) object;
                    List<String> fieldsList2 = validInfo.getFieldsList();
                    if ((fieldsList2 == null || !fieldsList2.isEmpty()) && (((msgList = validInfo.getMsgList()) == null || !msgList.isEmpty()) && ((regexList = validInfo.getRegexList()) == null || !regexList.isEmpty()))) {
                        List<String> fieldsList3 = validInfo.getFieldsList();
                        Integer numValueOf = fieldsList3 != null ? Integer.valueOf(fieldsList3.size()) : null;
                        List<String> msgList2 = validInfo.getMsgList();
                        if (kotlin.jvm.internal.i.a(numValueOf, msgList2 != null ? Integer.valueOf(msgList2.size()) : null)) {
                            List<String> msgList3 = validInfo.getMsgList();
                            Integer numValueOf2 = msgList3 != null ? Integer.valueOf(msgList3.size()) : null;
                            List<String> regexList2 = validInfo.getRegexList();
                            if (kotlin.jvm.internal.i.a(numValueOf2, regexList2 != null ? Integer.valueOf(regexList2.size()) : null) && (fieldsList = validInfo.getFieldsList()) != null) {
                                ArrayList arrayList2 = null;
                                for (Object obj : fieldsList) {
                                    try {
                                        int i11 = i10 + 1;
                                        if (i10 < 0) {
                                            kotlin.collections.r.l();
                                            throw null;
                                        }
                                        List<String> fieldsList4 = validInfo.getFieldsList();
                                        kotlin.jvm.internal.i.c(fieldsList4);
                                        if (TextUtils.equals(fieldsList4.get(i10), str)) {
                                            List<String> regexList3 = validInfo.getRegexList();
                                            kotlin.jvm.internal.i.c(regexList3);
                                            String str2 = regexList3.get(i10);
                                            List<String> msgList4 = validInfo.getMsgList();
                                            kotlin.jvm.internal.i.c(msgList4);
                                            String str3 = msgList4.get(i10);
                                            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                RegexItemData regexItemData = new RegexItemData();
                                                regexItemData.msg = str3;
                                                regexItemData.regex = str2;
                                                arrayList2.add(regexItemData);
                                            }
                                        }
                                        i10 = i11;
                                    } catch (Exception e10) {
                                        e = e10;
                                        arrayList = arrayList2;
                                        e.printStackTrace();
                                        return arrayList;
                                    }
                                }
                                return arrayList2;
                            }
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
        }
        return arrayList;
    }
}
