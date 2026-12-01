package com.aliexpress.android.placeorder.usecase;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.types.WithUtParams;
import com.aliexpress.android.placeorder.ui.ahe.AHEAeTradePageEventEventHandler;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$5;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import d80.h;
import d80.j;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.Regex;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Regex b = new Regex("^\\d{11}$");

    @NotNull
    public final com.aliexpress.android.placeorder.repo.b a;

    public static abstract class a {

        /* JADX INFO: renamed from: com.aliexpress.android.placeorder.usecase.b$a$a, reason: collision with other inner class name */
        public static final class C0078a extends a {

            @NotNull
            public static final C0078a a = new C0078a();
        }

        /* JADX INFO: renamed from: com.aliexpress.android.placeorder.usecase.b$a$b, reason: collision with other inner class name */
        public static final class C0079b extends a {

            @NotNull
            public static final C0079b a = new C0079b();
        }

        public static final class c extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final DialogData a;

            public c(@NotNull DialogData dialogData) {
                this.a = dialogData;
            }

            @NotNull
            public final DialogData a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1966775234") ? (DialogData) iSurgeon.surgeon$dispatch("-1966775234", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2131517693")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("2131517693", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && i.a(this.a, ((c) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "250343092") ? ((Integer) iSurgeon.surgeon$dispatch("250343092", new Object[]{this})).intValue() : this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1530752048")) {
                    return (String) iSurgeon.surgeon$dispatch("-1530752048", new Object[]{this});
                }
                return "ShowDialog(dialogData=" + this.a + ')';
            }
        }
    }

    public b(@NotNull com.aliexpress.android.placeorder.repo.b bVar) {
        i.f(bVar, "repository");
        this.a = bVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b8, code lost:
    
        if (r6.equals(com.aliexpress.android.placeorder.types.DialogData.ActionBtn.WINE_LEGAL) == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c2, code lost:
    
        if (r6.equals(com.aliexpress.android.placeorder.types.DialogData.ActionBtn.CONTINUE_TO_CREATE_ORDER) == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c5, code lost:
    
        r11.a().O();
        r11.b().a(e80.a.e.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d5, code lost:
    
        return true;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v13, types: [com.aliexpress.android.placeorder.usecase.DialogLifecycleManager$handleCpfContinue$2] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.aliexpress.android.placeorder.usecase.DialogLifecycleManager$handleAddrInfoFilled$2] */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(@org.jetbrains.annotations.NotNull final com.aliexpress.android.placeorder.viewmodel.g r11, @org.jetbrains.annotations.NotNull com.aliexpress.android.placeorder.types.DialogData.ActionBtn r12, @org.jetbrains.annotations.NotNull final com.aliexpress.android.placeorder.types.DialogData r13, @org.jetbrains.annotations.NotNull java.lang.String r14, @org.jetbrains.annotations.NotNull final kv1.a<kotlin.l> r15) {
        /*
            Method dump skipped, instruction units count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.placeorder.usecase.b.a(com.aliexpress.android.placeorder.viewmodel.g, com.aliexpress.android.placeorder.types.DialogData$ActionBtn, com.aliexpress.android.placeorder.types.DialogData, java.lang.String, kv1.a):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean b(@NotNull g gVar, @NotNull String str, @Nullable PlaceOrderViewModel$submitFlowDelegate$5 placeOrderViewModel$submitFlowDelegate$5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192577762")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("192577762", new Object[]{this, gVar, str, placeOrderViewModel$submitFlowDelegate$5})).booleanValue();
        }
        switch (str) {
            case "PLACE_ORDER_ERROR_ONLY_POPUP_WINDOW":
                if (placeOrderViewModel$submitFlowDelegate$5 != null) {
                    placeOrderViewModel$submitFlowDelegate$5.invoke();
                }
            case "ADDRESS_NEED_FORCE_UPDATE":
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "63724816")) {
                    iSurgeon2.surgeon$dispatch("63724816", new Object[]{this, gVar});
                    return true;
                }
                DialogData dialogData = new DialogData();
                dialogData.setTitle("confirm_order_update_address_title");
                dialogData.setContent("confirm_order_update_address_content");
                dialogData.setBtnAlignType(0);
                DialogData.ActionBtn actionBtn = new DialogData.ActionBtn();
                actionBtn.setTitle("cancel");
                actionBtn.setStyle(0);
                actionBtn.setActionType(AHEAeTradePageEventEventHandler.AHE_EVENT_DISMISS);
                l lVar = l.a;
                DialogData.ActionBtn actionBtn2 = new DialogData.ActionBtn();
                actionBtn2.setTitle("update_dialog_ok");
                actionBtn2.setStyle(1);
                actionBtn2.setActionType(DialogData.ActionBtn.ADDR_UPDATE);
                dialogData.setActionBtns(r.g(new DialogData.ActionBtn[]{actionBtn, actionBtn2}));
                gVar.b().a(new e80.a.l(dialogData));
                return true;
            case "RU_PASSPORT_INFO_IS_NULL":
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1064691214")) {
                    iSurgeon3.surgeon$dispatch("1064691214", new Object[]{this, gVar});
                    return true;
                }
                String strF = gVar.a().f();
                gVar.a().g0(true);
                ArrayList arrayList = new ArrayList();
                DialogData.ActionBtn actionBtn3 = new DialogData.ActionBtn();
                actionBtn3.setTitle("passport_edit");
                actionBtn3.setStyle(1);
                actionBtn3.setActionType("passportEdit");
                arrayList.add(actionBtn3);
                if (strF != null && strF.length() != 0 && !strF.equalsIgnoreCase("ADDRESS")) {
                    DialogData.ActionBtn actionBtn4 = new DialogData.ActionBtn();
                    actionBtn4.setTitle("switch_delivery_type");
                    actionBtn4.setStyle(0);
                    actionBtn4.setActionType("switchDelivery");
                    arrayList.add(actionBtn4);
                }
                DialogData.ActionBtn actionBtn5 = new DialogData.ActionBtn();
                actionBtn5.setTitle("cancel");
                actionBtn5.setStyle(0);
                actionBtn5.setActionType(AHEAeTradePageEventEventHandler.AHE_EVENT_DISMISS);
                arrayList.add(actionBtn5);
                DialogData dialogData2 = new DialogData();
                dialogData2.setTitle("address_add_passport_information_title");
                dialogData2.setContent("confirm_order_use_no_worry_shipping_tip");
                dialogData2.setBtnAlignType(1);
                dialogData2.setActionBtns(arrayList);
                WithUtParams.UtParams utParams = new WithUtParams.UtParams();
                utParams.expName = "RuPassportAlert_Window";
                utParams.args = i0.g(new Pair[]{new Pair("ship_mtd", strF)});
                dialogData2.utParams = utParams;
                gVar.b().a(new e80.a.l(dialogData2));
                return true;
            case "ADDRESS_ID_IS_NULL":
                gVar.b().a(new e80.a.b("switchOrAdd"));
                return true;
            default:
                if (str.equals("PLACE_ORDER_ERROR_ONLY_POPUP_WINDOW")) {
                    if (placeOrderViewModel$submitFlowDelegate$5 != null) {
                        placeOrderViewModel$submitFlowDelegate$5.invoke();
                    }
                    return true;
                }
                return false;
        }
    }

    public final void c(@NotNull com.aliexpress.android.placeorder.ui.g gVar, @NotNull PageConfig pageConfig) {
        Integer streamEnd;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "158502185")) {
            iSurgeon.surgeon$dispatch("158502185", new Object[]{this, gVar, pageConfig});
            return;
        }
        i.f(gVar, "ctx");
        pageConfig.getCustomType();
        if (pageConfig.getStreamSequence() == null || ((streamEnd = pageConfig.getStreamEnd()) != null && streamEnd.intValue() == 1)) {
            DialogData dialogData = pageConfig.getDialogData();
            if (dialogData != null) {
                String popupIf = dialogData.getPopupIf();
                if (popupIf != null && popupIf.length() != 0) {
                    dialogData = null;
                }
                if (dialogData != null) {
                    gVar.b().a(new e80.a.l(dialogData));
                }
            }
            String toast = pageConfig.getToast();
            if (toast != null) {
                String str = toast.length() > 0 ? toast : null;
                if (str != null) {
                    gVar.b().a(new e80.a.m(str));
                }
            }
        }
    }

    @NotNull
    public final a d(@NotNull PageConfig pageConfig, @NotNull h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193683410")) {
            return (a) iSurgeon.surgeon$dispatch("-193683410", new Object[]{this, pageConfig, hVar});
        }
        i.f(pageConfig, "pageConfig");
        i.f(hVar, "sharedStore");
        PageConfig.CODInfo codInfo = pageConfig.getCodInfo();
        if (codInfo != null ? i.a(codInfo.getNeedValidatePhone(), Boolean.TRUE) : false) {
            return a.C0079b.a;
        }
        DialogData dialogData = pageConfig.getDialogData();
        if (dialogData == null || !i.a(dialogData.getPopupIf(), "submit")) {
            return a.C0078a.a;
        }
        return hVar.e() ? a.C0078a.a : new a.c(dialogData);
    }

    @Nullable
    public final j e(@Nullable String str) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386647562")) {
            return (j) iSurgeon.surgeon$dispatch("-1386647562", new Object[]{this, str});
        }
        if (w.E(str)) {
            return null;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            if (object != null && (jSONObject = object.getJSONObject(AHEWrapperView.TEMPLATE)) != null) {
                String string = jSONObject.getString("name");
                String string2 = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
                String string3 = jSONObject.getString("version");
                if (string != null && string.length() != 0 && string2 != null && string2.length() != 0 && string3 != null && string3.length() != 0) {
                    return new j(string, string2, string3);
                }
                return null;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
