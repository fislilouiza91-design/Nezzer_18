package com.ta.utdid2.core.persistent;

import android.taobao.windvane.extra.uc.i;
import android.util.Xml;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static final HashMap a(FileInputStream fileInputStream) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setInput(fileInputStream, null);
        String[] strArr = new String[1];
        int eventType = xmlPullParserNewPullParser.getEventType();
        while (eventType != 2) {
            if (eventType == 3) {
                throw new XmlPullParserException("Unexpected end tag at: " + xmlPullParserNewPullParser.getName());
            }
            if (eventType == 4) {
                throw new XmlPullParserException("Unexpected text: " + xmlPullParserNewPullParser.getText());
            }
            try {
                eventType = xmlPullParserNewPullParser.next();
                if (eventType == 1) {
                    throw new XmlPullParserException("Unexpected end of document");
                }
            } catch (Exception unused) {
                throw new XmlPullParserException("Unexpected call next(): " + xmlPullParserNewPullParser.getName());
            }
        }
        return (HashMap) b(xmlPullParserNewPullParser, strArr);
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [int[], java.io.Serializable] */
    public static Serializable b(XmlPullParser xmlPullParser, String[] strArr) throws XmlPullParserException, IOException {
        int next;
        Serializable serializableValueOf = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "name");
        String name = xmlPullParser.getName();
        if (!name.equals("null")) {
            if (name.equals(Constants.DefType.DEF_TYPE_STRING)) {
                String string = "";
                while (true) {
                    int next2 = xmlPullParser.next();
                    if (next2 == 1) {
                        throw new XmlPullParserException("Unexpected end of document in <string>");
                    }
                    if (next2 == 3) {
                        if (xmlPullParser.getName().equals(Constants.DefType.DEF_TYPE_STRING)) {
                            strArr[0] = attributeValue;
                            return string;
                        }
                        throw new XmlPullParserException("Unexpected end tag in <string>: " + xmlPullParser.getName());
                    }
                    if (next2 == 4) {
                        StringBuilder sbA = m0.b.a(string);
                        sbA.append(xmlPullParser.getText());
                        string = sbA.toString();
                    } else if (next2 == 2) {
                        throw new XmlPullParserException("Unexpected start tag in <string>: " + xmlPullParser.getName());
                    }
                }
            } else if (name.equals("int")) {
                serializableValueOf = Integer.valueOf(Integer.parseInt(xmlPullParser.getAttributeValue(null, "value")));
            } else if (name.equals("long")) {
                serializableValueOf = Long.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            } else if (name.equals("float")) {
                serializableValueOf = Float.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            } else if (name.equals("double")) {
                serializableValueOf = Double.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            } else {
                if (!name.equals("boolean")) {
                    if (name.equals("int-array")) {
                        xmlPullParser.next();
                        try {
                            ?? r6 = new int[Integer.parseInt(xmlPullParser.getAttributeValue(null, TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE))];
                            int eventType = xmlPullParser.getEventType();
                            int i12 = 0;
                            do {
                                if (eventType == 2) {
                                    if (!xmlPullParser.getName().equals("item")) {
                                        throw new XmlPullParserException("Expected item tag at: " + xmlPullParser.getName());
                                    }
                                    try {
                                        r6[i12] = Integer.parseInt(xmlPullParser.getAttributeValue(null, "value"));
                                    } catch (NullPointerException unused) {
                                        throw new XmlPullParserException("Need value attribute in item");
                                    } catch (NumberFormatException unused2) {
                                        throw new XmlPullParserException("Not a number in value attribute in item");
                                    }
                                } else if (eventType == 3) {
                                    if (xmlPullParser.getName().equals("int-array")) {
                                        strArr[0] = attributeValue;
                                        return r6;
                                    }
                                    if (!xmlPullParser.getName().equals("item")) {
                                        throw new XmlPullParserException("Expected int-array end tag at: " + xmlPullParser.getName());
                                    }
                                    i12++;
                                }
                                eventType = xmlPullParser.next();
                            } while (eventType != 1);
                            throw new XmlPullParserException("Document ended before int-array end tag");
                        } catch (NullPointerException unused3) {
                            throw new XmlPullParserException("Need num attribute in byte-array");
                        } catch (NumberFormatException unused4) {
                            throw new XmlPullParserException("Not a number in num attribute in byte-array");
                        }
                    }
                    if (!name.equals("map")) {
                        if (!name.equals("list")) {
                            throw new XmlPullParserException("Unknown tag: ".concat(name));
                        }
                        xmlPullParser.next();
                        ArrayList arrayList = new ArrayList();
                        int eventType2 = xmlPullParser.getEventType();
                        do {
                            if (eventType2 == 2) {
                                arrayList.add(b(xmlPullParser, strArr));
                            } else if (eventType2 == 3) {
                                if (xmlPullParser.getName().equals("list")) {
                                    strArr[0] = attributeValue;
                                    return arrayList;
                                }
                                throw new XmlPullParserException("Expected list end tag at: " + xmlPullParser.getName());
                            }
                            eventType2 = xmlPullParser.next();
                        } while (eventType2 != 1);
                        throw new XmlPullParserException("Document ended before list end tag");
                    }
                    xmlPullParser.next();
                    HashMap map = new HashMap();
                    int eventType3 = xmlPullParser.getEventType();
                    do {
                        if (eventType3 == 2) {
                            Serializable serializableB = b(xmlPullParser, strArr);
                            String str = strArr[0];
                            if (str == null) {
                                throw new XmlPullParserException("Map value without name attribute: " + xmlPullParser.getName());
                            }
                            map.put(str, serializableB);
                        } else if (eventType3 == 3) {
                            if (xmlPullParser.getName().equals("map")) {
                                strArr[0] = attributeValue;
                                return map;
                            }
                            throw new XmlPullParserException("Expected map end tag at: " + xmlPullParser.getName());
                        }
                        eventType3 = xmlPullParser.next();
                    } while (eventType3 != 1);
                    throw new XmlPullParserException("Document ended before map end tag");
                }
                serializableValueOf = Boolean.valueOf(xmlPullParser.getAttributeValue(null, "value"));
            }
        }
        do {
            next = xmlPullParser.next();
            if (next == 1) {
                throw new XmlPullParserException(i.b("Unexpected end of document in <", name, ">"));
            }
            if (next == 3) {
                if (xmlPullParser.getName().equals(name)) {
                    strArr[0] = attributeValue;
                    return serializableValueOf;
                }
                StringBuilder sbA2 = androidx.appcompat.view.a.a("Unexpected end tag in <", name, ">: ");
                sbA2.append(xmlPullParser.getName());
                throw new XmlPullParserException(sbA2.toString());
            }
            if (next == 4) {
                StringBuilder sbA3 = androidx.appcompat.view.a.a("Unexpected text in <", name, ">: ");
                sbA3.append(xmlPullParser.getName());
                throw new XmlPullParserException(sbA3.toString());
            }
        } while (next != 2);
        StringBuilder sbA4 = androidx.appcompat.view.a.a("Unexpected start tag in <", name, ">: ");
        sbA4.append(xmlPullParser.getName());
        throw new XmlPullParserException(sbA4.toString());
    }

    public static final void c(Map map, String str, a aVar) throws XmlPullParserException, IOException {
        if (map == null) {
            aVar.startTag(null, "null");
            aVar.endTag(null, "null");
            return;
        }
        aVar.startTag(null, "map");
        if (str != null) {
            aVar.attribute(null, "name", str);
        }
        for (Map.Entry entry : map.entrySet()) {
            d(entry.getValue(), (String) entry.getKey(), aVar);
        }
        aVar.endTag(null, "map");
    }

    public static final void d(Object obj, String str, a aVar) throws XmlPullParserException, IOException {
        String str2;
        if (obj == null) {
            aVar.startTag(null, "null");
            if (str != null) {
                aVar.attribute(null, "name", str);
            }
            aVar.endTag(null, "null");
            return;
        }
        if (obj instanceof String) {
            aVar.startTag(null, Constants.DefType.DEF_TYPE_STRING);
            if (str != null) {
                aVar.attribute(null, "name", str);
            }
            aVar.text(obj.toString());
            aVar.endTag(null, Constants.DefType.DEF_TYPE_STRING);
            return;
        }
        if (obj instanceof Integer) {
            str2 = "int";
        } else if (obj instanceof Long) {
            str2 = "long";
        } else if (obj instanceof Float) {
            str2 = "float";
        } else if (obj instanceof Double) {
            str2 = "double";
        } else {
            if (!(obj instanceof Boolean)) {
                int i12 = 0;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    aVar.startTag(null, "byte-array");
                    if (str != null) {
                        aVar.attribute(null, "name", str);
                    }
                    int length = bArr.length;
                    aVar.attribute(null, TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, Integer.toString(length));
                    StringBuilder sb2 = new StringBuilder(bArr.length * 2);
                    while (i12 < length) {
                        byte b12 = bArr[i12];
                        int i13 = b12 >> 4;
                        sb2.append(i13 >= 10 ? i13 + 87 : i13 + 48);
                        int i14 = b12 & Draft_75.END_OF_FRAME;
                        sb2.append(i14 >= 10 ? i14 + 87 : i14 + 48);
                        i12++;
                    }
                    aVar.text(sb2.toString());
                    aVar.endTag(null, "byte-array");
                    return;
                }
                if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    aVar.startTag(null, "int-array");
                    if (str != null) {
                        aVar.attribute(null, "name", str);
                    }
                    int length2 = iArr.length;
                    aVar.attribute(null, TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, Integer.toString(length2));
                    while (i12 < length2) {
                        aVar.startTag(null, "item");
                        aVar.attribute(null, "value", Integer.toString(iArr[i12]));
                        aVar.endTag(null, "item");
                        i12++;
                    }
                    aVar.endTag(null, "int-array");
                    return;
                }
                if (obj instanceof Map) {
                    c((Map) obj, str, aVar);
                    return;
                }
                if (!(obj instanceof List)) {
                    if (!(obj instanceof CharSequence)) {
                        throw new RuntimeException(com.alibaba.fastjson.serializer.a.c(obj, "writeValueXml: unable to write value "));
                    }
                    aVar.startTag(null, Constants.DefType.DEF_TYPE_STRING);
                    if (str != null) {
                        aVar.attribute(null, "name", str);
                    }
                    aVar.text(obj.toString());
                    aVar.endTag(null, Constants.DefType.DEF_TYPE_STRING);
                    return;
                }
                List list = (List) obj;
                aVar.startTag(null, "list");
                if (str != null) {
                    aVar.attribute(null, "name", str);
                }
                int size = list.size();
                while (i12 < size) {
                    d(list.get(i12), null, aVar);
                    i12++;
                }
                aVar.endTag(null, "list");
                return;
            }
            str2 = "boolean";
        }
        aVar.startTag(null, str2);
        if (str != null) {
            aVar.attribute(null, "name", str);
        }
        aVar.attribute(null, "value", obj.toString());
        aVar.endTag(null, str2);
    }
}
