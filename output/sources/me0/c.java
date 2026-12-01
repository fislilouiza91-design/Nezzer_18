package me0;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.view.ultron.AddressUltronPresenter;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public Context f61794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f61795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public IDMComponent f61796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public IDMEvent f61797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public AddressUltronPresenter f61798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final HashMap<String, Object> f61799f = new HashMap<>();

    @Nullable
    public final IDMComponent a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1056203543") ? (IDMComponent) iSurgeon.surgeon$dispatch("-1056203543", new Object[]{this}) : this.f61796c;
    }

    @Nullable
    public final Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1414619307") ? (Context) iSurgeon.surgeon$dispatch("1414619307", new Object[]{this}) : this.f61794a;
    }

    @Nullable
    public final Object c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "645921776")) {
            return iSurgeon.surgeon$dispatch("645921776", new Object[]{this});
        }
        try {
            return this.f61797d;
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-80188334") ? (String) iSurgeon.surgeon$dispatch("-80188334", new Object[]{this}) : this.f61795b;
    }

    @Nullable
    public final <T> T e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314497600")) {
            return (T) iSurgeon.surgeon$dispatch("1314497600", new Object[]{this, str});
        }
        T t7 = (T) this.f61799f.get(str);
        if (t7 != null) {
            return t7;
        }
        try {
            throw new NullPointerException("null cannot be cast to non-null type T of com.aliexpress.component.ultron.event.UltronEvent.getExtraData");
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    @NotNull
    public final HashMap<String, Object> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-301359937") ? (HashMap) iSurgeon.surgeon$dispatch("-301359937", new Object[]{this}) : this.f61799f;
    }

    @Nullable
    public final <T extends ke0.b> T g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398424746")) {
            return (T) iSurgeon.surgeon$dispatch("398424746", new Object[]{this});
        }
        AddressUltronPresenter addressUltronPresenter = this.f61798e;
        if (addressUltronPresenter != null) {
            return addressUltronPresenter;
        }
        return null;
    }

    @NotNull
    public final void h(@NotNull IDMComponent component) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458974941")) {
        } else {
            i.f(component, "component");
            this.f61796c = component;
        }
    }

    @NotNull
    public final void i(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "347705283")) {
        } else {
            i.f(context, "context");
            this.f61794a = context;
        }
    }

    @NotNull
    public final void j(@NotNull IDMEvent iDMEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1645595260")) {
        } else {
            this.f61797d = iDMEvent;
        }
    }

    @NotNull
    public final void k(@NotNull String eventType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "524434302")) {
        } else {
            i.f(eventType, "eventType");
            this.f61795b = eventType;
        }
    }

    @NotNull
    public final void l(@NotNull Object obj, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-136170700")) {
        } else if (str != null) {
            this.f61799f.put(str, obj);
        }
    }

    @NotNull
    public final void m(@NotNull AddressUltronPresenter addressUltronPresenter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "73813460")) {
        } else {
            this.f61798e = addressUltronPresenter;
        }
    }

    public final void n(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1326793043")) {
            iSurgeon.surgeon$dispatch("1326793043", new Object[]{this, str});
        }
    }
}
