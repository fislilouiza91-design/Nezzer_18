package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.address.MailingAddressView;
import com.aliexpress.android.placeorder.types.shipping.ShippingMethodData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.pojo.MailingAddress;
import com.aliexpress.module_shipping_address_service.IShippingAddressService;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ShippingUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g b;

    @NotNull
    public final ShippingMethodData c;

    public ShippingUseCase(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull com.aliexpress.android.placeorder.viewmodel.g gVar, @NotNull ShippingMethodData shippingMethodData) {
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        kotlin.jvm.internal.i.f(shippingMethodData, "shippingData");
        this.a = iGalaxyComponent;
        this.b = gVar;
        this.c = shippingMethodData;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    public final void a(Long l, final String str) {
        long j;
        long jLongValue;
        com.aliexpress.android.placeorder.viewmodel.g gVar;
        IShippingAddressService serviceInstance;
        JSONObject jSONObject;
        LinkedHashMap linkedHashMap;
        Long l2;
        int iA;
        String str2;
        Object value;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714010170")) {
            iSurgeon.surgeon$dispatch("-714010170", new Object[]{this, l, str});
            return;
        }
        ShippingMethodData shippingMethodData = this.c;
        if (l == null) {
            Long l3 = shippingMethodData.stationId;
            if (l3 != null) {
                jLongValue = l3.longValue();
            } else {
                j = 0;
            }
            gVar = this.b;
            gVar.b().d(e80.c.C0107c.a);
            serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShippingAddressService.class);
            if (serviceInstance == null) {
                gVar.b().d(e80.c.d.a);
                gVar.b().a(new e80.a.m("Something went wrong. Please try again."));
                return;
            }
            jSONObject = shippingMethodData.pickupInfo;
            if (jSONObject != null) {
                Set<Map.Entry> setEntrySet = jSONObject.entrySet();
                kotlin.jvm.internal.i.e(setEntrySet, "pickupJson.entries");
                iA = h0.a(s.m(setEntrySet));
                if (iA < 16) {
                    iA = 16;
                }
                linkedHashMap = new LinkedHashMap(iA);
                for (Map.Entry entry : setEntrySet) {
                    kotlin.jvm.internal.i.e(entry, "(k, v)");
                    str2 = (String) entry.getKey();
                    value = entry.getValue();
                    String str3 = InitSecurityBridge.BLANK_STRING;
                    if (str2 == null) {
                        str2 = InitSecurityBridge.BLANK_STRING;
                    }
                    if (value == null && (string = value.toString()) != null) {
                        str3 = string;
                    }
                    Pair pair = new Pair(str2, str3);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
            } else {
                linkedHashMap = null;
            }
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            l2 = shippingMethodData.addressId;
            if (l2 == null) {
                l2 = 0L;
            }
            serviceInstance.bindAddressId(l2.longValue(), j, shippingMethodData.expressCode, new com.aliexpress.service.task.task.async.a(), linkedHashMap2, new b61.b() { // from class: com.aliexpress.android.placeorder.usecase.floors.ShippingUseCase$bindPickupAddress$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void onBusinessResult(@Nullable BusinessResult businessResult) {
                    Exception exception;
                    String message;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2010332887")) {
                        iSurgeon2.surgeon$dispatch("-2010332887", new Object[]{this, businessResult});
                        return;
                    }
                    String str4 = "Something went wrong. Please try again.";
                    final ShippingUseCase shippingUseCase = this.a;
                    if (businessResult == null || businessResult.mResultCode != 0) {
                        if (businessResult != null && (exception = businessResult.getException()) != null && (message = exception.getMessage()) != null) {
                            str4 = message;
                        }
                        shippingUseCase.b.b().d(e80.c.d.a);
                        shippingUseCase.b.b().a(new e80.a.m(str4));
                        return;
                    }
                    Object data = businessResult.getData();
                    MailingAddress mailingAddress = data instanceof MailingAddress ? (MailingAddress) data : null;
                    final Long lValueOf = mailingAddress != null ? Long.valueOf(mailingAddress.id) : null;
                    if (lValueOf != null) {
                        final String str5 = str;
                        shippingUseCase.b("ChangePickupPoint", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.ShippingUseCase$bindPickupAddress$1$onBusinessResult$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m926invoke();
                                return kotlin.l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m926invoke() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1555961141")) {
                                    iSurgeon3.surgeon$dispatch("1555961141", new Object[]{this});
                                    return;
                                }
                                shippingUseCase.a.writeFields("pickupPointAddressId", lValueOf);
                                IGalaxyComponent iGalaxyComponent = shippingUseCase.a;
                                String str6 = str5;
                                if (str6 == null) {
                                    str6 = MailingAddressView.ADDRESS_TYPE_SELF_PICK_UP;
                                }
                                iGalaxyComponent.writeFields("selectedType", str6);
                            }
                        });
                    } else {
                        shippingUseCase.b.b().d(e80.c.d.a);
                        shippingUseCase.b.b().a(new e80.a.m("Something went wrong. Please try again."));
                    }
                }
            });
        }
        jLongValue = l.longValue();
        j = jLongValue;
        gVar = this.b;
        gVar.b().d(e80.c.C0107c.a);
        serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShippingAddressService.class);
        if (serviceInstance == null) {
            gVar.b().d(e80.c.d.a);
            gVar.b().a(new e80.a.m("Something went wrong. Please try again."));
            return;
        }
        jSONObject = shippingMethodData.pickupInfo;
        if (jSONObject != null) {
            Set<Map.Entry> setEntrySet2 = jSONObject.entrySet();
            kotlin.jvm.internal.i.e(setEntrySet2, "pickupJson.entries");
            iA = h0.a(s.m(setEntrySet2));
            if (iA < 16) {
                iA = 16;
            }
            linkedHashMap = new LinkedHashMap(iA);
            while (r5.hasNext()) {
                kotlin.jvm.internal.i.e(entry, "(k, v)");
                str2 = (String) entry.getKey();
                value = entry.getValue();
                String str4 = InitSecurityBridge.BLANK_STRING;
                if (str2 == null) {
                    str2 = InitSecurityBridge.BLANK_STRING;
                }
                if (value == null) {
                }
                Pair pair2 = new Pair(str2, str4);
                linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
            }
        } else {
            linkedHashMap = null;
        }
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        l2 = shippingMethodData.addressId;
        if (l2 == null) {
            l2 = 0L;
        }
        serviceInstance.bindAddressId(l2.longValue(), j, shippingMethodData.expressCode, new com.aliexpress.service.task.task.async.a(), linkedHashMap3, new b61.b() { // from class: com.aliexpress.android.placeorder.usecase.floors.ShippingUseCase$bindPickupAddress$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void onBusinessResult(@Nullable BusinessResult businessResult) {
                Exception exception;
                String message;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2010332887")) {
                    iSurgeon2.surgeon$dispatch("-2010332887", new Object[]{this, businessResult});
                    return;
                }
                String str5 = "Something went wrong. Please try again.";
                final ShippingUseCase shippingUseCase = this.a;
                if (businessResult == null || businessResult.mResultCode != 0) {
                    if (businessResult != null && (exception = businessResult.getException()) != null && (message = exception.getMessage()) != null) {
                        str5 = message;
                    }
                    shippingUseCase.b.b().d(e80.c.d.a);
                    shippingUseCase.b.b().a(new e80.a.m(str5));
                    return;
                }
                Object data = businessResult.getData();
                MailingAddress mailingAddress = data instanceof MailingAddress ? (MailingAddress) data : null;
                final Long lValueOf = mailingAddress != null ? Long.valueOf(mailingAddress.id) : null;
                if (lValueOf != null) {
                    final String str6 = str;
                    shippingUseCase.b("ChangePickupPoint", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.ShippingUseCase$bindPickupAddress$1$onBusinessResult$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m926invoke();
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m926invoke() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1555961141")) {
                                iSurgeon3.surgeon$dispatch("1555961141", new Object[]{this});
                                return;
                            }
                            shippingUseCase.a.writeFields("pickupPointAddressId", lValueOf);
                            IGalaxyComponent iGalaxyComponent = shippingUseCase.a;
                            String str7 = str6;
                            if (str7 == null) {
                                str7 = MailingAddressView.ADDRESS_TYPE_SELF_PICK_UP;
                            }
                            iGalaxyComponent.writeFields("selectedType", str7);
                        }
                    });
                } else {
                    shippingUseCase.b.b().d(e80.c.d.a);
                    shippingUseCase.b.b().a(new e80.a.m("Something went wrong. Please try again."));
                }
            }
        });
    }

    public final void b(String str, kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815114550")) {
            iSurgeon.surgeon$dispatch("-815114550", new Object[]{this, str, aVar});
            return;
        }
        IGalaxyComponent iGalaxyComponent = this.a;
        iGalaxyComponent.record();
        aVar.invoke();
        this.b.b().d(new e80.c.a(new f90.a(iGalaxyComponent, str)));
    }

    public final void c(int i, @NotNull String str, @Nullable Object obj) {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "363303322")) {
            ((Boolean) iSurgeon.surgeon$dispatch("363303322", new Object[]{this, str, Integer.valueOf(i), obj})).getClass();
            return;
        }
        kotlin.jvm.internal.i.f(str, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        if (str.equals("PlaceOrderEvent") && i == 101) {
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 == null || (lI = kotlin.text.s.i(str2)) == null) {
                return;
            }
            a(lI, MailingAddressView.ADDRESS_TYPE_SELF_PICK_UP);
        }
    }

    public final void d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123941743")) {
            iSurgeon.surgeon$dispatch("-123941743", new Object[]{this, str});
        } else {
            a(null, str);
        }
    }

    public final void e(@NotNull String str, @Nullable final String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623013175")) {
            iSurgeon.surgeon$dispatch("1623013175", new Object[]{this, str, str2});
        } else {
            b("ChangeShippingMtd", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.ShippingUseCase$switchToResidential$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m927invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m927invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "557922940")) {
                        iSurgeon2.surgeon$dispatch("557922940", new Object[]{this});
                        return;
                    }
                    ShippingUseCase shippingUseCase = this.this$0;
                    IGalaxyComponent iGalaxyComponent = shippingUseCase.a;
                    String str3 = str2;
                    if (str3 == null) {
                        str3 = shippingUseCase.c.selectedType;
                    }
                    iGalaxyComponent.writeFields("selectedType", str3);
                }
            });
        }
    }
}
