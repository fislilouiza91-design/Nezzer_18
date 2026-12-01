package com.aliexpress.android.placeorder.ui.floors.shoptitle;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.ui.popup.remark.AEGProductRemarksEditDialogV2Fragment;
import com.aliexpress.android.placeorder.usecase.floors.q;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.Map;
import jt.b;
import jt.c;
import kotlin.Result;
import kotlin.collections.d0;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.g;
import kotlin.ranges.IntRange;
import kotlin.ranges.h;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ShopTitleViewModelWithAHE extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String d;
    public int e;

    @Nullable
    public String f;

    @NotNull
    public final e0<Boolean> g;

    @Nullable
    public q h;

    public static final class a implements c.InterfaceC0150c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // jt.c.InterfaceC0150c
        @Nullable
        public final b a(@NotNull IGalaxyComponent iGalaxyComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "236744432")) {
                return (b) iSurgeon.surgeon$dispatch("236744432", new Object[]{this, iGalaxyComponent});
            }
            if (kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "aeg_shop_title_std")) {
                try {
                    JSONObject fields = iGalaxyComponent.getFields();
                    if (fields != null) {
                        ShopTitleViewModelWithAHE shopTitleViewModelWithAHE = new ShopTitleViewModelWithAHE(iGalaxyComponent);
                        shopTitleViewModelWithAHE.d1(fields.getString(AEDetailRichTextBannerItem.TYPE_ICON));
                        shopTitleViewModelWithAHE.h1(fields.getString("title"));
                        shopTitleViewModelWithAHE.i1(fields.getString("uneidtIcon"));
                        shopTitleViewModelWithAHE.c1(fields.getString("editIcon"));
                        shopTitleViewModelWithAHE.e1(fields.getString("editInputNote"));
                        int intValue = fields.getIntValue("editMaxLength");
                        Integer numValueOf = Integer.valueOf(intValue);
                        if (intValue <= 0) {
                            numValueOf = null;
                        }
                        shopTitleViewModelWithAHE.f1(numValueOf != null ? numValueOf.intValue() : 512);
                        shopTitleViewModelWithAHE.g1(c(fields.getJSONArray("signatures")));
                        obj = Result.constructor-impl(shopTitleViewModelWithAHE);
                        return (b) (Result.isFailure-impl(obj) ? null : obj);
                    }
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
            }
            return null;
        }

        public final String c(JSONArray jSONArray) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1529661226")) {
                return (String) iSurgeon.surgeon$dispatch("-1529661226", new Object[]{this, jSONArray});
            }
            if (jSONArray == null) {
                return null;
            }
            IntRange intRangeE = h.e(0, jSONArray.size());
            ArrayList arrayList = new ArrayList();
            d0 it = intRangeE.iterator();
            while (it.hasNext()) {
                String string = jSONArray.getString(it.c());
                if (string != null) {
                    arrayList.add(string);
                }
            }
            String strN = y.N(arrayList, "_", (String) null, (String) null, (l) null, 62);
            if (strN.length() > 0) {
                return strN;
            }
            return null;
        }
    }

    public ShopTitleViewModelWithAHE(@NotNull IGalaxyComponent iGalaxyComponent) {
        super(iGalaxyComponent);
        this.e = 512;
        this.g = new e0<>(Boolean.FALSE);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final Map<String, Object> N0() {
        Map<String, Object> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140068427")) {
            return (Map) iSurgeon.surgeon$dispatch("1140068427", new Object[]{this});
        }
        q qVar = this.h;
        return (qVar == null || (mapA = qVar.a()) == null) ? i0.e() : mapA;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153208249")) {
            iSurgeon.surgeon$dispatch("1153208249", new Object[]{this, gVar});
            return;
        }
        String str = this.f;
        if (str == null) {
            return;
        }
        this.h = new q(gVar, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.android.placeorder.ui.floors.shoptitle.ShopTitleViewModelWithAHE$openRemarkDialog$1] */
    public final void a1(@NotNull FragmentActivity fragmentActivity) {
        String strB;
        PageConfig pageConfigC;
        String customType;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1113254185")) {
            iSurgeon.surgeon$dispatch("-1113254185", new Object[]{this, fragmentActivity});
            return;
        }
        AEGProductRemarksEditDialogV2Fragment.a aVar = AEGProductRemarksEditDialogV2Fragment.s;
        String str = this.d;
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-391156034")) {
            strB = (String) iSurgeon2.surgeon$dispatch("-391156034", new Object[]{this});
        } else {
            q qVar = this.h;
            strB = qVar != null ? qVar.b() : null;
        }
        if (strB == null) {
            strB = InitSecurityBridge.BLANK_STRING;
        }
        int i = this.e;
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        if (gVarT0 != null && (pageConfigC = gVarT0.c()) != null && (customType = pageConfigC.getCustomType()) != null) {
            str2 = customType;
        }
        AEGProductRemarksEditDialogV2Fragment aEGProductRemarksEditDialogV2FragmentA = aVar.a(i, str, strB, str2);
        aEGProductRemarksEditDialogV2FragmentA.T2(new l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.floors.shoptitle.ShopTitleViewModelWithAHE$openRemarkDialog$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str3) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1271293641")) {
                    iSurgeon3.surgeon$dispatch("-1271293641", new Object[]{this, str3});
                } else {
                    kotlin.jvm.internal.i.f(str3, AEDetailRichTextBannerItem.TYPE_TEXT);
                    this.this$0.b1(str3);
                }
            }
        });
        aEGProductRemarksEditDialogV2FragmentA.show(fragmentActivity.getSupportFragmentManager(), "AEGProductRemarksEditDialog");
    }

    public final void b1(@Nullable String str) {
        String strC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394670656")) {
            iSurgeon.surgeon$dispatch("-394670656", new Object[]{this, str});
            return;
        }
        q qVar = this.h;
        if (qVar == null || (strC = qVar.c(str)) == null) {
            return;
        }
        this.g.j(Boolean.valueOf(strC.length() > 0));
    }

    public final void c1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "118512975")) {
            iSurgeon.surgeon$dispatch("118512975", new Object[]{this, str});
        }
    }

    public final void d1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051285225")) {
            iSurgeon.surgeon$dispatch("-1051285225", new Object[]{this, str});
        }
    }

    public final void e1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1937953296")) {
            iSurgeon.surgeon$dispatch("-1937953296", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }

    public final void f1(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1057913259")) {
            iSurgeon.surgeon$dispatch("1057913259", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.e = i;
        }
    }

    public final void g1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337653816")) {
            iSurgeon.surgeon$dispatch("1337653816", new Object[]{this, str});
        } else {
            this.f = str;
        }
    }

    public final void h1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792499207")) {
            iSurgeon.surgeon$dispatch("-792499207", new Object[]{this, str});
        }
    }

    public final void i1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-229017172")) {
            iSurgeon.surgeon$dispatch("-229017172", new Object[]{this, str});
        }
    }
}
