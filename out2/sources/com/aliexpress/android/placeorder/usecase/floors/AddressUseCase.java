package com.aliexpress.android.placeorder.usecase.floors;

import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.address.MailingAddressView;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.pojo.MailingAddress;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AddressUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g b;

    public AddressUseCase(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        this.a = iGalaxyComponent;
        this.b = gVar;
    }

    public final void a(String str, AddressUseCase$triggerChangeHouseAddress$1 addressUseCase$triggerChangeHouseAddress$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069455742")) {
            iSurgeon.surgeon$dispatch("-2069455742", new Object[]{this, str, addressUseCase$triggerChangeHouseAddress$1});
            return;
        }
        IGalaxyComponent iGalaxyComponent = this.a;
        iGalaxyComponent.record();
        if (addressUseCase$triggerChangeHouseAddress$1 != null) {
            addressUseCase$triggerChangeHouseAddress$1.invoke();
        }
        this.b.b().d(new e80.c.a(new f90.a(iGalaxyComponent, str)));
    }

    public final void b(int i, @Nullable Object obj, @Nullable MailingAddressView mailingAddressView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-661997916")) {
            iSurgeon.surgeon$dispatch("-661997916", new Object[]{this, Integer.valueOf(i), obj, mailingAddressView});
            return;
        }
        if (i != -1) {
            return;
        }
        Intent intent = obj instanceof Intent ? (Intent) obj : null;
        if (intent == null) {
            return;
        }
        long longExtra = intent.getLongExtra("selfPickUpAddressId", 0L);
        if (longExtra == 0) {
            long longExtra2 = intent.getLongExtra("newMailingAddressId", 0L);
            Long lValueOf = Long.valueOf(longExtra2);
            if (longExtra2 == 0) {
                lValueOf = null;
            }
            if (lValueOf == null) {
                return;
            } else {
                longExtra = lValueOf.longValue();
            }
        }
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.b;
        String strS = gVar.a().s();
        if (strS == null || strS.length() == 0) {
            f(longExtra, mailingAddressView);
        } else {
            gVar.a().a0(null);
            gVar.b().d(new e80.c.f(String.valueOf(longExtra)));
        }
    }

    public final void c(int i, @Nullable Object obj, @Nullable MailingAddressView mailingAddressView) {
        long jLongValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071992344")) {
            iSurgeon.surgeon$dispatch("-1071992344", new Object[]{this, Integer.valueOf(i), obj, mailingAddressView});
            return;
        }
        if (i != -1) {
            return;
        }
        Intent intent = obj instanceof Intent ? (Intent) obj : null;
        if (intent == null) {
            return;
        }
        if (mailingAddressView == null || !mailingAddressView.isPolandPickup()) {
            MailingAddress parcelableExtra = intent.getParcelableExtra("selfPickupPointAddress");
            if (parcelableExtra != null) {
                jLongValue = parcelableExtra.id;
            } else {
                String stringExtra = intent.getStringExtra("id");
                Long lI = stringExtra != null ? s.i(stringExtra) : null;
                if (lI == null) {
                    return;
                } else {
                    jLongValue = lI.longValue();
                }
            }
        } else {
            jLongValue = mailingAddressView.id;
        }
        f(jLongValue, mailingAddressView);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449129331")) {
            iSurgeon.surgeon$dispatch("449129331", new Object[]{this});
        } else {
            a("address.validatePhone", null);
        }
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1379234769") ? ((Boolean) iSurgeon.surgeon$dispatch("1379234769", new Object[]{this})).booleanValue() : this.b.a().G();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.placeorder.usecase.floors.AddressUseCase$triggerChangeHouseAddress$1] */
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
    public final void f(final long j, final MailingAddressView mailingAddressView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036398121")) {
            iSurgeon.surgeon$dispatch("-2036398121", new Object[]{this, Long.valueOf(j), mailingAddressView});
        } else {
            if (j == 0) {
                return;
            }
            a("ChangeHouseAddress", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.AddressUseCase$triggerChangeHouseAddress$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m921invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m921invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "158868589")) {
                        iSurgeon2.surgeon$dispatch("158868589", new Object[]{this});
                        return;
                    }
                    IGalaxyComponent iGalaxyComponent = this.this$0.a;
                    MailingAddressView mailingAddressView2 = new MailingAddressView();
                    long j2 = j;
                    MailingAddressView mailingAddressView3 = mailingAddressView;
                    mailingAddressView2.id = j2;
                    mailingAddressView2.addressType = mailingAddressView3 != null ? mailingAddressView3.addressType : null;
                    kotlin.l lVar = kotlin.l.a;
                    iGalaxyComponent.writeFields("addresses", kotlin.collections.q.b(mailingAddressView2));
                }
            });
        }
    }
}
