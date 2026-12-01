package u1;

import com.alibaba.fastjson.parser.JSONToken;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f16301a = new e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f16302b = new e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f16303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f16304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f16305e;

    public static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16306a = new a();

        @Override // u1.j.c
        public final int a(int i10, CharSequence charSequence) {
            int i11 = 0;
            boolean z10 = false;
            while (true) {
                char c10 = 2;
                if (i11 >= i10) {
                    return z10 ? 1 : 2;
                }
                byte directionality = Character.getDirectionality(charSequence.charAt(i11));
                e eVar = j.f16301a;
                if (directionality == 0) {
                    c10 = 1;
                } else if (directionality == 1 || directionality == 2) {
                    c10 = 0;
                }
                if (c10 == 0) {
                    return 0;
                }
                if (c10 == 1) {
                    z10 = true;
                }
                i11++;
            }
        }
    }

    public static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16307a = new b();

        /* JADX WARN: Code duplicated, block: B:11:0x001e  */
        /* JADX WARN: Code duplicated, block: B:12:0x0020  */
        @Override // u1.j.c
        public final int a(int i10, CharSequence charSequence) {
            int i11 = 2;
            for (int i12 = 0; i12 < i10 && i11 == 2; i12++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i12));
                e eVar = j.f16301a;
                if (directionality == 0) {
                    i11 = 1;
                } else if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case JSONToken.LBRACKET /* 14 */:
                        case 15:
                            i11 = 1;
                            break;
                        case 16:
                        case JSONToken.COLON /* 17 */:
                            i11 = 0;
                            break;
                        default:
                            i11 = 2;
                            break;
                    }
                } else {
                    i11 = 0;
                }
            }
            return i11;
        }
    }

    public interface c {
        int a(int i10, CharSequence charSequence);
    }

    public static abstract class d implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f16308a;

        public d(c cVar) {
            this.f16308a = cVar;
        }

        public abstract boolean a();

        public final boolean b(int i10, CharSequence charSequence) {
            if (charSequence == null || i10 < 0 || charSequence.length() - i10 < 0) {
                throw new IllegalArgumentException();
            }
            c cVar = this.f16308a;
            if (cVar == null) {
                return a();
            }
            int iA = cVar.a(i10, charSequence);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }
    }

    public static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f16309b;

        public e(c cVar, boolean z10) {
            super(cVar);
            this.f16309b = z10;
        }

        @Override // u1.j.d
        public final boolean a() {
            return this.f16309b;
        }
    }

    public static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f16310b = new f(null);

        @Override // u1.j.d
        public final boolean a() {
            Locale locale = Locale.getDefault();
            int i10 = k.f16311a;
            return k.a.a(locale) == 1;
        }
    }

    static {
        b bVar = b.f16307a;
        f16303c = new e(bVar, false);
        f16304d = new e(bVar, true);
        f16305e = new e(a.f16306a, false);
    }
}
