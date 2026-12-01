package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.PickUpPointData;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.pojo.MailingAddress;
import com.aliexpress.module_shipping_address_service.IShippingAddressService;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.Map;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g b;

    @Nullable
    public final PickUpPointData c;

    public f(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull com.aliexpress.android.placeorder.viewmodel.g gVar, @Nullable PickUpPointData pickUpPointData) {
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        this.a = iGalaxyComponent;
        this.b = gVar;
        this.c = pickUpPointData;
    }

    public static final void a(f fVar, PickUpUseCase$bindPickupAddress$1$onBusinessResult$1 pickUpUseCase$bindPickupAddress$1$onBusinessResult$1) {
        fVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682798088")) {
            iSurgeon.surgeon$dispatch("-1682798088", new Object[]{fVar, "ChangePickupPoint", pickUpUseCase$bindPickupAddress$1$onBusinessResult$1});
            return;
        }
        IGalaxyComponent iGalaxyComponent = fVar.a;
        iGalaxyComponent.record();
        pickUpUseCase$bindPickupAddress$1$onBusinessResult$1.invoke();
        fVar.b.b().d(new e80.c.a(new f90.a(iGalaxyComponent, "ChangePickupPoint")));
    }

    public final void b(int i, @NotNull String str, @Nullable Object obj) {
        Long lI;
        Long homeAddressId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "515183578")) {
            ((Boolean) iSurgeon.surgeon$dispatch("515183578", new Object[]{this, str, Integer.valueOf(i), obj})).getClass();
            return;
        }
        kotlin.jvm.internal.i.f(str, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        if (str.equals("PlaceOrderEvent") && i == 101) {
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 == null || (lI = s.i(str2)) == null) {
                return;
            }
            long jLongValue = lI.longValue();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1481624533")) {
                iSurgeon2.surgeon$dispatch("1481624533", new Object[]{this, lI});
                return;
            }
            com.aliexpress.android.placeorder.viewmodel.g gVar = this.b;
            gVar.b().d(e80.c.C0107c.a);
            IShippingAddressService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShippingAddressService.class);
            if (serviceInstance == null) {
                gVar.b().d(e80.c.d.a);
                gVar.b().a(new e80.a.m("Something went wrong. Please try again."));
            } else {
                PickUpPointData pickUpPointData = this.c;
                serviceInstance.bindAddressId((pickUpPointData == null || (homeAddressId = pickUpPointData.getHomeAddressId()) == null) ? 0L : homeAddressId.longValue(), jLongValue, pickUpPointData != null ? pickUpPointData.getExpressCode() : null, new com.aliexpress.service.task.task.async.a(), (Map) null, new b61.b() { // from class: com.aliexpress.android.placeorder.usecase.floors.PickUpUseCase$bindPickupAddress$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: Type inference failed for: r5v14, types: [com.aliexpress.android.placeorder.usecase.floors.PickUpUseCase$bindPickupAddress$1$onBusinessResult$1] */
                    public final void onBusinessResult(@Nullable BusinessResult businessResult) {
                        Exception exception;
                        String message;
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "978193467")) {
                            iSurgeon3.surgeon$dispatch("978193467", new Object[]{this, businessResult});
                            return;
                        }
                        String str3 = "Something went wrong. Please try again.";
                        final f fVar = this.a;
                        if (businessResult == null || businessResult.mResultCode != 0) {
                            if (businessResult != null && (exception = businessResult.getException()) != null && (message = exception.getMessage()) != null) {
                                str3 = message;
                            }
                            fVar.b.b().d(e80.c.d.a);
                            fVar.b.b().a(new e80.a.m(str3));
                            return;
                        }
                        Object data = businessResult.getData();
                        MailingAddress mailingAddress = data instanceof MailingAddress ? (MailingAddress) data : null;
                        final Long lValueOf = mailingAddress != null ? Long.valueOf(mailingAddress.id) : null;
                        if (lValueOf != null) {
                            f.a(fVar, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.PickUpUseCase$bindPickupAddress$1$onBusinessResult$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m924invoke();
                                    return kotlin.l.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m924invoke() {
                                    ISurgeon iSurgeon4 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon4, "319117895")) {
                                        iSurgeon4.surgeon$dispatch("319117895", new Object[]{this});
                                    } else {
                                        fVar.a.writeFields("homeAddressId", lValueOf);
                                    }
                                }
                            });
                        } else {
                            fVar.b.b().d(e80.c.d.a);
                            fVar.b.b().a(new e80.a.m("Something went wrong. Please try again."));
                        }
                    }
                });
            }
        }
    }
}
