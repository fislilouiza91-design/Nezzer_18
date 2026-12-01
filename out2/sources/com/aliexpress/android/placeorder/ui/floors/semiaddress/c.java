package com.aliexpress.android.placeorder.ui.floors.semiaddress;

import android.app.Activity;
import android.content.Intent;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.address.MailingAddressView;
import com.aliexpress.android.placeorder.types.half.SemiAddressCornerMode;
import com.aliexpress.android.placeorder.types.half.SemiAddressFloorData;
import com.aliexpress.android.placeorder.types.half.SemiAddressItem;
import com.aliexpress.android.placeorder.usecase.floors.l;
import com.aliexpress.android.placeorder.usecase.floors.m;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.framework.pojo.MailingAddress;
import d80.h;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final m d;

    @Nullable
    public final SemiAddressFloorData e;

    @NotNull
    public final SemiAddressViewModel$navigateForGuide$1 f;

    public c(IGalaxyComponent iGalaxyComponent) {
        Object obj;
        m mVar = new m();
        super(iGalaxyComponent);
        this.d = mVar;
        this.f = SemiAddressViewModel$navigateForGuide$1.INSTANCE;
        try {
            JSONObject fields = getData().getFields();
            String jSONString = fields != null ? fields.toJSONString() : null;
            obj = Result.constructor-impl(jSONString == null ? null : (SemiAddressFloorData) JSON.parseObject(jSONString, SemiAddressFloorData.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        this.e = (SemiAddressFloorData) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        Object obj;
        final long jLongValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66569832")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-66569832", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.C0106a) {
            e80.a.C0106a c0106a = (e80.a.C0106a) aVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2078625178")) {
                iSurgeon2.surgeon$dispatch("2078625178", new Object[]{this, c0106a});
            } else {
                Object objA = c0106a.a();
                Intent intent = objA instanceof Intent ? (Intent) objA : null;
                if (l.a.a(c0106a.b(), c0106a.c(), intent != null)) {
                    if (intent == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1064298285")) {
                        jLongValue = ((Long) iSurgeon3.surgeon$dispatch("1064298285", new Object[]{this, intent})).longValue();
                    } else {
                        try {
                            MailingAddress parcelableExtra = intent.getParcelableExtra("selfPickupPointAddress");
                            obj = Result.constructor-impl(Long.valueOf(this.d.j(parcelableExtra != null ? Long.valueOf(parcelableExtra.id) : null, intent.getStringExtra("id"), intent.getLongExtra("selfPickUpAddressId", 0L), intent.getLongExtra("newMailingAddressId", 0L))));
                        } catch (Throwable th) {
                            obj = Result.constructor-impl(g.a(th));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = 0L;
                        }
                        jLongValue = ((Number) obj).longValue();
                    }
                    if (jLongValue != 0) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1444588850")) {
                            iSurgeon4.surgeon$dispatch("-1444588850", new Object[]{this, Long.valueOf(jLongValue)});
                        } else {
                            SemiAddressItem semiAddressItemD1 = d1();
                            final String addressType = semiAddressItemD1 != null ? semiAddressItemD1.getAddressType() : null;
                            P0("ChangeHouseAddress", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.floors.semiaddress.SemiAddressViewModel$triggerChangeHouseAddress$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m884invoke();
                                    return kotlin.l.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m884invoke() {
                                    ISurgeon iSurgeon5 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon5, "-981645413")) {
                                        iSurgeon5.surgeon$dispatch("-981645413", new Object[]{this});
                                        return;
                                    }
                                    IGalaxyComponent data = this.this$0.getData();
                                    MailingAddressView mailingAddressView = new MailingAddressView();
                                    long j = jLongValue;
                                    String str = addressType;
                                    mailingAddressView.id = j;
                                    mailingAddressView.addressType = str;
                                    kotlin.l lVar = kotlin.l.a;
                                    data.writeFields("addresses", q.b(mailingAddressView));
                                }
                            });
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-874913213") ? (d80.c) iSurgeon.surgeon$dispatch("-874913213", new Object[]{this}) : Z0(true);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Z0(boolean z) {
        Activity activity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403581331")) {
            return (d80.c) iSurgeon.surgeon$dispatch("403581331", new Object[]{this, Boolean.valueOf(z)});
        }
        if (h1()) {
            return d80.c.b.a;
        }
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1616197816")) {
                iSurgeon2.surgeon$dispatch("-1616197816", new Object[]{this});
            } else {
                com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
                if (gVarT0 != null && (activity = gVarT0.getActivity()) != null) {
                    try {
                        this.f.invoke(activity, "https://ilogisticsaddress.aliexpress.com/addaddress.htm");
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(g.a(th));
                    }
                }
            }
        }
        return new d80.c.a("ADDRESS_ID_IS_NULL_CLIENT");
    }

    @NotNull
    public final String a1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308290982")) {
            return (String) iSurgeon.surgeon$dispatch("-1308290982", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        return this.d.a(str, m1());
    }

    @NotNull
    public final Map<String, String> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1703214434") ? (Map) iSurgeon.surgeon$dispatch("1703214434", new Object[]{this}) : this.d.c(h1());
    }

    @NotNull
    public final Map<String, String> c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "225601897") ? (Map) iSurgeon.surgeon$dispatch("225601897", new Object[]{this}) : this.d.d();
    }

    @Nullable
    public final SemiAddressItem d1() {
        List<SemiAddressItem> addresses;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319021326")) {
            return (SemiAddressItem) iSurgeon.surgeon$dispatch("-1319021326", new Object[]{this});
        }
        SemiAddressFloorData semiAddressFloorData = this.e;
        if (semiAddressFloorData == null || (addresses = semiAddressFloorData.getAddresses()) == null) {
            return null;
        }
        return (SemiAddressItem) y.I(addresses);
    }

    @NotNull
    public final Map<String, Object> e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2039277176")) {
            return (Map) iSurgeon.surgeon$dispatch("2039277176", new Object[]{this});
        }
        f80.a aVarF1 = f1();
        SemiAddressFloorData semiAddressFloorData = this.e;
        return this.d.g(aVarF1, semiAddressFloorData != null ? semiAddressFloorData.getTargetAddressLanguage() : null, m1());
    }

    @NotNull
    public final f80.a f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1709105882") ? (f80.a) iSurgeon.surgeon$dispatch("-1709105882", new Object[]{this}) : this.d.h(this.e);
    }

    @NotNull
    public final SemiAddressCornerMode g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1252328336")) {
            return (SemiAddressCornerMode) iSurgeon.surgeon$dispatch("1252328336", new Object[]{this});
        }
        SemiAddressCornerMode.Companion companion = SemiAddressCornerMode.INSTANCE;
        SemiAddressFloorData semiAddressFloorData = this.e;
        return companion.a(semiAddressFloorData != null ? semiAddressFloorData.getCornerMode() : null);
    }

    public final boolean h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "155281958") ? ((Boolean) iSurgeon.surgeon$dispatch("155281958", new Object[]{this})).booleanValue() : this.d.f(this.e);
    }

    @NotNull
    public final String i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "447706944") ? (String) iSurgeon.surgeon$dispatch("447706944", new Object[]{this}) : this.d.i(d1());
    }

    @NotNull
    public final String j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1178282651") ? (String) iSurgeon.surgeon$dispatch("-1178282651", new Object[]{this}) : this.d.b(d1());
    }

    public final boolean m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "470987519")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("470987519", new Object[]{this})).booleanValue();
        }
        h hVarU0 = U0();
        if (hVarU0 != null) {
            return hVarU0.G();
        }
        return false;
    }
}
