package com.aliexpress.android.moduleaidetail.ui.toolbar;

import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.z;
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
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    /* JADX WARN: Code duplicated, block: B:103:0x018f  */
    /* JADX WARN: Code duplicated, block: B:104:0x019d  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:127:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:129:0x0204  */
    /* JADX WARN: Code duplicated, block: B:133:0x020d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0210  */
    /* JADX WARN: Code duplicated, block: B:137:0x0216  */
    /* JADX WARN: Code duplicated, block: B:138:0x0218  */
    /* JADX WARN: Code duplicated, block: B:140:0x021b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0226  */
    /* JADX WARN: Code duplicated, block: B:147:0x022f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0232  */
    /* JADX WARN: Code duplicated, block: B:151:0x0238  */
    /* JADX WARN: Code duplicated, block: B:152:0x023a  */
    /* JADX WARN: Code duplicated, block: B:154:0x023d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0182  */
    public static void b(f fVar, FragmentActivity fragmentActivity, JSONObject jSONObject, JSONObject jSONObject2, String str, e eVar, int i) {
        String string;
        char c;
        String str2;
        String str3;
        StringBuilder sb;
        boolean z;
        boolean z2;
        boolean z3;
        String string2;
        boolean z4;
        boolean z5;
        Object obj;
        boolean zA;
        String localPriceView;
        JSONObject jSONObject3;
        JSONArray jSONArray;
        ISurgeon iSurgeon;
        JSONObject jSONObject4;
        Integer integer;
        int iIntValue;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7 = (i & 4) != 0 ? null : jSONObject2;
        String str4 = (i & 8) != 0 ? null : str;
        e eVar2 = (i & 16) != 0 ? null : eVar;
        fVar.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1299331689")) {
            iSurgeon2.surgeon$dispatch("-1299331689", new Object[]{fVar, fragmentActivity, jSONObject, jSONObject7, str4, eVar2});
            return;
        }
        if (fragmentActivity == null || jSONObject == null) {
            return;
        }
        JSONObject jSONObject8 = jSONObject.getJSONObject("itemInfo");
        String string3 = jSONObject8 != null ? jSONObject8.getString("detailUrl") : null;
        if (jSONObject8 == null || (string = jSONObject8.getString("defaultImageUrl")) == null) {
            string = jSONObject.getString("defaultImageUrl");
        }
        String string4 = jSONObject8 != null ? jSONObject8.getString("subject") : null;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1647039167")) {
            string2 = (String) iSurgeon3.surgeon$dispatch("1647039167", new Object[]{fVar, jSONObject, string4});
            c = 0;
        } else {
            if (o.b("detail_share", "product_detail_share_attach_extra", "true")) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-2114921500")) {
                    str2 = (String) iSurgeon4.surgeon$dispatch("-2114921500", new Object[]{fVar, jSONObject});
                } else {
                    try {
                        JSONObject jSONObject9 = jSONObject.getJSONObject("priceInfo");
                        Object objJ = (jSONObject9 == null || (jSONArray = jSONObject9.getJSONArray("priceOptions")) == null) ? null : y.J(0, jSONArray);
                        JSONObject jSONObject10 = objJ instanceof JSONObject ? (JSONObject) objJ : null;
                        ProductDetail.PriceUnit priceUnit = jSONObject10 != null ? (ProductDetail.PriceUnit) jSONObject10.toJavaObject(ProductDetail.PriceUnit.class) : null;
                        if (priceUnit == null) {
                            str2 = null;
                        } else {
                            JSONObject jSONObject11 = jSONObject.getJSONObject("promotionInfo");
                            ProductDetail.ActivityOption activityOption = (jSONObject11 == null || (jSONObject3 = jSONObject11.getJSONObject("activityOption")) == null) ? null : (ProductDetail.ActivityOption) jSONObject3.toJavaObject(ProductDetail.ActivityOption.class);
                            JSONObject jSONObject12 = jSONObject.getJSONObject("promotionInfo");
                            if (jSONObject12 != null) {
                                c = 0;
                                try {
                                    zA = i.a(jSONObject12.getBoolean("hasDiscountActivity"), Boolean.TRUE);
                                } catch (Throwable th) {
                                    th = th;
                                    obj = Result.constructor-impl(g.a(th));
                                }
                            } else {
                                c = 0;
                                zA = false;
                            }
                            if (!zA || activityOption == null) {
                                Amount amount = priceUnit.previewMinAmount;
                                if (amount != null) {
                                    localPriceView = CurrencyConstants.getLocalPriceView(amount);
                                } else {
                                    Amount amount2 = priceUnit.previewMaxAmount;
                                    if (amount2 != null) {
                                        localPriceView = CurrencyConstants.getLocalPriceView(amount2);
                                    } else {
                                        Amount amount3 = priceUnit.minAmount;
                                        localPriceView = amount3 != null ? CurrencyConstants.getLocalPriceView(amount3) : CurrencyConstants.getLocalPriceView(priceUnit.maxAmount);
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
                            obj = Result.constructor-impl(localPriceView);
                            if (Result.isFailure-impl(obj)) {
                                obj = null;
                            }
                            str2 = (String) obj;
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1235862583")) {
                                Object[] objArr = new Object[2];
                                objArr[c] = fVar;
                                objArr[1] = jSONObject;
                                str3 = (String) iSurgeon.surgeon$dispatch("1235862583", objArr);
                            } else {
                                jSONObject4 = jSONObject.getJSONObject("promotionInfo");
                                if (jSONObject4 != null || (jSONObject5 = jSONObject4.getJSONObject("activityOption")) == null) {
                                    integer = null;
                                } else {
                                    integer = jSONObject5.getInteger("discount");
                                }
                                if (integer == null) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = integer.intValue();
                                }
                                if (iIntValue > 0) {
                                    String string5 = com.aidc.immortal.a.a.getString(2131887549);
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(iIntValue);
                                    sb2.append('%');
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = sb2.toString();
                                    str3 = MessageFormat.format(string5, objArr2);
                                }
                            }
                            sb = new StringBuilder();
                            if (str2 != null || str2.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                sb.append(str2);
                                sb.append(" ");
                            }
                            if (str3 != null || str3.length() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                if (sb.length() > 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    sb.append(" ");
                                }
                                sb.append(str3);
                                sb.append(" ");
                            }
                            if (string4 != null || string4.length() == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                if (sb.length() > 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    sb.append("| ");
                                }
                                sb.append(string4);
                            }
                            string2 = sb.toString();
                            i.e(string2, "sb.toString()");
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c = 0;
                    }
                    obj = Result.constructor-impl(g.a(th));
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    str2 = (String) obj;
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1235862583")) {
                        Object[] objArr3 = new Object[2];
                        objArr3[c] = fVar;
                        objArr3[1] = jSONObject;
                        str3 = (String) iSurgeon.surgeon$dispatch("1235862583", objArr3);
                    } else {
                        jSONObject4 = jSONObject.getJSONObject("promotionInfo");
                        if (jSONObject4 != null) {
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
                            String string6 = com.aidc.immortal.a.a.getString(2131887549);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(iIntValue);
                            sb3.append('%');
                            Object[] objArr4 = new Object[1];
                            objArr4[c] = sb3.toString();
                            str3 = MessageFormat.format(string6, objArr4);
                        }
                    }
                    sb = new StringBuilder();
                    if (str2 != null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        sb.append(str2);
                        sb.append(" ");
                    }
                    if (str3 != null) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        if (sb.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            sb.append(" ");
                        }
                        sb.append(str3);
                        sb.append(" ");
                    }
                    if (string4 != null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (!z3) {
                        if (sb.length() > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            sb.append("| ");
                        }
                        sb.append(string4);
                    }
                    string2 = sb.toString();
                    i.e(string2, "sb.toString()");
                }
                c = 0;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1235862583")) {
                    Object[] objArr5 = new Object[2];
                    objArr5[c] = fVar;
                    objArr5[1] = jSONObject;
                    str3 = (String) iSurgeon.surgeon$dispatch("1235862583", objArr5);
                } else {
                    jSONObject4 = jSONObject.getJSONObject("promotionInfo");
                    if (jSONObject4 != null) {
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
                        String string7 = com.aidc.immortal.a.a.getString(2131887549);
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(iIntValue);
                        sb4.append('%');
                        Object[] objArr6 = new Object[1];
                        objArr6[c] = sb4.toString();
                        str3 = MessageFormat.format(string7, objArr6);
                    }
                }
                sb = new StringBuilder();
                if (str2 != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (!z) {
                    sb.append(str2);
                    sb.append(" ");
                }
                if (str3 != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    if (sb.length() > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        sb.append(" ");
                    }
                    sb.append(str3);
                    sb.append(" ");
                }
                if (string4 != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    if (sb.length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        sb.append("| ");
                    }
                    sb.append(string4);
                }
                string2 = sb.toString();
                i.e(string2, "sb.toString()");
            } else {
                c = 0;
                str2 = null;
            }
            str3 = null;
            sb = new StringBuilder();
            if (str2 != null) {
                z = true;
            } else {
                z = true;
            }
            if (!z) {
                sb.append(str2);
                sb.append(" ");
            }
            if (str3 != null) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (!z2) {
                if (sb.length() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    sb.append(" ");
                }
                sb.append(str3);
                sb.append(" ");
            }
            if (string4 != null) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (!z3) {
                if (sb.length() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    sb.append("| ");
                }
                sb.append(string4);
            }
            string2 = sb.toString();
            i.e(string2, "sb.toString()");
        }
        String strA = fVar.a(fVar.a(fVar.a(fVar.a(fVar.a(fVar.a(fVar.a("aecmd://webapp/share", "scene", "104"), "title", string2), "content", string2), DialogData.ActionBtn.ACTION_URL, string3), "platform", InitPayment.BIZ_CODE), "bizType", "ProductDetail"), "spreadType", "socialShare");
        JSONObject jSONObject13 = jSONObject.getJSONObject("sellerInfo");
        f fVar2 = a;
        if (jSONObject13 != null) {
            String string8 = jSONObject13.getString("sellerId");
            if (!(string8 == null || w.E(string8))) {
                strA = fVar2.a(strA, "sellerId", string8);
            }
        }
        if (!(string == null || w.E(string))) {
            strA = fVar.a(strA, "imageUrl", string);
        }
        String strA2 = fVar.a(fVar.a(strA, "useCustomType", "2"), "material", jSONObject8 != null ? jSONObject8.getString("itemId") : null);
        if (jSONObject7 != null) {
            JSONObject jSONObject14 = jSONObject7.getJSONObject("skuAmount");
            String string9 = jSONObject14 != null ? jSONObject14.getString("currencyCode") : null;
            String string10 = jSONObject14 != null ? jSONObject14.getString("value") : null;
            if (!(string9 == null || w.E(string9))) {
                strA2 = fVar.a(strA2, "currencyType", string9);
            }
            if (!(string10 == null || w.E(string10))) {
                strA2 = fVar.a(strA2, "detailPrice", string10);
            }
        }
        if (str4 == null || w.E(str4)) {
            c = 1;
        }
        if (c == 0) {
            JSONObject jSONObject15 = new JSONObject();
            jSONObject15.put("sourceType", str4);
            strA2 = fVar.a(strA2, "extInfo", jSONObject15.toJSONString());
        }
        if (z.a.b0(jSONObject) && (jSONObject6 = jSONObject.getJSONObject("shareGroupCard")) != null) {
            for (Map.Entry entry : jSONObject6.entrySet()) {
                Object key = entry.getKey();
                i.e(key, "entry.key");
                String str5 = (String) key;
                Object value = entry.getValue();
                strA2 = fVar2.a(strA2, str5, value != null ? value.toString() : null);
            }
        }
        if (eVar2 != null) {
            strA2 = fVar.a(fVar.a(fVar.a(fVar.a(strA2, "showImageSearchEntry", eVar2.d()), "imageSearchFilePath", eVar2.b()), "imageSearchOsf", eVar2.c()), "imageSearchBizSource", eVar2.a());
        }
        Nav.d(fragmentActivity).z(strA2);
    }

    public final String a(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104279564")) {
            return (String) iSurgeon.surgeon$dispatch("-104279564", new Object[]{this, str, str2, str3});
        }
        if (str == null || str.length() == 0 || TextUtils.isEmpty(str2)) {
            return str == null ? InitSecurityBridge.BLANK_STRING : str;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "701372136")) {
            str = (String) iSurgeon2.surgeon$dispatch("701372136", new Object[]{this, str, str2});
        } else if (str.length() != 0 && str2.length() != 0) {
            Uri uri = Uri.parse(str);
            Uri.Builder builderFragment = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).fragment(uri.getFragment());
            for (String str4 : uri.getQueryParameterNames()) {
                if (!i.a(str4, str2)) {
                    builderFragment.appendQueryParameter(str4, uri.getQueryParameter(str4));
                }
            }
            str = builderFragment.toString();
            i.e(str, "builder.toString()");
        }
        if (str3 == null || str3.length() == 0) {
            return str;
        }
        String string = Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).toString();
        i.e(string, "parse(removedUrl).buildU…)\n            .toString()");
        return string;
    }
}
