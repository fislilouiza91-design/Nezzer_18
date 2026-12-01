package com.aliexpress.aepageflash.cache;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.IPageFlash;
import com.aliexpress.aepageflash.PageFlashCenter$getCacheByMemoryAndDisk$1;
import com.aliexpress.aepageflash.PageFlashCenter$getLocalDiskDataByShareCache$2;
import com.aliexpress.app.AEApp;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.io.File;
import java.util.Iterator;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c b = new c();
    public static final kotlinx.coroutines.sync.b a = new kotlinx.coroutines.sync.b();

    public static final void a(Context context, int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1604769844")) {
            iSurgeon.surgeon$dispatch("1604769844", new Object[]{b, context, str, Integer.valueOf(i)});
            return;
        }
        try {
            File[] fileArrListFiles = new File(context.getCacheDir(), "page_flash_cache" + str).listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > i) {
                Iterator it = y.f0(o.x(fileArrListFiles, new b()), fileArrListFiles.length - i).iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Nullable
    public final Object b(@NotNull AEApp aEApp, @NotNull String str, @NotNull String str2, @NotNull PageFlashCenter$getCacheByMemoryAndDisk$1 pageFlashCenter$getCacheByMemoryAndDisk$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1764536328") ? iSurgeon.surgeon$dispatch("1764536328", new Object[]{this, aEApp, str, str2, pageFlashCenter$getCacheByMemoryAndDisk$1}) : kotlinx.coroutines.f.c(q0.b, new DiskCacheTool$getDiskCache$2(aEApp, str, str2, null), pageFlashCenter$getCacheByMemoryAndDisk$1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Nullable
    public final Object c(@NotNull AEApp aEApp, @NotNull String str, @Nullable IPageFlash iPageFlash, @NotNull PageFlashCenter$getLocalDiskDataByShareCache$2 pageFlashCenter$getLocalDiskDataByShareCache$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "391535037") ? iSurgeon.surgeon$dispatch("391535037", new Object[]{this, aEApp, str, iPageFlash, pageFlashCenter$getLocalDiskDataByShareCache$2}) : kotlinx.coroutines.f.c(q0.b, new DiskCacheTool$getLocalDataFromDisk$2(iPageFlash, aEApp, str, null), pageFlashCenter$getLocalDiskDataByShareCache$2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(@NotNull AEApp aEApp, @NotNull String str, @NotNull String str2, @NotNull CacheItem cacheItem, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1670065589")) {
            iSurgeon.surgeon$dispatch("1670065589", new Object[]{this, aEApp, str, str2, cacheItem, Integer.valueOf(i)});
            return;
        }
        i.f(aEApp, "context");
        i.f(str, PhotoPickerActivity.BIZ_CODE);
        i.f(str2, "key");
        kotlinx.coroutines.f.a(f0.a(q0.b), (z) null, (CoroutineStart) null, new DiskCacheTool$save$1(aEApp, str, i, str2, cacheItem, null), 3);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(@NotNull AEApp aEApp, @NotNull String str, @NotNull CacheItem cacheItem, @Nullable IPageFlash iPageFlash) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1190666067")) {
            iSurgeon.surgeon$dispatch("-1190666067", new Object[]{this, aEApp, str, cacheItem, iPageFlash});
        } else {
            i.f(aEApp, "context");
            kotlinx.coroutines.f.a(f0.a(q0.b), (z) null, (CoroutineStart) null, new DiskCacheTool$saveLocalData$1(iPageFlash, aEApp, str, cacheItem, null), 3);
        }
    }
}
