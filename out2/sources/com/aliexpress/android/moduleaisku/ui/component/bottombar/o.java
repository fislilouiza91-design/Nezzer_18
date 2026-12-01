package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarButtons;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarData;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarRight;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.product.service.pojo.BottomBarBtnInfo;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import com.taobao.orange.OrangeConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.collections.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final o a = new o();

    @NotNull
    public static final a b = new a(null, null, false, false, null, null, false, null, 0, 0, 0, null, 8186);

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
    public final a a(AEApp aEApp, AISkuBottomBarButtons aISkuBottomBarButtons, boolean z, String str, boolean z2) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "359404645")) {
            return (a) iSurgeon.surgeon$dispatch("359404645", new Object[]{this, Boolean.TRUE, aEApp, aISkuBottomBarButtons, Boolean.valueOf(z), str, Boolean.valueOf(z2)});
        }
        if (aISkuBottomBarButtons == null) {
            return b;
        }
        int iE = e(z);
        Drawable drawableC = com.aliexpress.service.utils.a.p(aEApp) ? c(aEApp, z, !z2, aISkuBottomBarButtons) : c(aEApp, z, z2, aISkuBottomBarButtons);
        if (str == null) {
            string = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).text;
            if (string == null) {
                string = aEApp.getString(2131886987);
            }
        } else {
            string = str;
        }
        int iG = g(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).textColor);
        String str2 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).subtitleText;
        int iG2 = g(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).subtitleTextColor);
        Boolean bool = aISkuBottomBarButtons.enable;
        if (bool == null) {
            bool = Boolean.TRUE;
        }
        return new a(string, str2, false, bool.booleanValue(), null, null, false, drawableC, iE, iG, iG2, aISkuBottomBarButtons.extraMap, 372);
    }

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
    public final a b(AEApp aEApp, AISkuBottomBarButtons aISkuBottomBarButtons) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2055875602")) {
            return (a) iSurgeon.surgeon$dispatch("-2055875602", new Object[]{this, Boolean.TRUE, aEApp, aISkuBottomBarButtons});
        }
        if (aISkuBottomBarButtons == null) {
            return b;
        }
        int iE = e(false);
        Drawable drawableC = com.aliexpress.service.utils.a.p(aEApp) ? c(aEApp, false, true, aISkuBottomBarButtons) : c(aEApp, false, false, aISkuBottomBarButtons);
        String str = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).text;
        int iG = g(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).textColor);
        Boolean bool = aISkuBottomBarButtons.enable;
        if (bool == null) {
            bool = Boolean.TRUE;
        }
        return new a(str, null, false, bool.booleanValue(), null, null, false, drawableC, iE, iG, 0, aISkuBottomBarButtons.extraMap, 2422);
    }

    @Nullable
    public final Drawable c(@NotNull AEApp aEApp, boolean z, boolean z2, @Nullable AISkuBottomBarButtons aISkuBottomBarButtons) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-842316111")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-842316111", new Object[]{this, Boolean.TRUE, aEApp, Boolean.valueOf(z), Boolean.valueOf(z2), aISkuBottomBarButtons});
        }
        kotlin.jvm.internal.i.f(aEApp, "ctx");
        if (aISkuBottomBarButtons == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl(new b(aEApp, z, z2, new int[]{Color.parseColor(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).bgStartColor), Color.parseColor(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).bgEndColor)}, !TextUtils.isEmpty(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).strokeColor) ? Color.parseColor(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).strokeColor) : -1).a());
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (Drawable) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX WARN: Code duplicated, block: B:305:0x0703  */
    /* JADX WARN: Code duplicated, block: B:355:0x0823  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ff  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [com.aliexpress.android.moduleaisku.ui.component.bottombar.o] */
    /* JADX WARN: Type inference failed for: r1v17, types: [com.aliexpress.android.moduleaisku.ui.component.bottombar.o] */
    /* JADX WARN: Type inference failed for: r1v18, types: [com.aliexpress.android.moduleaisku.ui.component.bottombar.o] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.android.moduleaisku.ui.component.bottombar.o] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.aliexpress.app.AEApp] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.app.AEApp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.content.Context, com.aliexpress.app.AEApp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.content.Context, com.aliexpress.app.AEApp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r32v5, types: [android.content.Context, com.aliexpress.app.AEApp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r35v3, types: [com.aliexpress.android.moduleaisku.ui.component.bottombar.o] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v28, types: [com.alibaba.surgeon.bridge.ISurgeon] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v102, types: [com.alibaba.surgeon.bridge.ISurgeon] */
    /* JADX WARN: Type inference failed for: r5v17, types: [com.alibaba.surgeon.bridge.ISurgeon] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v15, types: [com.alibaba.surgeon.bridge.ISurgeon] */
    /* JADX WARN: Type inference failed for: r6v32, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.alibaba.surgeon.bridge.ISurgeon] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.alibaba.surgeon.bridge.ISurgeon] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.alibaba.surgeon.bridge.ISurgeon] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object[]] */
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
    @NotNull
    public final e d(@Nullable String str, @Nullable AISkuBottomBarData aISkuBottomBarData, @Nullable ProductUltronDetail.RibbonInfo ribbonInfo, @Nullable ProductUltronDetail.AppRemindMeInfo appRemindMeInfo, @Nullable String str2, @Nullable String str3, boolean z, @Nullable w wVar, @Nullable JSONObject jSONObject) {
        ArrayList arrayList;
        ?? r1;
        ?? r2;
        String str4;
        String str5;
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        a aVar9;
        a aVar10;
        Boolean bool;
        AISkuBottomBarRight right;
        e eVar;
        a aVar11;
        Boolean bool2;
        AISkuBottomBarRight right2;
        Boolean bool3;
        AISkuBottomBarRight right3;
        Boolean bool4;
        AISkuBottomBarRight right4;
        a aVarB;
        JSONObject jSONObject2;
        Boolean bool5;
        AISkuBottomBarRight right5;
        Boolean bool6;
        AISkuBottomBarRight right6;
        AISkuBottomBarRight right7;
        List<AISkuBottomBarButtons> buttons;
        boolean z2;
        ?? r3;
        AISkuBottomBarButtons aISkuBottomBarButtons;
        String str6;
        ?? r4;
        String str7;
        char c;
        String str8;
        a aVar12;
        a aVar13;
        a aVar14;
        a aVar15;
        a aVar16;
        String str9;
        ?? r5;
        int iIntValue;
        Boolean bool7;
        a aVar17;
        AISkuBottomBarRight right8;
        List<AISkuBottomBarButtons> buttons2;
        String str10;
        ProductUltronDetail.AppRemindMeInfo appRemindMeInfo2 = appRemindMeInfo;
        String str11 = str2;
        int i = 8;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792454692")) {
            return (e) iSurgeon.surgeon$dispatch("-792454692", new Object[]{this, Boolean.TRUE, str, aISkuBottomBarData, ribbonInfo, appRemindMeInfo2, str11, str3, Boolean.valueOf(z), wVar, jSONObject});
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        a aVar18 = b;
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "continueBtn4Abnormal", "true");
        boolean z3 = config != null ? Boolean.parseBoolean(config) : true;
        JSONObject jSONObject3 = null;
        if (aISkuBottomBarData == null || (right8 = aISkuBottomBarData.getRight()) == null || (buttons2 = right8.getButtons()) == null) {
            arrayList = null;
        } else {
            List<AISkuBottomBarButtons> list = buttons2;
            arrayList = new ArrayList(s.m(list));
            for (AISkuBottomBarButtons aISkuBottomBarButtons2 : list) {
                if (aISkuBottomBarButtons2 == null || (str10 = aISkuBottomBarButtons2.type) == null) {
                    str10 = aISkuBottomBarButtons2 != null ? aISkuBottomBarButtons2.buttonType : null;
                }
                arrayList.add(str10);
            }
        }
        o oVar = a;
        String str12 = "from_buy_now";
        String str13 = "from_group_buy";
        if (aISkuBottomBarData == null || (right7 = aISkuBottomBarData.getRight()) == null || (buttons = right7.getButtons()) == null) {
            r1 = oVar;
            r2 = aEApp;
            str4 = "from_buy_now";
            str5 = "from_group_buy";
            aVar = aVar18;
            aVar2 = aVar;
            aVar3 = aVar2;
            aVar4 = aVar3;
            aVar5 = aVar4;
            aVar6 = aVar5;
            aVar7 = aVar6;
            aVar8 = aVar7;
            aVar9 = aVar8;
        } else {
            a aVar19 = aVar18;
            a aVar20 = aVar19;
            a aVar21 = aVar20;
            a aVar22 = aVar21;
            a aVar23 = aVar22;
            a aVarA = aVar23;
            a aVar24 = aVarA;
            a aVarA2 = aVar24;
            int i2 = 0;
            ?? r0 = oVar;
            ?? r6 = aEApp;
            for (Object obj : buttons) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    r.l();
                    throw null;
                }
                AISkuBottomBarButtons aISkuBottomBarButtons3 = (AISkuBottomBarButtons) obj;
                ?? r32 = r6;
                String str14 = aISkuBottomBarButtons3.type;
                ?? r35 = r0;
                c cVar = c.a;
                AISkuBottomBarRight right9 = aISkuBottomBarData.getRight();
                String str15 = str12;
                String str16 = str13;
                a aVar25 = aVar18;
                boolean zA = cVar.a(str, right9 != null ? right9.getButtonArrangement() : null, str14, arrayList, z.a.d(), z);
                ArrayList arrayList2 = arrayList;
                if (!TextUtils.isEmpty(str14) && kotlin.jvm.internal.i.a(str14, "addToCart")) {
                    kotlin.jvm.internal.i.e((Object) r32, "ctx");
                    String string = kotlin.jvm.internal.i.a(str, "from_add_to_shopcart") ? r32.getString(2131890899) : null;
                    ?? r7 = $surgeonFlag;
                    if (InstrumentAPI.support(r7, "-2110482585")) {
                        Boolean boolValueOf = Boolean.valueOf(zA);
                        ?? r8 = new Object[i];
                        r8[0] = r35;
                        r8[1] = Boolean.TRUE;
                        r8[2] = r32;
                        r8[3] = aISkuBottomBarButtons3;
                        r8[4] = str3;
                        r8[5] = boolValueOf;
                        r8[6] = string;
                        r8[7] = str11;
                        aVar17 = (a) r7.surgeon$dispatch("-2110482585", r8);
                    } else if (aISkuBottomBarButtons3 == null) {
                        aVar17 = aVar25;
                    } else {
                        Drawable drawableC = com.aliexpress.service.utils.a.p((Context) r32) ? r35.c(r32, zA, false, aISkuBottomBarButtons3) : r35.c(r32, zA, true, aISkuBottomBarButtons3);
                        if (!kotlin.jvm.internal.i.a(str11, "switchsku") && !TextUtils.isEmpty(str3)) {
                            String str17 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons3).text;
                            if (str17 != null) {
                                str9 = str17;
                            } else if (string == null) {
                                string = r32.getString(2131890822);
                            }
                            int iG = r35.g(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons3).textColor);
                            r5 = $surgeonFlag;
                            if (InstrumentAPI.support(r5, "1391036886")) {
                                iIntValue = ((Integer) r5.surgeon$dispatch("1391036886", new Object[]{r35, Boolean.valueOf(zA)})).intValue();
                            } else if (zA) {
                                iIntValue = 2131231021;
                            } else {
                                iIntValue = 2131231027;
                            }
                            bool7 = aISkuBottomBarButtons3.enable;
                            if (bool7 == null) {
                                bool7 = Boolean.TRUE;
                            }
                            aVar17 = new a(str9, null, false, bool7.booleanValue(), null, null, false, drawableC, iIntValue, iG, 0, null, 6518);
                        } else if (string == null && (string = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons3).textContent) == null) {
                            string = r32.getString(2131890822);
                        }
                        str9 = string;
                        int iG2 = r35.g(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons3).textColor);
                        r5 = $surgeonFlag;
                        if (InstrumentAPI.support(r5, "1391036886")) {
                            iIntValue = ((Integer) r5.surgeon$dispatch("1391036886", new Object[]{r35, Boolean.valueOf(zA)})).intValue();
                        } else if (zA) {
                            iIntValue = 2131231021;
                        } else {
                            iIntValue = 2131231027;
                        }
                        bool7 = aISkuBottomBarButtons3.enable;
                        if (bool7 == null) {
                            bool7 = Boolean.TRUE;
                        }
                        aVar17 = new a(str9, null, false, bool7.booleanValue(), null, null, false, drawableC, iIntValue, iG2, 0, null, 6518);
                    }
                    aVar23 = aVar17;
                }
                if (TextUtils.isEmpty(str14) || !kotlin.jvm.internal.i.a(str14, "buyNow")) {
                    z2 = zA;
                    r3 = r32;
                    aISkuBottomBarButtons = aISkuBottomBarButtons3;
                    str6 = str15;
                    r4 = r35;
                    str7 = str16;
                } else if (kotlin.jvm.internal.i.a(str, str16)) {
                    if (wVar != null) {
                        w.a(wVar, "Page_SKUSelecting_BDG_BottomBar_solobuy_Exposure", "bottombar", "solobuy", null, false, 56);
                        kotlin.l lVar = kotlin.l.a;
                    }
                    kotlin.jvm.internal.i.e((Object) r32, "ctx");
                    z2 = zA;
                    ?? r9 = r32;
                    ?? r11 = r35;
                    str7 = str16;
                    aISkuBottomBarButtons = aISkuBottomBarButtons3;
                    aVarA2 = r11.a(r9, aISkuBottomBarButtons, z2, null, i2 == 0);
                    str6 = str15;
                    r4 = r11;
                    r3 = r9;
                } else {
                    z2 = zA;
                    ?? r12 = r32;
                    ?? r13 = r35;
                    str7 = str16;
                    aISkuBottomBarButtons = aISkuBottomBarButtons3;
                    kotlin.jvm.internal.i.e((Object) r12, "ctx");
                    str6 = str15;
                    aVarA = r13.a(r12, aISkuBottomBarButtons, z2, kotlin.jvm.internal.i.a(str, str6) ? r12.getString(2131890899) : null, i2 == 0);
                    r4 = r13;
                    r3 = r12;
                }
                if (TextUtils.isEmpty(r2) || !kotlin.jvm.internal.i.a(str14, "remindMe")) {
                    c = 2;
                } else {
                    kotlin.jvm.internal.i.e((Object) r3, "ctx");
                    boolean z4 = i2 == 0;
                    ?? r14 = $surgeonFlag;
                    c = 2;
                    if (InstrumentAPI.support(r14, "-357906268")) {
                        aVar16 = (a) r14.surgeon$dispatch("-357906268", new Object[]{r4, Boolean.TRUE, r3, appRemindMeInfo2, aISkuBottomBarButtons, Boolean.valueOf(z2), Boolean.valueOf(z4)});
                    } else {
                        boolean z5 = z4;
                        if (appRemindMeInfo2 == null) {
                            aVar16 = aVar25;
                        } else {
                            boolean z6 = appRemindMeInfo2.remindMe;
                            String string2 = appRemindMeInfo2.disable ? appRemindMeInfo2.disableTxt : !z6 ? appRemindMeInfo2.text : com.aidc.immortal.a.a.getString(2131887868);
                            boolean z7 = (z6 || appRemindMeInfo2.disable) ? false : true;
                            int iG3 = r4.g(aISkuBottomBarButtons != null ? ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).textColor : null);
                            if (com.aliexpress.service.utils.a.p((Context) r3)) {
                                z5 = !z5;
                            }
                            aVar16 = new a(string2, null, true, z7, null, appRemindMeInfo2.backgroundColor, !z7, r4.c(r3, z2, z5, aISkuBottomBarButtons), 0, iG3, 0, null, 6930);
                        }
                    }
                    aVar24 = aVar16;
                }
                if (TextUtils.isEmpty(r2) || !kotlin.jvm.internal.i.a((Object) r2, "groupBuyNow")) {
                    str8 = InitSecurityBridge.BLANK_STRING;
                } else {
                    if (wVar != null) {
                        w.a(wVar, "Page_SKUSelecting_BDG_BottomBar_groupbuy_Exposure", "bottombar", "groupbuy", null, false, 56);
                        kotlin.l lVar2 = kotlin.l.a;
                    }
                    kotlin.jvm.internal.i.e((Object) r3, "ctx");
                    boolean z8 = i2 == 0;
                    ?? r15 = $surgeonFlag;
                    if (InstrumentAPI.support(r15, "1245100864")) {
                        Boolean boolValueOf2 = Boolean.valueOf(z2);
                        Boolean boolValueOf3 = Boolean.valueOf(z8);
                        str8 = InitSecurityBridge.BLANK_STRING;
                        ?? r16 = new Object[6];
                        r16[0] = r4;
                        r16[1] = Boolean.TRUE;
                        r16[c] = r3;
                        r16[3] = aISkuBottomBarButtons;
                        r16[4] = boolValueOf2;
                        r16[5] = boolValueOf3;
                        aVar15 = (a) r15.surgeon$dispatch("1245100864", r16);
                    } else {
                        str8 = InitSecurityBridge.BLANK_STRING;
                        if (aISkuBottomBarButtons == null) {
                            aVar15 = aVar25;
                        } else {
                            int iE = r4.e(z2);
                            if (com.aliexpress.service.utils.a.p((Context) r3)) {
                                z8 = !z8;
                            }
                            Drawable drawableC2 = r4.c(r3, z2, z8, aISkuBottomBarButtons);
                            String str18 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).text;
                            String str19 = str18 == null ? str8 : str18;
                            int iG4 = r4.g(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).textColor);
                            int iG5 = r4.g(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).subtitleTextColor);
                            Boolean bool8 = aISkuBottomBarButtons.enable;
                            if (bool8 == null) {
                                bool8 = Boolean.TRUE;
                            }
                            aVar15 = new a(str19, null, false, bool8.booleanValue(), null, null, false, drawableC2, iE, iG4, iG5, aISkuBottomBarButtons.extraMap, 374);
                        }
                    }
                    aVar21 = aVar15;
                }
                if (!TextUtils.isEmpty(r2) && kotlin.jvm.internal.i.a((Object) r2, "groupBuyShare")) {
                    if (wVar != null) {
                        w.a(wVar, "Page_SKUSelecting_BDG_BottomBar_share_Exposure", "bottombar", "share", null, false, 56);
                        kotlin.l lVar3 = kotlin.l.a;
                    }
                    kotlin.jvm.internal.i.e((Object) r3, "ctx");
                    boolean z9 = i2 == 0;
                    ?? r17 = $surgeonFlag;
                    if (InstrumentAPI.support(r17, "-1911347977")) {
                        Boolean boolValueOf4 = Boolean.valueOf(z2);
                        Boolean boolValueOf5 = Boolean.valueOf(z9);
                        ?? r18 = new Object[6];
                        r18[0] = r4;
                        r18[1] = Boolean.TRUE;
                        r18[c] = r3;
                        r18[3] = aISkuBottomBarButtons;
                        r18[4] = boolValueOf4;
                        r18[5] = boolValueOf5;
                        aVar14 = (a) r17.surgeon$dispatch("-1911347977", r18);
                    } else if (aISkuBottomBarButtons == null) {
                        aVar14 = aVar25;
                    } else {
                        int iE2 = r4.e(z2);
                        if (com.aliexpress.service.utils.a.p((Context) r3)) {
                            z9 = !z9;
                        }
                        Drawable drawableC3 = r4.c(r3, z2, z9, aISkuBottomBarButtons);
                        String str20 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).text;
                        String str21 = str20 == null ? str8 : str20;
                        int iG6 = r4.g(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).textColor);
                        Boolean bool9 = aISkuBottomBarButtons.enable;
                        if (bool9 == null) {
                            bool9 = Boolean.TRUE;
                        }
                        aVar14 = new a(str21, null, false, bool9.booleanValue(), null, null, false, drawableC3, iE2, iG6, 0, aISkuBottomBarButtons.extraMap, 2422);
                    }
                    aVar22 = aVar14;
                }
                if (!TextUtils.isEmpty(r2) && kotlin.jvm.internal.i.a((Object) r2, "skipPage")) {
                    if (wVar != null) {
                        w.a(wVar, "Page_SKUSelecting_BDG_BottomBar_skipPage_Exposure", "bottombar", "skipPage", null, false, 56);
                        kotlin.l lVar4 = kotlin.l.a;
                    }
                    kotlin.jvm.internal.i.e((Object) r3, "ctx");
                    kotlin.jvm.internal.i.e(aISkuBottomBarButtons, "item");
                    boolean z11 = i2 == 0;
                    ?? r19 = $surgeonFlag;
                    if (InstrumentAPI.support(r19, "-2132576756")) {
                        Boolean boolValueOf6 = Boolean.valueOf(z2);
                        Boolean boolValueOf7 = Boolean.valueOf(z11);
                        ?? r110 = new Object[6];
                        r110[0] = r4;
                        r110[1] = Boolean.TRUE;
                        r110[c] = r3;
                        r110[3] = aISkuBottomBarButtons;
                        r110[4] = boolValueOf6;
                        r110[5] = boolValueOf7;
                        aVar13 = (a) r19.surgeon$dispatch("-2132576756", r110);
                    } else {
                        if (com.aliexpress.service.utils.a.p((Context) r3)) {
                            z11 = !z11;
                        }
                        Drawable drawableC4 = r4.c(r3, z2, z11, aISkuBottomBarButtons);
                        String str22 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).text;
                        String str23 = str22 == null ? str8 : str22;
                        int iG7 = r4.g(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).textColor);
                        Boolean bool10 = aISkuBottomBarButtons.enable;
                        if (bool10 == null) {
                            bool10 = Boolean.TRUE;
                        }
                        aVar13 = new a(str23, null, false, bool10.booleanValue(), ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).actionTarget, null, false, drawableC4, 2131231022, iG7, 0, aISkuBottomBarButtons.extraMap, SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY_GET_UMT_FAILED);
                    }
                    aVar19 = aVar13;
                }
                if (!TextUtils.isEmpty(r2) && kotlin.jvm.internal.i.a((Object) r2, "findSimilar")) {
                    if (wVar != null) {
                        w.a(wVar, "Page_SKUSelecting_BDG_findsimilar_Btn_show", "bottombar", "findsimilar", null, false, 56);
                        kotlin.l lVar5 = kotlin.l.a;
                    }
                    kotlin.jvm.internal.i.e((Object) r3, "ctx");
                    kotlin.jvm.internal.i.e(aISkuBottomBarButtons, "item");
                    boolean z12 = i2 == 0;
                    ?? r21 = $surgeonFlag;
                    if (InstrumentAPI.support(r21, "-689071331")) {
                        Boolean boolValueOf8 = Boolean.valueOf(z2);
                        Boolean boolValueOf9 = Boolean.valueOf(z12);
                        ?? r22 = new Object[6];
                        r22[0] = r4;
                        r22[1] = Boolean.TRUE;
                        r22[c] = r3;
                        r22[3] = aISkuBottomBarButtons;
                        r22[4] = boolValueOf8;
                        r22[5] = boolValueOf9;
                        aVar12 = (a) r21.surgeon$dispatch("-689071331", r22);
                    } else {
                        if (com.aliexpress.service.utils.a.p((Context) r3)) {
                            z12 = !z12;
                        }
                        Drawable drawableC5 = r4.c(r3, z2, z12, aISkuBottomBarButtons);
                        String str24 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).text;
                        String str25 = str24 == null ? str8 : str24;
                        int iG8 = r4.g(((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).textColor);
                        Boolean bool11 = aISkuBottomBarButtons.enable;
                        if (bool11 == null) {
                            bool11 = Boolean.TRUE;
                        }
                        aVar12 = new a(str25, null, false, bool11.booleanValue(), ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).actionTarget, null, false, drawableC5, 0, iG8, 0, aISkuBottomBarButtons.extraMap, 2918);
                    }
                    aVar20 = aVar12;
                }
                appRemindMeInfo2 = appRemindMeInfo;
                str11 = str2;
                r0 = r4;
                r6 = r3;
                str13 = str7;
                str12 = str6;
                arrayList = arrayList2;
                i2 = i3;
                aVar18 = aVar25;
                i = 8;
            }
            r1 = r0;
            r2 = r6;
            str4 = str12;
            str5 = str13;
            kotlin.l lVar6 = kotlin.l.a;
            aVar = aVar19;
            aVar2 = aVar20;
            aVar6 = aVar21;
            aVar7 = aVar22;
            aVar8 = aVar23;
            aVar3 = aVarA;
            aVar9 = aVar24;
            aVar5 = aVarA2;
            aVar4 = aVar18;
        }
        if (!kotlin.jvm.internal.i.a(aVar, aVar4)) {
            if (aISkuBottomBarData == null || (right6 = aISkuBottomBarData.getRight()) == null || (bool6 = right6.showCoinPromotionMark) == null) {
                bool6 = Boolean.FALSE;
            }
            return new e(aVar4, aVar4, aVar4, null, null, aVar, aVar4, null, ribbonInfo, bool6.booleanValue(), SecExceptionCode.SEC_ERROR_SIGNATURE_NO_DATA_FILE);
        }
        if (!kotlin.jvm.internal.i.a(aVar2, aVar4)) {
            if (aISkuBottomBarData == null || (right5 = aISkuBottomBarData.getRight()) == null || (bool5 = right5.showCoinPromotionMark) == null) {
                bool5 = Boolean.FALSE;
            }
            return new e(aVar4, aVar4, aVar4, null, null, aVar4, aVar2, null, ribbonInfo, bool5.booleanValue(), SecExceptionCode.SEC_ERROR_SIGNATURE_NO_DATA_FILE);
        }
        a aVar26 = aVar4;
        if (z3) {
            if (jSONObject != null && (jSONObject2 = jSONObject.getJSONObject("bottomBarExtraInfo")) != null) {
                jSONObject3 = jSONObject2.getJSONObject("continueButton");
            }
            JSONObject jSONObject4 = jSONObject3;
            if (jSONObject4 != null) {
                try {
                    AISkuBottomBarButtons aISkuBottomBarButtons4 = (AISkuBottomBarButtons) jSONObject4.toJavaObject(AISkuBottomBarButtons.class);
                    kotlin.jvm.internal.i.e((Object) r2, "ctx");
                    aVarB = r1.b(r2, aISkuBottomBarButtons4);
                    try {
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        th = th;
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    aVarB = aVar26;
                }
                aVar10 = aVarB;
            } else {
                aVar10 = aVar26;
            }
        } else {
            aVar10 = aVar26;
        }
        if (!z) {
            a aVar27 = aVar3;
            a aVar28 = aVar9;
            if (aISkuBottomBarData == null || (right = aISkuBottomBarData.getRight()) == null || (bool = right.showCoinPromotionMark) == null) {
                bool = Boolean.FALSE;
            }
            return new e(aVar8, aVar28, aVar27, null, null, null, null, null, ribbonInfo, bool.booleanValue(), 992);
        }
        if (str != 0) {
            switch (str.hashCode()) {
                case -901648601:
                    a aVar29 = aVar10;
                    a aVar30 = aVar8;
                    if (str.equals("from_add_to_shopcart")) {
                        if (kotlin.jvm.internal.i.a(aVar30, aVar26) && z3) {
                            if (aISkuBottomBarData == null || (right4 = aISkuBottomBarData.getRight()) == null || (bool4 = right4.showCoinPromotionMark) == null) {
                                bool4 = Boolean.FALSE;
                            }
                            return new e(aVar29, aVar9, aVar26, null, null, null, null, null, ribbonInfo, bool4.booleanValue(), 992);
                        }
                        a aVar31 = aVar9;
                        if (aISkuBottomBarData == null || (right3 = aISkuBottomBarData.getRight()) == null || (bool3 = right3.showCoinPromotionMark) == null) {
                            bool3 = Boolean.FALSE;
                        }
                        return new e(aVar30, aVar31, aVar26, null, null, null, null, null, ribbonInfo, bool3.booleanValue(), 992);
                    }
                    aVar8 = aVar30;
                    break;
                    break;
                case -231085434:
                    aVar3 = aVar3;
                    aVar11 = aVar9;
                    if (str.equals("from_detail")) {
                        eVar = new e(aVar8, aVar11, aVar3, null, null, null, null, null, ribbonInfo, false, 5088);
                    } else {
                        if (aISkuBottomBarData != null || (right2 = aISkuBottomBarData.getRight()) == null || (bool2 = right2.showCoinPromotionMark) == null) {
                            bool2 = Boolean.FALSE;
                        }
                        eVar = new e(aVar8, aVar11, aVar3, null, null, null, null, null, ribbonInfo, bool2.booleanValue(), 992);
                    }
                    return eVar;
                case 113908232:
                    if (str.equals(str4)) {
                        return (kotlin.jvm.internal.i.a(aVar3, aVar26) && z3) ? new e(aVar26, aVar9, aVar10, null, null, null, null, null, ribbonInfo, false, 5088) : new e(aVar26, aVar9, aVar3, null, null, null, null, null, ribbonInfo, false, 5088);
                    }
                    break;
                    break;
                case 1056920177:
                    if (str.equals(str5)) {
                        return new e(aVar26, aVar9, aVar26, aVar5, aVar6, null, null, aVar7, ribbonInfo, false, 4480);
                    }
                    break;
                    break;
                default:
                    break;
            }
        }
        aVar11 = aVar9;
        if (aISkuBottomBarData != null) {
            bool2 = Boolean.FALSE;
        } else {
            bool2 = Boolean.FALSE;
        }
        eVar = new e(aVar8, aVar11, aVar3, null, null, null, null, null, ribbonInfo, bool2.booleanValue(), 992);
        return eVar;
    }

    public final int e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "283910998")) {
            return ((Integer) iSurgeon.surgeon$dispatch("283910998", new Object[]{this, Boolean.valueOf(z)})).intValue();
        }
        return z ? 2131231024 : 2131231416;
    }

    @NotNull
    public final a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1663652519") ? (a) iSurgeon.surgeon$dispatch("-1663652519", new Object[]{this}) : b;
    }

    public final int g(@Nullable String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627881735")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1627881735", new Object[]{this, str})).intValue();
        }
        if (str == null) {
            return Integer.MAX_VALUE;
        }
        try {
            obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(str)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }
}
