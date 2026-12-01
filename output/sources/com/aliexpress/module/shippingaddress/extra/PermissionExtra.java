package com.aliexpress.module.shippingaddress.extra;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.shippingaddress.permission.i;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/module/shippingaddress/extra/PermissionExtra;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Lcom/aliexpress/module/shippingaddress/permission/i;", "a", "Lcom/aliexpress/module/shippingaddress/permission/i;", "getPermissionCallback", "()Lcom/aliexpress/module/shippingaddress/permission/i;", "setPermissionCallback", "(Lcom/aliexpress/module/shippingaddress/permission/i;)V", "permissionCallback", "", "b", "Z", "getCheckPermission", "()Z", "setCheckPermission", "(Z)V", "checkPermission", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public abstract class PermissionExtra extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public i permissionCallback;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public boolean checkPermission;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f35933c;

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225089329")) {
            iSurgeon.surgeon$dispatch("-225089329", new Object[]{this});
            return;
        }
        HashMap map = this.f35933c;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829684253")) {
            return (View) iSurgeon.surgeon$dispatch("-1829684253", new Object[]{this, Integer.valueOf(i12)});
        }
        if (this.f35933c == null) {
            this.f35933c = new HashMap();
        }
        View view = (View) this.f35933c.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f35933c.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    public final boolean getCheckPermission() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "329681407") ? ((Boolean) iSurgeon.surgeon$dispatch("329681407", new Object[]{this})).booleanValue() : this.checkPermission;
    }

    @Nullable
    public final i getPermissionCallback() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1792379618") ? (i) iSurgeon.surgeon$dispatch("-1792379618", new Object[]{this}) : this.permissionCallback;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.auth.ui.BaseAuthActivity, com.aliexpress.framework.base.BaseTrafficActivity, com.aliexpress.framework.base.BaseSupervisorActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.framework.AlgBaseActivity, ke.f
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.auth.ui.BaseAuthActivity, com.aliexpress.framework.base.BaseTrafficActivity, com.aliexpress.framework.base.BaseSupervisorActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.framework.AlgBaseActivity, ke.f
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public final void setCheckPermission(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1351604307")) {
            iSurgeon.surgeon$dispatch("-1351604307", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.checkPermission = z12;
        }
    }

    public final void setPermissionCallback(@Nullable i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-614638606")) {
            iSurgeon.surgeon$dispatch("-614638606", new Object[]{this, iVar});
        } else {
            this.permissionCallback = iVar;
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.auth.ui.BaseAuthActivity, com.aliexpress.framework.base.BaseTrafficActivity, com.aliexpress.framework.base.BaseSupervisorActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.framework.AlgBaseActivity, ke.e
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
