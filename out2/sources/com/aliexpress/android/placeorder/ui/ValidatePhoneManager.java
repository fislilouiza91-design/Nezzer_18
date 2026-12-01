package com.aliexpress.android.placeorder.ui;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/ValidatePhoneManager;", "Landroidx/lifecycle/w;", "Lz0/b;", "Lkotlin/l;", "onDestroy", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ValidatePhoneManager implements w, z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AEBasicActivity a;

    @NotNull
    public final d80.g b;

    @Nullable
    public String c;
    public boolean d;
    public boolean e;

    public ValidatePhoneManager(@NotNull AEBasicActivity aEBasicActivity, @NotNull d80.g gVar) {
        kotlin.jvm.internal.i.f(gVar, "eventHub");
        this.a = aEBasicActivity;
        this.b = gVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597047973")) {
            iSurgeon.surgeon$dispatch("597047973", new Object[]{this});
        } else {
            z0.d.c().a(this);
            aEBasicActivity.getLifecycle().a(this);
        }
    }

    public final boolean a(@Nullable PageConfig.CODInfo cODInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557988932")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1557988932", new Object[]{this, cODInfo})).booleanValue();
        }
        if (!this.d) {
            if (cODInfo != null ? kotlin.jvm.internal.i.a(cODInfo.getNeedValidatePhone(), Boolean.TRUE) : false) {
                this.c = cODInfo.getValidatePhoneUrl();
                cODInfo.getEditMobileUrl();
                this.e = true;
                String str = this.c;
                if (str != null) {
                    Nav.d(this.a).z(str);
                }
                return true;
            }
        }
        return false;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "908168973")) {
            iSurgeon.surgeon$dispatch("908168973", new Object[]{this});
        } else {
            this.d = false;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865397825")) {
            iSurgeon.surgeon$dispatch("865397825", new Object[]{this});
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1854078594")) {
                iSurgeon2.surgeon$dispatch("-1854078594", new Object[]{this});
            } else {
                z0.d.c().f(this);
            }
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2086157175")) {
            return (z0.c) iSurgeon.surgeon$dispatch("-2086157175", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i == 3005 && this.e) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1138760006")) {
                iSurgeon2.surgeon$dispatch("-1138760006", new Object[]{this, objArr});
                return null;
            }
            try {
                if (objArr.length != 0) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.String");
                        JSONObject object = JSON.parseObject((String) obj);
                        String string = object.getString("event");
                        object.getJSONObject("param");
                        if (string != null) {
                            int iHashCode = string.hashCode();
                            d80.g gVar = this.b;
                            if (iHashCode != -2121379380) {
                                if (iHashCode != -960464115) {
                                    if (iHashCode == 23772104 && string.equals("mobileVerifySuccess")) {
                                        this.d = true;
                                        gVar.a(e80.a.e.a);
                                        ke.i.t("ValidatePhoneManager", "mobileVerifySuccess", (Map) null);
                                        return null;
                                    }
                                } else if (string.equals("mobileVerifyError")) {
                                    this.d = false;
                                    ke.i.t("ValidatePhoneManager", "mobileVerifyError", (Map) null);
                                    return null;
                                }
                            } else if (string.equals("mobileEdit")) {
                                gVar.a(new e80.a.b("edit"));
                                ke.i.t("ValidatePhoneManager", "mobileEdit", (Map) null);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
