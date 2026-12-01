package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n1 {
    public static final /* synthetic */ int c = 0;
    public final y2 a = new y2(16);
    public boolean b;

    static {
        new n1(0);
    }

    public n1() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x003f A[RETURN] */
    public static final void c(m1 m1Var, Object obj) {
        boolean z;
        m1Var.zzb();
        Charset charset = w1.a;
        obj.getClass();
        zzho zzhoVar = zzho.zza;
        zzhp zzhpVar = zzhp.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m1Var.zza()), m1Var.zzb().zza(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m1Var.zza()), m1Var.zzb().zza(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m1Var.zza()), m1Var.zzb().zza(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m1Var.zza()), m1Var.zzb().zza(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m1Var.zza()), m1Var.zzb().zza(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m1Var.zza()), m1Var.zzb().zza(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzef) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m1Var.zza()), m1Var.zzb().zza(), obj.getClass().getName()));
            case ENUM:
                if (obj instanceof Integer) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m1Var.zza()), m1Var.zzb().zza(), obj.getClass().getName()));
            case MESSAGE:
                if (obj instanceof l2) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m1Var.zza()), m1Var.zzb().zza(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m1Var.zza()), m1Var.zzb().zza(), obj.getClass().getName()));
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        int i = 0;
        while (true) {
            y2 y2Var = this.a;
            if (i >= y2Var.b.size()) {
                y2Var.a();
                this.b = true;
                return;
            }
            Map.Entry entry = (Map.Entry) y2Var.b.get(i);
            if (entry.getValue() instanceof s1) {
                s1 s1Var = (s1) entry.getValue();
                s1Var.getClass();
                t2.c.a(s1Var.getClass()).a(s1Var);
                s1Var.d();
            }
            i++;
        }
    }

    public final void b(m1 m1Var, Object obj) {
        if (!m1Var.zzc()) {
            c(m1Var, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                c(m1Var, arrayList.get(i));
            }
            obj = arrayList;
        }
        this.a.put(m1Var, obj);
    }

    public final Object clone() throws CloneNotSupportedException {
        y2 y2Var;
        n1 n1Var = new n1();
        int i = 0;
        while (true) {
            y2Var = this.a;
            if (i >= y2Var.b.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) y2Var.b.get(i);
            n1Var.b((m1) entry.getKey(), entry.getValue());
            i++;
        }
        for (Map.Entry entry2 : y2Var.c.isEmpty() ? b3.b : y2Var.c.entrySet()) {
            n1Var.b((m1) entry2.getKey(), entry2.getValue());
        }
        return n1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n1) {
            return this.a.equals(((n1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public n1(int i) {
        a();
        a();
    }
}
