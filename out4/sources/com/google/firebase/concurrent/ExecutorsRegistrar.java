package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import androidx.lifecycle.r0;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.annotations.concurrent.UiThread;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Qualified;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final com.google.firebase.components.l<ScheduledExecutorService> a = new com.google.firebase.components.l<>(new o());
    public static final com.google.firebase.components.l<ScheduledExecutorService> b = new com.google.firebase.components.l<>(new p());
    public static final com.google.firebase.components.l<ScheduledExecutorService> c = new com.google.firebase.components.l<>(new q());
    public static final com.google.firebase.components.l<ScheduledExecutorService> d = new com.google.firebase.components.l<>(new r());

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<com.google.firebase.components.a<?>> getComponents() {
        Qualified qualified = new Qualified(Background.class, ScheduledExecutorService.class);
        Qualified[] qualifiedArr = {new Qualified(Background.class, ExecutorService.class), new Qualified(Background.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(qualified);
        for (Qualified qualified2 : qualifiedArr) {
            com.google.firebase.components.p.a(qualified2, "Null interface");
        }
        Collections.addAll(hashSet, qualifiedArr);
        com.google.firebase.components.a aVar = new com.google.firebase.components.a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new com.alibaba.fastjson.serializer.b(), hashSet3);
        Qualified qualified3 = new Qualified(Blocking.class, ScheduledExecutorService.class);
        Qualified[] qualifiedArr2 = {new Qualified(Blocking.class, ExecutorService.class), new Qualified(Blocking.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(qualified3);
        for (Qualified qualified4 : qualifiedArr2) {
            com.google.firebase.components.p.a(qualified4, "Null interface");
        }
        Collections.addAll(hashSet4, qualifiedArr2);
        com.google.firebase.components.a aVar2 = new com.google.firebase.components.a(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new r0(), hashSet6);
        Qualified qualified5 = new Qualified(Lightweight.class, ScheduledExecutorService.class);
        Qualified[] qualifiedArr3 = {new Qualified(Lightweight.class, ExecutorService.class), new Qualified(Lightweight.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(qualified5);
        for (Qualified qualified6 : qualifiedArr3) {
            com.google.firebase.components.p.a(qualified6, "Null interface");
        }
        Collections.addAll(hashSet7, qualifiedArr3);
        com.google.firebase.components.a aVar3 = new com.google.firebase.components.a(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new s(), hashSet9);
        Qualified qualified7 = new Qualified(UiThread.class, Executor.class);
        HashSet hashSet10 = new HashSet();
        HashSet hashSet11 = new HashSet();
        HashSet hashSet12 = new HashSet();
        hashSet10.add(qualified7);
        Collections.addAll(hashSet10, new Qualified[0]);
        return Arrays.asList(aVar, aVar2, aVar3, new com.google.firebase.components.a(null, new HashSet(hashSet10), new HashSet(hashSet11), 0, 0, new com.alibaba.felin.core.popup.a(), hashSet12));
    }
}
