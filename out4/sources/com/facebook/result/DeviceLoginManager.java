package com.facebook.result;

import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class DeviceLoginManager extends m {

    @NotNull
    public static final a l = new a();

    @NotNull
    public static final e<DeviceLoginManager> m = f.b(new kv1.a<DeviceLoginManager>() { // from class: com.facebook.login.DeviceLoginManager$Companion$instance$2
        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final DeviceLoginManager m53invoke() {
            return new DeviceLoginManager();
        }
    });

    public static final class a {
        public static final /* synthetic */ l<Object>[] a;

        static {
            m mVar = kotlin.jvm.internal.l.a;
            a = new l[]{mVar.property1(new PropertyReference1Impl(mVar.getOrCreateKotlinClass(a.class), "instance", "getInstance()Lcom/facebook/login/DeviceLoginManager;"))};
        }
    }
}
