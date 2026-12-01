package w4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o4.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:100:0x011c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0120  */
    /* JADX WARN: Code duplicated, block: B:103:0x0121  */
    /* JADX WARN: Code duplicated, block: B:106:0x0127  */
    /* JADX WARN: Code duplicated, block: B:108:0x012b  */
    /* JADX WARN: Code duplicated, block: B:109:0x012c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0132  */
    /* JADX WARN: Code duplicated, block: B:114:0x0136  */
    /* JADX WARN: Code duplicated, block: B:115:0x0137  */
    /* JADX WARN: Code duplicated, block: B:118:0x013d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0141  */
    /* JADX WARN: Code duplicated, block: B:121:0x0142  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:8:0x001f, B:11:0x0024, B:13:0x0030, B:16:0x0035, B:18:0x003b, B:36:0x007c, B:38:0x0080, B:41:0x0085, B:44:0x008d, B:45:0x008e, B:75:0x00ed, B:81:0x00f8, B:87:0x0103, B:93:0x010e, B:104:0x0122, B:110:0x012d, B:116:0x0138, B:122:0x0143, B:47:0x0096, B:49:0x009a, B:52:0x00a5, B:53:0x00ac, B:54:0x00b3, B:56:0x00b7, B:59:0x00c2, B:60:0x00c3, B:62:0x00cc, B:63:0x00d3, B:22:0x0048, B:24:0x004c, B:26:0x0055, B:29:0x005e, B:31:0x0062, B:33:0x006b, B:35:0x0075), top: B:126:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00cc A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:8:0x001f, B:11:0x0024, B:13:0x0030, B:16:0x0035, B:18:0x003b, B:36:0x007c, B:38:0x0080, B:41:0x0085, B:44:0x008d, B:45:0x008e, B:75:0x00ed, B:81:0x00f8, B:87:0x0103, B:93:0x010e, B:104:0x0122, B:110:0x012d, B:116:0x0138, B:122:0x0143, B:47:0x0096, B:49:0x009a, B:52:0x00a5, B:53:0x00ac, B:54:0x00b3, B:56:0x00b7, B:59:0x00c2, B:60:0x00c3, B:62:0x00cc, B:63:0x00d3, B:22:0x0048, B:24:0x004c, B:26:0x0055, B:29:0x005e, B:31:0x0062, B:33:0x006b, B:35:0x0075), top: B:126:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d3 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:8:0x001f, B:11:0x0024, B:13:0x0030, B:16:0x0035, B:18:0x003b, B:36:0x007c, B:38:0x0080, B:41:0x0085, B:44:0x008d, B:45:0x008e, B:75:0x00ed, B:81:0x00f8, B:87:0x0103, B:93:0x010e, B:104:0x0122, B:110:0x012d, B:116:0x0138, B:122:0x0143, B:47:0x0096, B:49:0x009a, B:52:0x00a5, B:53:0x00ac, B:54:0x00b3, B:56:0x00b7, B:59:0x00c2, B:60:0x00c3, B:62:0x00cc, B:63:0x00d3, B:22:0x0048, B:24:0x004c, B:26:0x0055, B:29:0x005e, B:31:0x0062, B:33:0x006b, B:35:0x0075), top: B:126:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0101  */
    /* JADX WARN: Code duplicated, block: B:86:0x0102  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    /* JADX WARN: Code duplicated, block: B:91:0x010c  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x011b  */
    public static Object a(int i10, Object[] objArr) {
        long jLongValue;
        boolean z10;
        double dE;
        boolean z11 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327802158")) {
            return iSurgeon.surgeon$dispatch("1327802158", new Object[]{objArr, Integer.valueOf(i10)});
        }
        if (objArr != null) {
            try {
                if (objArr.length == 2) {
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    double dDoubleValue = 0.0d;
                    long jLongValue2 = 0;
                    if ((obj instanceof Integer) || (obj instanceof Long)) {
                        jLongValue = ((Number) obj).longValue();
                    } else {
                        if (o.c(obj)) {
                            dE = ((Number) obj).doubleValue();
                        } else {
                            if ((obj instanceof String) && !o.b((String) obj)) {
                                jLongValue = o.g((String) obj);
                            } else if ((obj instanceof String) && o.b((String) obj)) {
                                dE = o.e((String) obj);
                            } else {
                                jLongValue = 0;
                            }
                            z10 = false;
                            if ((obj2 instanceof Integer) && !(obj2 instanceof Long)) {
                                if (o.c(obj2)) {
                                    if (!z10) {
                                        dDoubleValue = jLongValue;
                                    }
                                    dDoubleValue = ((Number) obj2).doubleValue();
                                } else if (!(obj2 instanceof String) || o.b((String) obj2)) {
                                    if ((obj2 instanceof String) && o.b((String) obj2)) {
                                        if (!z10) {
                                            dDoubleValue = jLongValue;
                                        }
                                        dDoubleValue = o.e((String) obj2);
                                    }
                                } else if (z10) {
                                    dDoubleValue = o.e((String) obj2);
                                } else {
                                    jLongValue2 = o.g((String) obj2);
                                }
                                z10 = true;
                            } else if (z10) {
                                dDoubleValue = ((Number) obj2).doubleValue();
                            } else {
                                jLongValue2 = ((Number) obj2).longValue();
                            }
                            if (z10) {
                                if (i10 == 1) {
                                    if (dDoubleValue <= dDoubleValue) {
                                        z11 = false;
                                    }
                                    return Boolean.valueOf(z11);
                                }
                                if (i10 == 2) {
                                    if (dDoubleValue >= dDoubleValue) {
                                        z11 = false;
                                    }
                                    return Boolean.valueOf(z11);
                                }
                                if (i10 == 3) {
                                    if (dDoubleValue < dDoubleValue) {
                                        z11 = false;
                                    }
                                    return Boolean.valueOf(z11);
                                }
                                if (i10 == 4) {
                                    if (dDoubleValue > dDoubleValue) {
                                        z11 = false;
                                    }
                                    return Boolean.valueOf(z11);
                                }
                            } else {
                                if (i10 == 1) {
                                    if (jLongValue <= jLongValue2) {
                                        z11 = false;
                                    }
                                    return Boolean.valueOf(z11);
                                }
                                if (i10 == 2) {
                                    if (jLongValue >= jLongValue2) {
                                        z11 = false;
                                    }
                                    return Boolean.valueOf(z11);
                                }
                                if (i10 == 3) {
                                    if (jLongValue < jLongValue2) {
                                        z11 = false;
                                    }
                                    return Boolean.valueOf(z11);
                                }
                                if (i10 == 4) {
                                    if (jLongValue > jLongValue2) {
                                        z11 = false;
                                    }
                                    return Boolean.valueOf(z11);
                                }
                            }
                        }
                        dDoubleValue = dE;
                        jLongValue = 0;
                        z10 = true;
                        if (obj2 instanceof Integer) {
                            if (z10) {
                                jLongValue2 = ((Number) obj2).longValue();
                            } else {
                                dDoubleValue = ((Number) obj2).doubleValue();
                            }
                        } else if (z10) {
                            jLongValue2 = ((Number) obj2).longValue();
                        } else {
                            dDoubleValue = ((Number) obj2).doubleValue();
                        }
                        if (z10) {
                            if (i10 == 1) {
                                if (dDoubleValue <= dDoubleValue) {
                                    z11 = false;
                                }
                                return Boolean.valueOf(z11);
                            }
                            if (i10 == 2) {
                                if (dDoubleValue >= dDoubleValue) {
                                    z11 = false;
                                }
                                return Boolean.valueOf(z11);
                            }
                            if (i10 == 3) {
                                if (dDoubleValue < dDoubleValue) {
                                    z11 = false;
                                }
                                return Boolean.valueOf(z11);
                            }
                            if (i10 == 4) {
                                if (dDoubleValue > dDoubleValue) {
                                    z11 = false;
                                }
                                return Boolean.valueOf(z11);
                            }
                        } else {
                            if (i10 == 1) {
                                if (jLongValue <= jLongValue2) {
                                    z11 = false;
                                }
                                return Boolean.valueOf(z11);
                            }
                            if (i10 == 2) {
                                if (jLongValue >= jLongValue2) {
                                    z11 = false;
                                }
                                return Boolean.valueOf(z11);
                            }
                            if (i10 == 3) {
                                if (jLongValue < jLongValue2) {
                                    z11 = false;
                                }
                                return Boolean.valueOf(z11);
                            }
                            if (i10 == 4) {
                                if (jLongValue > jLongValue2) {
                                    z11 = false;
                                }
                                return Boolean.valueOf(z11);
                            }
                        }
                    }
                    z10 = false;
                    if (obj2 instanceof Integer) {
                        if (z10) {
                            jLongValue2 = ((Number) obj2).longValue();
                        } else {
                            dDoubleValue = ((Number) obj2).doubleValue();
                        }
                    } else if (z10) {
                        jLongValue2 = ((Number) obj2).longValue();
                    } else {
                        dDoubleValue = ((Number) obj2).doubleValue();
                    }
                    if (z10) {
                        if (i10 == 1) {
                            if (dDoubleValue <= dDoubleValue) {
                                z11 = false;
                            }
                            return Boolean.valueOf(z11);
                        }
                        if (i10 == 2) {
                            if (dDoubleValue >= dDoubleValue) {
                                z11 = false;
                            }
                            return Boolean.valueOf(z11);
                        }
                        if (i10 == 3) {
                            if (dDoubleValue < dDoubleValue) {
                                z11 = false;
                            }
                            return Boolean.valueOf(z11);
                        }
                        if (i10 == 4) {
                            if (dDoubleValue > dDoubleValue) {
                                z11 = false;
                            }
                            return Boolean.valueOf(z11);
                        }
                    } else {
                        if (i10 == 1) {
                            if (jLongValue <= jLongValue2) {
                                z11 = false;
                            }
                            return Boolean.valueOf(z11);
                        }
                        if (i10 == 2) {
                            if (jLongValue >= jLongValue2) {
                                z11 = false;
                            }
                            return Boolean.valueOf(z11);
                        }
                        if (i10 == 3) {
                            if (jLongValue < jLongValue2) {
                                z11 = false;
                            }
                            return Boolean.valueOf(z11);
                        }
                        if (i10 == 4) {
                            if (jLongValue > jLongValue2) {
                                z11 = false;
                            }
                            return Boolean.valueOf(z11);
                        }
                    }
                }
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
        return null;
    }
}
