package qg1;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.JvmStatic;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d A[Catch: all -> 0x00c8, TRY_LEAVE, TryCatch #4 {all -> 0x00c8, blocks: (B:5:0x000d, B:7:0x0011, B:19:0x0038, B:21:0x0041, B:31:0x005d, B:41:0x0079, B:51:0x0094, B:65:0x00c1, B:49:0x008e, B:39:0x0073, B:29:0x0057, B:17:0x0032, B:54:0x009e, B:57:0x00a8, B:59:0x00ae, B:62:0x00b5, B:11:0x0020, B:14:0x002a, B:34:0x0068, B:24:0x004c, B:44:0x0084), top: B:83:0x000d, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079 A[Catch: all -> 0x00c8, TRY_LEAVE, TryCatch #4 {all -> 0x00c8, blocks: (B:5:0x000d, B:7:0x0011, B:19:0x0038, B:21:0x0041, B:31:0x005d, B:41:0x0079, B:51:0x0094, B:65:0x00c1, B:49:0x008e, B:39:0x0073, B:29:0x0057, B:17:0x0032, B:54:0x009e, B:57:0x00a8, B:59:0x00ae, B:62:0x00b5, B:11:0x0020, B:14:0x002a, B:34:0x0068, B:24:0x004c, B:44:0x0084), top: B:83:0x000d, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094 A[Catch: all -> 0x00c8, TRY_LEAVE, TryCatch #4 {all -> 0x00c8, blocks: (B:5:0x000d, B:7:0x0011, B:19:0x0038, B:21:0x0041, B:31:0x005d, B:41:0x0079, B:51:0x0094, B:65:0x00c1, B:49:0x008e, B:39:0x0073, B:29:0x0057, B:17:0x0032, B:54:0x009e, B:57:0x00a8, B:59:0x00ae, B:62:0x00b5, B:11:0x0020, B:14:0x002a, B:34:0x0068, B:24:0x004c, B:44:0x0084), top: B:83:0x000d, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8 A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:54:0x009e, B:57:0x00a8, B:59:0x00ae, B:62:0x00b5), top: B:75:0x009e, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:54:0x009e, B:57:0x00a8, B:59:0x00ae, B:62:0x00b5), top: B:75:0x009e, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    @JvmStatic
    public static final boolean b(@Nullable View view) {
        boolean z;
        boolean z2;
        TextView textView;
        boolean z3;
        TextView textView2;
        boolean z4;
        TextView textView3;
        String strI;
        boolean zMatches;
        b bVar = a;
        if (dh1.a.b(b.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            TextView textView4 = (TextView) view;
            bVar.getClass();
            if (dh1.a.b(bVar)) {
                z = false;
            } else {
                try {
                    z = textView4.getInputType() == 128 ? true : textView4.getTransformationMethod() instanceof PasswordTransformationMethod;
                } catch (Throwable th) {
                    dh1.a.a(bVar, th);
                    z = false;
                }
            }
            if (!z && !bVar.a((TextView) view)) {
                TextView textView5 = (TextView) view;
                if (dh1.a.b(bVar)) {
                    z2 = false;
                    if (!z2) {
                        textView = (TextView) view;
                        if (dh1.a.b(bVar)) {
                            z3 = false;
                            if (!z3) {
                                textView2 = (TextView) view;
                                if (dh1.a.b(bVar)) {
                                    z4 = false;
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (dh1.a.b(bVar)) {
                                            zMatches = false;
                                        } else {
                                            try {
                                                if (textView3.getInputType() == 32) {
                                                    zMatches = true;
                                                } else {
                                                    strI = d.i(textView3);
                                                    if (strI != null || strI.length() == 0) {
                                                        zMatches = false;
                                                    } else {
                                                        zMatches = Patterns.EMAIL_ADDRESS.matcher(strI).matches();
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                dh1.a.a(bVar, th2);
                                            }
                                        }
                                        if (zMatches) {
                                            return false;
                                        }
                                    }
                                } else {
                                    try {
                                        if (textView2.getInputType() == 3) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                    } catch (Throwable th3) {
                                        dh1.a.a(bVar, th3);
                                    }
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (dh1.a.b(bVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strI = d.i(textView3);
                                            if (strI != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (zMatches) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        } else {
                            try {
                                if (textView.getInputType() == 112) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } catch (Throwable th4) {
                                dh1.a.a(bVar, th4);
                            }
                            if (!z3) {
                                textView2 = (TextView) view;
                                if (dh1.a.b(bVar)) {
                                    z4 = false;
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (dh1.a.b(bVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strI = d.i(textView3);
                                            if (strI != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (zMatches) {
                                            return false;
                                        }
                                    }
                                } else {
                                    if (textView2.getInputType() == 3) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (dh1.a.b(bVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strI = d.i(textView3);
                                            if (strI != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (zMatches) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    try {
                        if (textView5.getInputType() == 96) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } catch (Throwable th5) {
                        dh1.a.a(bVar, th5);
                    }
                    if (!z2) {
                        textView = (TextView) view;
                        if (dh1.a.b(bVar)) {
                            z3 = false;
                            if (!z3) {
                                textView2 = (TextView) view;
                                if (dh1.a.b(bVar)) {
                                    z4 = false;
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (dh1.a.b(bVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strI = d.i(textView3);
                                            if (strI != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (zMatches) {
                                            return false;
                                        }
                                    }
                                } else {
                                    if (textView2.getInputType() == 3) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (dh1.a.b(bVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strI = d.i(textView3);
                                            if (strI != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (zMatches) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (textView.getInputType() == 112) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                textView2 = (TextView) view;
                                if (dh1.a.b(bVar)) {
                                    z4 = false;
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (dh1.a.b(bVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strI = d.i(textView3);
                                            if (strI != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (zMatches) {
                                            return false;
                                        }
                                    }
                                } else {
                                    if (textView2.getInputType() == 3) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (dh1.a.b(bVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strI = d.i(textView3);
                                            if (strI != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (zMatches) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        } catch (Throwable th6) {
            dh1.a.a(b.class, th6);
            return false;
        }
    }

    public final boolean a(TextView textView) {
        int i;
        if (dh1.a.b(this)) {
            return false;
        }
        try {
            String strReplace = new Regex("\\s").replace(d.i(textView), "");
            int length = strReplace.length();
            if (length >= 12 && length <= 19) {
                int i2 = length - 1;
                if (i2 >= 0) {
                    boolean z = false;
                    i = 0;
                    while (true) {
                        int i3 = i2 - 1;
                        char cCharAt = strReplace.charAt(i2);
                        if (!Character.isDigit(cCharAt)) {
                            return false;
                        }
                        int iDigit = Character.digit((int) cCharAt, 10);
                        if (iDigit < 0) {
                            throw new IllegalArgumentException("Char " + cCharAt + " is not a decimal digit");
                        }
                        if (z && (iDigit = iDigit * 2) > 9) {
                            iDigit = (iDigit % 10) + 1;
                        }
                        i += iDigit;
                        z = !z;
                        if (i3 < 0) {
                            break;
                        }
                        i2 = i3;
                    }
                } else {
                    i = 0;
                }
                if (i % 10 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return false;
        }
    }
}
