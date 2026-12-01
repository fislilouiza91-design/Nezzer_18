package com.aliexpress.common.util;

import android.annotation.SuppressLint;
import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Random a = new Random();

    @SuppressLint({"SimpleDateFormat"})
    public static File a(AEApp aEApp) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-910115643")) {
            return (File) iSurgeon.surgeon$dispatch("-910115643", new Object[]{aEApp});
        }
        String strB = android.taobao.windvane.extra.uc.i.b("IMG_", new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()), "_");
        File fileB = b(aEApp);
        StringBuilder sbA = m0.b.a(strB);
        sbA.append(a.nextInt());
        sbA.append(".jpg");
        return new File(fileB, sbA.toString());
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
    public static File b(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "574951266")) {
            return (File) iSurgeon.surgeon$dispatch("574951266", new Object[]{aEApp, "Aliexpress"});
        }
        if (!com.aliexpress.service.utils.a.r() || (Build.VERSION.SDK_INT < 33 && !f61.b.c(aEApp, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}))) {
            com.aliexpress.service.utils.l.h("TakePhotoUtil", "External storage is not mounted READ/WRITE.", new Object[0]);
            return null;
        }
        File fileA = c.a();
        if (fileA == null || fileA.mkdirs() || fileA.exists()) {
            return fileA;
        }
        com.aliexpress.service.utils.l.a("TakePhotoUtil", "failed to create directory", new Object[0]);
        return null;
    }

    public static File c(AEApp aEApp, String str) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1944416452")) {
            return (File) iSurgeon.surgeon$dispatch("1944416452", new Object[]{aEApp, str});
        }
        if (str == null) {
            return null;
        }
        int length = str.length() / 2;
        StringBuilder sbA = m0.b.a(String.valueOf(str.substring(0, length).hashCode()));
        sbA.append(String.valueOf(str.substring(length).hashCode()));
        return new File(b(aEApp), android.taobao.windvane.jsbridge.api.d.b(sbA.toString(), ".jpg"));
    }
}
