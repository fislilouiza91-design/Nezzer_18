package com.aliexpress.module.share.service.contact;

import android.app.Application;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/module/share/service/contact/ContactServiceImpl;", "Lcom/aliexpress/module/share/service/contact/IContactService;", "<init>", "()V", "Landroid/app/Application;", "app", "Lkotlin/l;", "init", "(Landroid/app/Application;)V", "Landroid/content/Context;", "context", "Lcom/aliexpress/module/share/service/contact/IContactService$IGetContactCallback;", "callback", "getContactList", "(Landroid/content/Context;Lcom/aliexpress/module/share/service/contact/IContactService$IGetContactCallback;)V", "Lcom/aliexpress/module/share/service/contact/IContactService$IUploadCallback;", "uploadContactList", "(Landroid/content/Context;Lcom/aliexpress/module/share/service/contact/IContactService$IUploadCallback;)V", "uploadContactPermissionStatus", "Companion", "module-share-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ContactServiceImpl extends IContactService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String SP_NAME_CONTACT = "CONTACT_INFO";
    public static final int UPLOAD_SIZE = 50;

    @Override // com.aliexpress.module.share.service.contact.IContactService
    public void getContactList(@NotNull Context context, @NotNull IContactService.IGetContactCallback callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418476078")) {
            iSurgeon.surgeon$dispatch("-1418476078", new Object[]{this, context, callback});
            return;
        }
        i.f(context, "context");
        i.f(callback, "callback");
        callback.onResult(new ArrayList<>());
    }

    @Override // com.alibaba.droid.ripper.c
    public void init(@Nullable Application app) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1738447255")) {
            iSurgeon.surgeon$dispatch("-1738447255", new Object[]{this, app});
        }
    }

    @Override // com.aliexpress.module.share.service.contact.IContactService
    public void uploadContactList(@NotNull Context context, @NotNull IContactService.IUploadCallback callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814238148")) {
            iSurgeon.surgeon$dispatch("1814238148", new Object[]{this, context, callback});
            return;
        }
        i.f(context, "context");
        i.f(callback, "callback");
        callback.onResult(101, 0);
    }

    @Override // com.aliexpress.module.share.service.contact.IContactService
    public void uploadContactPermissionStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1634276316")) {
            iSurgeon.surgeon$dispatch("-1634276316", new Object[]{this});
        }
    }
}
