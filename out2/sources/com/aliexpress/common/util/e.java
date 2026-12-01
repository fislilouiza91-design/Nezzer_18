package com.aliexpress.common.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.exception.AeNeedLoginException;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.io.net.akita.exception.AkServerStatusException;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final androidx.core.util.e<a> a = new androidx.core.util.e<>(10);

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1446023625")) {
                iSurgeon.surgeon$dispatch("-1446023625", new Object[]{this});
                return;
            }
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1209375357")) {
                iSurgeon.surgeon$dispatch("1209375357", new Object[]{this});
            } else {
                a();
            }
        }
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1983856075")) {
            return (a) iSurgeon.surgeon$dispatch("1983856075", new Object[0]);
        }
        a aVar = (a) a.acquire();
        if (aVar == null) {
            aVar = new a();
        }
        aVar.a();
        return aVar;
    }

    public static void b(AkException akException, va0.a aVar) {
        boolean zE = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1760824471")) {
            iSurgeon.surgeon$dispatch("1760824471", new Object[]{akException, aVar});
            return;
        }
        try {
            zE = com.alibaba.aliexpress.gundam.ocean.mtop.a.c().e(aVar.getApiName(), aVar.getApiVersion());
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (zE) {
                e(akException, aVar);
            } else {
                d(akException);
            }
        } catch (Exception unused) {
        }
    }

    public static void c(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38758850")) {
            iSurgeon.surgeon$dispatch("-38758850", new Object[]{aVar});
            return;
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(aVar.a)) {
            map.put("code", aVar.a);
        }
        if (!TextUtils.isEmpty(aVar.c)) {
            map.put("trackUrl", aVar.c);
        }
        if (!TextUtils.isEmpty(aVar.d)) {
            map.put("traceId", aVar.d);
        }
        if (!TextUtils.isEmpty(aVar.e)) {
            map.put("host", aVar.e);
        }
        if (!TextUtils.isEmpty(aVar.f)) {
            map.put("apiName", aVar.f);
        }
        if (!TextUtils.isEmpty(aVar.h)) {
            map.put("ip", aVar.h);
        }
        if (!TextUtils.isEmpty(aVar.g)) {
            map.put("message", aVar.g);
        }
        if (!TextUtils.isEmpty(aVar.i)) {
            map.put("stack", aVar.i);
        }
        if (!TextUtils.isEmpty(aVar.b)) {
            map.put("serverErrorCode", aVar.b);
        }
        if (!aVar.f.contains("listAkamaiEdgeIp") && !aVar.f.contains("dns.get")) {
            ke.i.u("BUSINESS_ERROR", map);
            com.aliexpress.service.utils.l.c("BusinessErrorTrack", map.toString(), new Object[0]);
        }
        a.a(aVar);
        aVar.b();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9  */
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
    public static void d(AkException akException) {
        String trackURL;
        String strValueOf;
        String str;
        String str2;
        String message;
        String strA;
        int iIndexOf;
        int iIndexOf2;
        String strSubstring;
        String strSubstring2;
        String strA2;
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446284343")) {
            iSurgeon.surgeon$dispatch("-1446284343", new Object[]{akException});
            return;
        }
        boolean z = akException instanceof AkInvokeException;
        if (z && 65530 == ((AkInvokeException) akException).code) {
            return;
        }
        a aVarA = a();
        String str3 = null;
        if (!z) {
            if (akException instanceof AeResultException) {
                AeResultException aeResultException = (AeResultException) akException;
                String strValueOf2 = String.valueOf(aeResultException.code);
                String trackURL2 = aeResultException.getTrackURL();
                String str4 = aeResultException.traceId;
                str = aeResultException.serverErrorCode;
                trackURL = trackURL2;
                str3 = str4;
                str2 = strValueOf2;
            } else if (akException instanceof AkServerStatusException) {
                AkServerStatusException akServerStatusException = (AkServerStatusException) akException;
                strValueOf = String.valueOf(akServerStatusException.code);
                trackURL = akServerStatusException.getTrackURL();
            } else {
                trackURL = akException.getTrackURL();
                strValueOf = ImageSet.ID_ALL_MEDIA;
            }
            aVarA.a = str2;
            aVarA.c = trackURL;
            if (!TextUtils.isEmpty(str3)) {
                aVarA.d = str3;
            }
            if (!TextUtils.isEmpty(trackURL)) {
                iIndexOf = trackURL.indexOf(":");
                if (iIndexOf > 0) {
                    strSubstring2 = trackURL.substring(iIndexOf + 1);
                    if (!TextUtils.isEmpty(strSubstring2)) {
                        strA2 = j.a(strSubstring2);
                        strB = j.b(strSubstring2);
                        if (!TextUtils.isEmpty(strB)) {
                            aVarA.e = strB;
                        }
                        if (!TextUtils.isEmpty(strA2)) {
                            aVarA.f = strA2;
                        }
                    }
                }
                iIndexOf2 = trackURL.indexOf("ip:");
                if (iIndexOf2 > 0) {
                    strSubstring = trackURL.substring(iIndexOf2 + 3);
                    if (!TextUtils.isEmpty(strSubstring) && !"null".equals(strSubstring)) {
                        aVarA.h = strSubstring;
                    }
                }
            }
            message = akException.getMessage();
            if (!TextUtils.isEmpty(message)) {
                aVarA.g = message;
            }
            strA = r.a(akException);
            if (!TextUtils.isEmpty(strA)) {
                aVarA.i = strA;
            }
            if (!TextUtils.isEmpty(str)) {
                aVarA.b = str;
            }
            c(aVarA);
        }
        AkInvokeException akInvokeException = (AkInvokeException) akException;
        strValueOf = String.valueOf(akInvokeException.code);
        trackURL = akInvokeException.getTrackURL();
        str2 = strValueOf;
        str = null;
        aVarA.a = str2;
        aVarA.c = trackURL;
        if (!TextUtils.isEmpty(str3)) {
            aVarA.d = str3;
        }
        if (!TextUtils.isEmpty(trackURL)) {
            iIndexOf = trackURL.indexOf(":");
            if (iIndexOf > 0) {
                strSubstring2 = trackURL.substring(iIndexOf + 1);
                if (!TextUtils.isEmpty(strSubstring2)) {
                    strA2 = j.a(strSubstring2);
                    strB = j.b(strSubstring2);
                    if (!TextUtils.isEmpty(strB)) {
                        aVarA.e = strB;
                    }
                    if (!TextUtils.isEmpty(strA2)) {
                        aVarA.f = strA2;
                    }
                }
            }
            iIndexOf2 = trackURL.indexOf("ip:");
            if (iIndexOf2 > 0) {
                strSubstring = trackURL.substring(iIndexOf2 + 3);
                if (!TextUtils.isEmpty(strSubstring)) {
                    aVarA.h = strSubstring;
                }
            }
        }
        message = akException.getMessage();
        if (!TextUtils.isEmpty(message)) {
            aVarA.g = message;
        }
        strA = r.a(akException);
        if (!TextUtils.isEmpty(strA)) {
            aVarA.i = strA;
        }
        if (!TextUtils.isEmpty(str)) {
            aVarA.b = str;
        }
        c(aVarA);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:49:0x0105  */
    /* JADX WARN: Code duplicated, block: B:52:0x010d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0115  */
    /* JADX WARN: Code duplicated, block: B:58:0x0121  */
    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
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
    public static void e(AkException akException, va0.a aVar) {
        String strValueOf;
        String str;
        String str2;
        a aVarA;
        String str3;
        String str4;
        ISurgeon iSurgeon;
        Map mapD;
        String message;
        String strA;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "487790528")) {
            iSurgeon2.surgeon$dispatch("487790528", new Object[]{akException, aVar});
            return;
        }
        boolean z = akException instanceof AkInvokeException;
        if ((z && 65530 == ((AkInvokeException) akException).code) || (akException instanceof AeNeedLoginException)) {
            return;
        }
        String string = null;
        if (!z) {
            if (akException instanceof AeResultException) {
                AeResultException aeResultException = (AeResultException) akException;
                String strValueOf2 = String.valueOf(aeResultException.code);
                str = aeResultException.traceId;
                str2 = aeResultException.serverErrorCode;
                strValueOf = strValueOf2;
            } else {
                strValueOf = akException instanceof AkServerStatusException ? String.valueOf(((AkServerStatusException) akException).code) : ImageSet.ID_ALL_MEDIA;
            }
            aVarA = a();
            aVarA.a = strValueOf;
            ec.l lVar = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) aVar).rr.b.b;
            str3 = lVar.c;
            str4 = lVar.a;
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1282104871")) {
                string = (String) iSurgeon.surgeon$dispatch("-1282104871", new Object[]{aVar});
            } else {
                mapD = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) aVar).rr.a.d();
                if (mapD != null && mapD.size() > 0) {
                    StringBuilder sb = new StringBuilder(mapD.size() * 20);
                    for (Map.Entry entry : mapD.entrySet()) {
                        if (entry == null && entry.getKey() != null) {
                            sb.append(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
                            sb.append("&");
                        }
                    }
                    string = sb.toString();
                }
            }
            if (string != null) {
                aVarA.c = com.aliexpress.framework.base.a.a(str4, "?", string);
            } else {
                aVarA.c = str4;
            }
            if (!TextUtils.isEmpty(str)) {
                aVarA.d = str;
            }
            if (!TextUtils.isEmpty(str3)) {
                aVarA.e = str3;
            }
            if (!TextUtils.isEmpty(str4)) {
                aVarA.f = str4;
            }
            if (!TextUtils.isEmpty(str3)) {
                aVarA.h = str3;
            }
            message = akException.getMessage();
            if (!TextUtils.isEmpty(message)) {
                aVarA.g = message;
            }
            strA = r.a(akException);
            if (!TextUtils.isEmpty(strA)) {
                aVarA.i = strA;
            }
            if (!TextUtils.isEmpty(str2)) {
                aVarA.b = str2;
            }
            c(aVarA);
        }
        strValueOf = String.valueOf(((AkInvokeException) akException).code);
        str2 = null;
        str = null;
        aVarA = a();
        aVarA.a = strValueOf;
        ec.l lVar2 = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) aVar).rr.b.b;
        str3 = lVar2.c;
        str4 = lVar2.a;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1282104871")) {
            string = (String) iSurgeon.surgeon$dispatch("-1282104871", new Object[]{aVar});
        } else {
            mapD = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) aVar).rr.a.d();
            if (mapD != null) {
                StringBuilder sb2 = new StringBuilder(mapD.size() * 20);
                while (r13.hasNext()) {
                    if (entry == null) {
                    }
                }
                string = sb2.toString();
            }
        }
        if (string != null) {
            aVarA.c = com.aliexpress.framework.base.a.a(str4, "?", string);
        } else {
            aVarA.c = str4;
        }
        if (!TextUtils.isEmpty(str)) {
            aVarA.d = str;
        }
        if (!TextUtils.isEmpty(str3)) {
            aVarA.e = str3;
        }
        if (!TextUtils.isEmpty(str4)) {
            aVarA.f = str4;
        }
        if (!TextUtils.isEmpty(str3)) {
            aVarA.h = str3;
        }
        message = akException.getMessage();
        if (!TextUtils.isEmpty(message)) {
            aVarA.g = message;
        }
        strA = r.a(akException);
        if (!TextUtils.isEmpty(strA)) {
            aVarA.i = strA;
        }
        if (!TextUtils.isEmpty(str2)) {
            aVarA.b = str2;
        }
        c(aVarA);
    }
}
