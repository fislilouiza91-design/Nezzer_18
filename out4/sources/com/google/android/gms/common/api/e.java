package com.google.android.gms.common.api;

import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public abstract class e {

    @GuardedBy("allClients")
    public static final Set a = Collections.newSetFromMap(new WeakHashMap());

    @Deprecated
    public interface a extends com.google.android.gms.common.api.internal.f {
    }

    @Deprecated
    public interface b extends com.google.android.gms.common.api.internal.l {
    }
}
