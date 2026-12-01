package com.google.android.gms.dynamic;

import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.c;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.common.util.RetainForClient;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RetainForClient
@KeepForSdk
public final class ObjectWrapper<T> extends IObjectWrapper.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f43539a;

    public ObjectWrapper(Object obj) {
        this.f43539a = obj;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static <T> T unwrap(@NonNull IObjectWrapper iObjectWrapper) {
        if (iObjectWrapper instanceof ObjectWrapper) {
            return (T) ((ObjectWrapper) iObjectWrapper).f43539a;
        }
        IBinder iBinderAsBinder = iObjectWrapper.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i12 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i12++;
                field = field2;
            }
        }
        if (i12 != 1) {
            throw new IllegalArgumentException(c.a(declaredFields.length, "Unexpected number of IObjectWrapper declared fields: "));
        }
        g.i(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return (T) field.get(iBinderAsBinder);
        } catch (IllegalAccessException e12) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e12);
        } catch (NullPointerException e13) {
            throw new IllegalArgumentException("Binder object is null.", e13);
        }
    }

    @NonNull
    @KeepForSdk
    public static <T> IObjectWrapper wrap(@NonNull T t7) {
        return new ObjectWrapper(t7);
    }
}
