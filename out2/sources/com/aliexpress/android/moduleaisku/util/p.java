package com.aliexpress.android.moduleaisku.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.kerneldata.GalaxyAmount;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitPayment;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.pojo.Amount;
import com.aliexpress.common.util.CurrencyConstants;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.service.nav.Nav;
import java.text.MessageFormat;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final p a = new p();

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final String a(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1956002108")) {
            return (String) iSurgeon.surgeon$dispatch("-1956002108", new Object[]{this, str, str2, str3});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str == null ? InitSecurityBridge.BLANK_STRING : str;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1353045945")) {
            str = (String) iSurgeon2.surgeon$dispatch("-1353045945", new Object[]{this, str, str2});
        } else if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Uri uri = Uri.parse(str);
            Uri.Builder builder = new Uri.Builder();
            builder.scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).fragment(uri.getFragment());
            for (String str4 : uri.getQueryParameterNames()) {
                if (!str2.equals(str4)) {
                    builder.appendQueryParameter(str4, uri.getQueryParameter(str4));
                }
            }
            str = builder.toString();
            kotlin.jvm.internal.i.e(str, "builder.toString()");
        } else if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return str;
        }
        String string = Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).toString();
        kotlin.jvm.internal.i.e(string, "{\n            val builde…lue).toString()\n        }");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018c  */
    /* JADX WARN: Code duplicated, block: B:103:0x019a  */
    /* JADX WARN: Code duplicated, block: B:105:0x019d  */
    /* JADX WARN: Code duplicated, block: B:106:0x019f  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01df  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:125:0x0203  */
    /* JADX WARN: Code duplicated, block: B:129:0x0212  */
    /* JADX WARN: Code duplicated, block: B:131:0x0218  */
    /* JADX WARN: Code duplicated, block: B:132:0x021a  */
    /* JADX WARN: Code duplicated, block: B:134:0x021d  */
    /* JADX WARN: Code duplicated, block: B:161:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7 A[Catch: all -> 0x00bc, TRY_ENTER, TryCatch #2 {all -> 0x00bc, blocks: (B:33:0x00ae, B:35:0x00b7, B:42:0x00c7, B:45:0x00cd, B:52:0x00e1, B:54:0x00e7), top: B:203:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd A[Catch: all -> 0x00bc, TRY_LEAVE, TryCatch #2 {all -> 0x00bc, blocks: (B:33:0x00ae, B:35:0x00b7, B:42:0x00c7, B:45:0x00cd, B:52:0x00e1, B:54:0x00e7), top: B:203:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db A[Catch: all -> 0x015f, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x015f, blocks: (B:31:0x00a5, B:40:0x00c3, B:50:0x00db, B:57:0x00f1), top: B:207:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:63:0x010a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0134 A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:60:0x00f9, B:66:0x0111, B:68:0x0115, B:69:0x011a, B:71:0x011e, B:72:0x0123, B:74:0x0127, B:75:0x012c, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:82:0x0141, B:83:0x0146, B:85:0x014a, B:86:0x014f), top: B:200:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0138 A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:60:0x00f9, B:66:0x0111, B:68:0x0115, B:69:0x011a, B:71:0x011e, B:72:0x0123, B:74:0x0127, B:75:0x012c, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:82:0x0141, B:83:0x0146, B:85:0x014a, B:86:0x014f), top: B:200:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x013d A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:60:0x00f9, B:66:0x0111, B:68:0x0115, B:69:0x011a, B:71:0x011e, B:72:0x0123, B:74:0x0127, B:75:0x012c, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:82:0x0141, B:83:0x0146, B:85:0x014a, B:86:0x014f), top: B:200:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0141 A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:60:0x00f9, B:66:0x0111, B:68:0x0115, B:69:0x011a, B:71:0x011e, B:72:0x0123, B:74:0x0127, B:75:0x012c, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:82:0x0141, B:83:0x0146, B:85:0x014a, B:86:0x014f), top: B:200:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0146 A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:60:0x00f9, B:66:0x0111, B:68:0x0115, B:69:0x011a, B:71:0x011e, B:72:0x0123, B:74:0x0127, B:75:0x012c, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:82:0x0141, B:83:0x0146, B:85:0x014a, B:86:0x014f), top: B:200:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x014a A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:60:0x00f9, B:66:0x0111, B:68:0x0115, B:69:0x011a, B:71:0x011e, B:72:0x0123, B:74:0x0127, B:75:0x012c, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:82:0x0141, B:83:0x0146, B:85:0x014a, B:86:0x014f), top: B:200:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x014f A[Catch: all -> 0x0107, TRY_LEAVE, TryCatch #0 {all -> 0x0107, blocks: (B:60:0x00f9, B:66:0x0111, B:68:0x0115, B:69:0x011a, B:71:0x011e, B:72:0x0123, B:74:0x0127, B:75:0x012c, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:82:0x0141, B:83:0x0146, B:85:0x014a, B:86:0x014f), top: B:200:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0175  */
    /* JADX WARN: Code duplicated, block: B:98:0x0186  */
    public final void b(@NotNull Context context, @Nullable JSONObject jSONObject, @Nullable GalaxySKUInfo galaxySKUInfo, @Nullable String str) {
        String string;
        String string2;
        char c;
        String str2;
        String str3;
        String str4;
        JSONObject jSONObject2;
        String string3;
        StringBuilder sb;
        String string4;
        boolean z;
        String str5;
        Object objJ;
        JSONObject jSONObject3;
        ProductDetail.PriceUnit priceUnit;
        JSONObject jSONObject4;
        ProductDetail.ActivityOption activityOption;
        JSONObject jSONObject5;
        boolean zA;
        Amount amount;
        Amount amount2;
        Amount amount3;
        String localPriceView;
        JSONObject jSONObject6;
        ISurgeon iSurgeon;
        JSONObject jSONObject7;
        Integer integer;
        int iIntValue;
        JSONObject jSONObject8;
        String string5;
        JSONObject jSONObject9;
        GalaxyAmount displayPrice;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1369796424")) {
            iSurgeon2.surgeon$dispatch("-1369796424", new Object[]{this, context, jSONObject, galaxySKUInfo, str});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject10 = jSONObject.getJSONObject(galaxySKUInfo != null ? "itemInfo" : "productInfo");
        if (jSONObject10 != null) {
            string = jSONObject10.getString("detailUrl");
            string2 = jSONObject10.getString("defaultImageUrl");
        } else {
            string = InitSecurityBridge.BLANK_STRING;
            string2 = null;
        }
        if (string2 == null) {
            string2 = jSONObject.getString("defaultImageUrl");
        }
        String str6 = string2;
        boolean z2 = galaxySKUInfo != null;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1098061292")) {
            string4 = (String) iSurgeon3.surgeon$dispatch("1098061292", new Object[]{this, jSONObject, Boolean.valueOf(z2)});
            c = 0;
        } else {
            if (com.alibaba.aliexpresshd.push.o.b("detail_share", "product_detail_share_attach_extra", "true")) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1623269507")) {
                    str2 = (String) iSurgeon4.surgeon$dispatch("1623269507", new Object[]{this, jSONObject});
                } else {
                    try {
                        JSONObject jSONObject11 = jSONObject.getJSONObject("priceInfo");
                        if (jSONObject11 != null) {
                            try {
                                JSONArray jSONArray = jSONObject11.getJSONArray("priceOptions");
                                if (jSONArray != null) {
                                    objJ = kotlin.collections.y.J(0, jSONArray);
                                } else {
                                    objJ = null;
                                }
                                if (objJ instanceof JSONObject) {
                                    jSONObject3 = (JSONObject) objJ;
                                } else {
                                    jSONObject3 = null;
                                }
                                if (jSONObject3 != null) {
                                    priceUnit = (ProductDetail.PriceUnit) jSONObject3.toJavaObject(ProductDetail.PriceUnit.class);
                                } else {
                                    priceUnit = null;
                                }
                                if (priceUnit == null) {
                                    str2 = null;
                                } else {
                                    jSONObject4 = jSONObject.getJSONObject("promotionInfo");
                                    if (jSONObject4 != null || (jSONObject6 = jSONObject4.getJSONObject("activityOption")) == null) {
                                        activityOption = null;
                                    } else {
                                        activityOption = (ProductDetail.ActivityOption) jSONObject6.toJavaObject(ProductDetail.ActivityOption.class);
                                    }
                                    jSONObject5 = jSONObject.getJSONObject("promotionInfo");
                                    if (jSONObject5 != null) {
                                        c = 0;
                                        try {
                                            zA = kotlin.jvm.internal.i.a(jSONObject5.getBoolean("hasDiscountActivity"), Boolean.TRUE);
                                        } catch (Throwable th) {
                                            th = th;
                                            str5 = null;
                                        }
                                    } else {
                                        c = 0;
                                        zA = false;
                                    }
                                    if (zA || activityOption == null) {
                                        amount = priceUnit.previewMinAmount;
                                        if (amount != null) {
                                            localPriceView = CurrencyConstants.getLocalPriceView(amount);
                                        } else {
                                            amount2 = priceUnit.previewMaxAmount;
                                            if (amount2 != null) {
                                                localPriceView = CurrencyConstants.getLocalPriceView(amount2);
                                            } else {
                                                amount3 = priceUnit.minAmount;
                                                if (amount3 != null) {
                                                    localPriceView = CurrencyConstants.getLocalPriceView(amount3);
                                                } else {
                                                    localPriceView = CurrencyConstants.getLocalPriceView(priceUnit.maxAmount);
                                                }
                                            }
                                        }
                                    } else {
                                        Amount amount4 = activityOption.previewActMinAmount;
                                        if (amount4 != null) {
                                            localPriceView = CurrencyConstants.getLocalPriceView(amount4);
                                        } else {
                                            Amount amount5 = activityOption.previewActMaxAmount;
                                            if (amount5 != null) {
                                                localPriceView = CurrencyConstants.getLocalPriceView(amount5);
                                            } else {
                                                Amount amount6 = activityOption.actMinAmount;
                                                localPriceView = amount6 != null ? CurrencyConstants.getLocalPriceView(amount6) : CurrencyConstants.getLocalPriceView(activityOption.actMaxAmount);
                                            }
                                        }
                                    }
                                    str5 = localPriceView;
                                    try {
                                        Result.constructor-impl(kotlin.l.a);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        Result.constructor-impl(kotlin.g.a(th));
                                    }
                                    str2 = str5;
                                    iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "-1161625066")) {
                                        Object[] objArr = new Object[3];
                                        objArr[c] = this;
                                        objArr[1] = jSONObject;
                                        objArr[2] = Boolean.TRUE;
                                        str3 = (String) iSurgeon.surgeon$dispatch("-1161625066", objArr);
                                    } else {
                                        jSONObject7 = jSONObject.getJSONObject("promotionInfo");
                                        if (jSONObject7 != null || (jSONObject8 = jSONObject7.getJSONObject("activityOption")) == null) {
                                            integer = null;
                                        } else {
                                            integer = jSONObject8.getInteger("discount");
                                        }
                                        if (integer == null) {
                                            iIntValue = 0;
                                        } else {
                                            iIntValue = integer.intValue();
                                        }
                                        if (iIntValue > 0) {
                                            String string6 = com.aidc.immortal.a.a.getString(2131887549);
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(iIntValue);
                                            sb2.append('%');
                                            String string7 = sb2.toString();
                                            Object[] objArr2 = new Object[1];
                                            objArr2[c] = string7;
                                            str3 = MessageFormat.format(string6, objArr2);
                                        }
                                    }
                                    if (z2) {
                                        str4 = "itemInfo";
                                    } else {
                                        str4 = "productInfo";
                                    }
                                    jSONObject2 = jSONObject.getJSONObject(str4);
                                    if (jSONObject2 != null) {
                                        string3 = jSONObject2.getString("subject");
                                    } else {
                                        string3 = null;
                                    }
                                    sb = new StringBuilder();
                                    if (!TextUtils.isEmpty(str2)) {
                                        sb.append(str2);
                                        sb.append(" ");
                                    }
                                    if (!TextUtils.isEmpty(str3)) {
                                        if (!TextUtils.isEmpty(sb.toString())) {
                                            sb.append(" ");
                                        }
                                        sb.append(str3);
                                        sb.append(" ");
                                    }
                                    if (!TextUtils.isEmpty(string3)) {
                                        if (sb.length() > 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            sb.append("| ");
                                        }
                                        sb.append(string3);
                                    }
                                    string4 = sb.toString();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str5 = null;
                                c = 0;
                            }
                            str5 = null;
                            Result.constructor-impl(kotlin.g.a(th));
                            str2 = str5;
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1161625066")) {
                                Object[] objArr3 = new Object[3];
                                objArr3[c] = this;
                                objArr3[1] = jSONObject;
                                objArr3[2] = Boolean.TRUE;
                                str3 = (String) iSurgeon.surgeon$dispatch("-1161625066", objArr3);
                            } else {
                                jSONObject7 = jSONObject.getJSONObject("promotionInfo");
                                if (jSONObject7 != null) {
                                    integer = null;
                                } else {
                                    integer = null;
                                }
                                if (integer == null) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = integer.intValue();
                                }
                                if (iIntValue > 0) {
                                    String string8 = com.aidc.immortal.a.a.getString(2131887549);
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(iIntValue);
                                    sb3.append('%');
                                    String string9 = sb3.toString();
                                    Object[] objArr4 = new Object[1];
                                    objArr4[c] = string9;
                                    str3 = MessageFormat.format(string8, objArr4);
                                }
                            }
                            if (z2) {
                                str4 = "itemInfo";
                            } else {
                                str4 = "productInfo";
                            }
                            jSONObject2 = jSONObject.getJSONObject(str4);
                            if (jSONObject2 != null) {
                                string3 = jSONObject2.getString("subject");
                            } else {
                                string3 = null;
                            }
                            sb = new StringBuilder();
                            if (!TextUtils.isEmpty(str2)) {
                                sb.append(str2);
                                sb.append(" ");
                            }
                            if (!TextUtils.isEmpty(str3)) {
                                if (!TextUtils.isEmpty(sb.toString())) {
                                    sb.append(" ");
                                }
                                sb.append(str3);
                                sb.append(" ");
                            }
                            if (!TextUtils.isEmpty(string3)) {
                                if (sb.length() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    sb.append("| ");
                                }
                                sb.append(string3);
                            }
                            string4 = sb.toString();
                        } else {
                            objJ = null;
                            if (objJ instanceof JSONObject) {
                                jSONObject3 = (JSONObject) objJ;
                            } else {
                                jSONObject3 = null;
                            }
                            if (jSONObject3 != null) {
                                priceUnit = (ProductDetail.PriceUnit) jSONObject3.toJavaObject(ProductDetail.PriceUnit.class);
                            } else {
                                priceUnit = null;
                            }
                            if (priceUnit == null) {
                                str2 = null;
                            } else {
                                jSONObject4 = jSONObject.getJSONObject("promotionInfo");
                                if (jSONObject4 != null) {
                                    activityOption = null;
                                } else {
                                    activityOption = null;
                                }
                                jSONObject5 = jSONObject.getJSONObject("promotionInfo");
                                if (jSONObject5 != null) {
                                    c = 0;
                                    zA = kotlin.jvm.internal.i.a(jSONObject5.getBoolean("hasDiscountActivity"), Boolean.TRUE);
                                } else {
                                    c = 0;
                                    zA = false;
                                }
                                if (zA) {
                                    amount = priceUnit.previewMinAmount;
                                    if (amount != null) {
                                        localPriceView = CurrencyConstants.getLocalPriceView(amount);
                                    } else {
                                        amount2 = priceUnit.previewMaxAmount;
                                        if (amount2 != null) {
                                            localPriceView = CurrencyConstants.getLocalPriceView(amount2);
                                        } else {
                                            amount3 = priceUnit.minAmount;
                                            if (amount3 != null) {
                                                localPriceView = CurrencyConstants.getLocalPriceView(amount3);
                                            } else {
                                                localPriceView = CurrencyConstants.getLocalPriceView(priceUnit.maxAmount);
                                            }
                                        }
                                    }
                                } else {
                                    amount = priceUnit.previewMinAmount;
                                    if (amount != null) {
                                        localPriceView = CurrencyConstants.getLocalPriceView(amount);
                                    } else {
                                        amount2 = priceUnit.previewMaxAmount;
                                        if (amount2 != null) {
                                            localPriceView = CurrencyConstants.getLocalPriceView(amount2);
                                        } else {
                                            amount3 = priceUnit.minAmount;
                                            if (amount3 != null) {
                                                localPriceView = CurrencyConstants.getLocalPriceView(amount3);
                                            } else {
                                                localPriceView = CurrencyConstants.getLocalPriceView(priceUnit.maxAmount);
                                            }
                                        }
                                    }
                                }
                                str5 = localPriceView;
                                Result.constructor-impl(kotlin.l.a);
                                str2 = str5;
                                iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1161625066")) {
                                    Object[] objArr5 = new Object[3];
                                    objArr5[c] = this;
                                    objArr5[1] = jSONObject;
                                    objArr5[2] = Boolean.TRUE;
                                    str3 = (String) iSurgeon.surgeon$dispatch("-1161625066", objArr5);
                                } else {
                                    jSONObject7 = jSONObject.getJSONObject("promotionInfo");
                                    if (jSONObject7 != null) {
                                        integer = null;
                                    } else {
                                        integer = null;
                                    }
                                    if (integer == null) {
                                        iIntValue = 0;
                                    } else {
                                        iIntValue = integer.intValue();
                                    }
                                    if (iIntValue > 0) {
                                        String string10 = com.aidc.immortal.a.a.getString(2131887549);
                                        StringBuilder sb4 = new StringBuilder();
                                        sb4.append(iIntValue);
                                        sb4.append('%');
                                        String string11 = sb4.toString();
                                        Object[] objArr6 = new Object[1];
                                        objArr6[c] = string11;
                                        str3 = MessageFormat.format(string10, objArr6);
                                    }
                                }
                                if (z2) {
                                    str4 = "itemInfo";
                                } else {
                                    str4 = "productInfo";
                                }
                                jSONObject2 = jSONObject.getJSONObject(str4);
                                if (jSONObject2 != null) {
                                    string3 = jSONObject2.getString("subject");
                                } else {
                                    string3 = null;
                                }
                                sb = new StringBuilder();
                                if (!TextUtils.isEmpty(str2)) {
                                    sb.append(str2);
                                    sb.append(" ");
                                }
                                if (!TextUtils.isEmpty(str3)) {
                                    if (!TextUtils.isEmpty(sb.toString())) {
                                        sb.append(" ");
                                    }
                                    sb.append(str3);
                                    sb.append(" ");
                                }
                                if (!TextUtils.isEmpty(string3)) {
                                    if (sb.length() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        sb.append("| ");
                                    }
                                    sb.append(string3);
                                }
                                string4 = sb.toString();
                            }
                            str5 = null;
                            Result.constructor-impl(kotlin.g.a(th));
                            str2 = str5;
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1161625066")) {
                                Object[] objArr7 = new Object[3];
                                objArr7[c] = this;
                                objArr7[1] = jSONObject;
                                objArr7[2] = Boolean.TRUE;
                                str3 = (String) iSurgeon.surgeon$dispatch("-1161625066", objArr7);
                            } else {
                                jSONObject7 = jSONObject.getJSONObject("promotionInfo");
                                if (jSONObject7 != null) {
                                    integer = null;
                                } else {
                                    integer = null;
                                }
                                if (integer == null) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = integer.intValue();
                                }
                                if (iIntValue > 0) {
                                    String string12 = com.aidc.immortal.a.a.getString(2131887549);
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append(iIntValue);
                                    sb5.append('%');
                                    String string13 = sb5.toString();
                                    Object[] objArr8 = new Object[1];
                                    objArr8[c] = string13;
                                    str3 = MessageFormat.format(string12, objArr8);
                                }
                            }
                            if (z2) {
                                str4 = "itemInfo";
                            } else {
                                str4 = "productInfo";
                            }
                            jSONObject2 = jSONObject.getJSONObject(str4);
                            if (jSONObject2 != null) {
                                string3 = jSONObject2.getString("subject");
                            } else {
                                string3 = null;
                            }
                            sb = new StringBuilder();
                            if (!TextUtils.isEmpty(str2)) {
                                sb.append(str2);
                                sb.append(" ");
                            }
                            if (!TextUtils.isEmpty(str3)) {
                                if (!TextUtils.isEmpty(sb.toString())) {
                                    sb.append(" ");
                                }
                                sb.append(str3);
                                sb.append(" ");
                            }
                            if (!TextUtils.isEmpty(string3)) {
                                if (sb.length() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    sb.append("| ");
                                }
                                sb.append(string3);
                            }
                            string4 = sb.toString();
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        c = 0;
                    }
                }
                c = 0;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1161625066")) {
                    Object[] objArr9 = new Object[3];
                    objArr9[c] = this;
                    objArr9[1] = jSONObject;
                    objArr9[2] = Boolean.TRUE;
                    str3 = (String) iSurgeon.surgeon$dispatch("-1161625066", objArr9);
                } else {
                    jSONObject7 = jSONObject.getJSONObject("promotionInfo");
                    if (jSONObject7 != null) {
                        integer = null;
                    } else {
                        integer = null;
                    }
                    if (integer == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = integer.intValue();
                    }
                    if (iIntValue > 0) {
                        String string14 = com.aidc.immortal.a.a.getString(2131887549);
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(iIntValue);
                        sb6.append('%');
                        String string15 = sb6.toString();
                        Object[] objArr10 = new Object[1];
                        objArr10[c] = string15;
                        str3 = MessageFormat.format(string14, objArr10);
                    }
                }
                if (z2) {
                    str4 = "itemInfo";
                } else {
                    str4 = "productInfo";
                }
                jSONObject2 = jSONObject.getJSONObject(str4);
                if (jSONObject2 != null) {
                    string3 = jSONObject2.getString("subject");
                } else {
                    string3 = null;
                }
                sb = new StringBuilder();
                if (!TextUtils.isEmpty(str2)) {
                    sb.append(str2);
                    sb.append(" ");
                }
                if (!TextUtils.isEmpty(str3)) {
                    if (!TextUtils.isEmpty(sb.toString())) {
                        sb.append(" ");
                    }
                    sb.append(str3);
                    sb.append(" ");
                }
                if (!TextUtils.isEmpty(string3)) {
                    if (sb.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        sb.append("| ");
                    }
                    sb.append(string3);
                }
                string4 = sb.toString();
            } else {
                c = 0;
                str2 = null;
            }
            str3 = null;
            if (z2) {
                str4 = "itemInfo";
            } else {
                str4 = "productInfo";
            }
            jSONObject2 = jSONObject.getJSONObject(str4);
            if (jSONObject2 != null) {
                string3 = jSONObject2.getString("subject");
            } else {
                string3 = null;
            }
            sb = new StringBuilder();
            if (!TextUtils.isEmpty(str2)) {
                sb.append(str2);
                sb.append(" ");
            }
            if (!TextUtils.isEmpty(str3)) {
                if (!TextUtils.isEmpty(sb.toString())) {
                    sb.append(" ");
                }
                sb.append(str3);
                sb.append(" ");
            }
            if (!TextUtils.isEmpty(string3)) {
                if (sb.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    sb.append("| ");
                }
                sb.append(string3);
            }
            string4 = sb.toString();
        }
        String strA = "aecmd://webapp/share";
        p pVar = a;
        try {
            String strA2 = pVar.a(pVar.a(pVar.a(pVar.a(pVar.a(pVar.a(pVar.a("aecmd://webapp/share", "scene", "104"), "title", string4), "content", string4), DialogData.ActionBtn.ACTION_URL, string), "platform", InitPayment.BIZ_CODE), "bizType", "ProductDetail"), "spreadType", "socialShare");
            JSONObject jSONObject12 = jSONObject.getJSONObject("sellerInfo");
            if (jSONObject12 != null) {
                String string16 = jSONObject12.getString(galaxySKUInfo != null ? "sellerId" : "adminSeq");
                String string17 = string16 != null ? string16.toString() : null;
                if (com.aliexpress.service.utils.x.f(string17)) {
                    strA2 = pVar.a(strA2, "sellerId", string17);
                }
            }
            if (com.aliexpress.service.utils.x.f(str6)) {
                strA2 = pVar.a(strA2, "imageUrl", str6);
            }
            String strA3 = pVar.a(strA2, "useCustomType", "2");
            if (galaxySKUInfo != null) {
                JSONObject jSONObject13 = jSONObject.getJSONObject("itemInfo");
                if (jSONObject13 != null) {
                    string5 = jSONObject13.getString("itemId");
                } else {
                    string5 = null;
                }
            } else {
                JSONObject jSONObject14 = jSONObject.getJSONObject("productInfo");
                if (jSONObject14 != null) {
                    string5 = jSONObject14.getString("productId");
                } else {
                    string5 = null;
                }
            }
            strA = pVar.a(strA3, "material", string5);
            if (galaxySKUInfo != null) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1057132336")) {
                    Object[] objArr11 = new Object[2];
                    objArr11[c] = pVar;
                    objArr11[1] = galaxySKUInfo;
                    displayPrice = (GalaxyAmount) iSurgeon5.surgeon$dispatch("-1057132336", objArr11);
                } else {
                    displayPrice = galaxySKUInfo.getDisplayPrice();
                }
                strA = pVar.a(pVar.a(strA, "currencyType", displayPrice != null ? displayPrice.currencyCode : null), "detailPrice", displayPrice != null ? Double.valueOf(displayPrice.value).toString() : null);
            }
            if (z.a.c0(jSONObject) && (jSONObject9 = jSONObject.getJSONObject("shareGroupCard")) != null) {
                for (Map.Entry entry : jSONObject9.entrySet()) {
                    Object key = entry.getKey();
                    kotlin.jvm.internal.i.e(key, "it.key");
                    String str7 = (String) key;
                    Object value = entry.getValue();
                    strA = pVar.a(strA, str7, value != null ? value.toString() : null);
                }
            }
            if (com.aliexpress.service.utils.x.f(str)) {
                JSONObject jSONObject15 = new JSONObject();
                jSONObject15.put("sourceType", str);
                strA = pVar.a(strA, "extInfo", jSONObject15.toJSONString());
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th5) {
            Result.constructor-impl(kotlin.g.a(th5));
        }
        Nav.d(context).z(strA);
    }
}
