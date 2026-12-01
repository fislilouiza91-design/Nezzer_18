package com.aliexpress.module.share.service.contact;

import android.content.Context;
import com.alibaba.droid.ripper.c;
import com.aliexpress.module.share.service.contact.data.pojo.AddressInfo;
import com.taobao.agoo.control.data.BaseDO;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\u0003¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/module/share/service/contact/IContactService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/aliexpress/module/share/service/contact/IContactService$IGetContactCallback;", "callback", "Lkotlin/l;", "getContactList", "(Landroid/content/Context;Lcom/aliexpress/module/share/service/contact/IContactService$IGetContactCallback;)V", "Lcom/aliexpress/module/share/service/contact/IContactService$IUploadCallback;", "uploadContactList", "(Landroid/content/Context;Lcom/aliexpress/module/share/service/contact/IContactService$IUploadCallback;)V", "uploadContactPermissionStatus", "IGetContactCallback", "IUploadCallback", "module-share-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class IContactService extends c {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/module/share/service/contact/IContactService$IGetContactCallback;", "", "Ljava/util/ArrayList;", "Lcom/aliexpress/module/share/service/contact/data/pojo/AddressInfo;", "contacts", "Lkotlin/l;", "onResult", "(Ljava/util/ArrayList;)V", "module-share-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface IGetContactCallback {
        void onResult(@NotNull ArrayList<AddressInfo> contacts);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/module/share/service/contact/IContactService$IUploadCallback;", "", "", BaseDO.JSON_ERRORCODE, "totalCount", "Lkotlin/l;", "onResult", "(II)V", "module-share-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface IUploadCallback {
        void onResult(int resultCode, int totalCount);
    }

    public abstract void getContactList(@NotNull Context context, @NotNull IGetContactCallback callback);

    public abstract void uploadContactList(@NotNull Context context, @NotNull IUploadCallback callback);

    public abstract void uploadContactPermissionStatus();
}
